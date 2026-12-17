package com.example.rewriter;

import com.sourcegraph.semanticdb_javac.Semanticdb.AnnotationTree;
import com.sourcegraph.semanticdb_javac.Semanticdb.AssignTree;
import com.sourcegraph.semanticdb_javac.Semanticdb.SymbolInformation;
import com.sourcegraph.semanticdb_javac.Semanticdb.TextDocument;
import com.sourcegraph.semanticdb_javac.Semanticdb.TextDocuments;
import com.sourcegraph.semanticdb_javac.Semanticdb.Tree;
import com.sourcegraph.semanticdb_javac.Semanticdb.Type;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Links members that Immutables generated to the abstract accessor they came from, by rewriting
 * the SemanticDB files in a scip-java targetroot before {@code scip-java index-semanticdb}.
 *
 * <p>For each symbol annotated with {@code @GeneratedFrom(attribute = "getEmail")}, it finds
 * {@code getEmail()} in the supertypes of the generated class and adds it to the symbol's
 * {@code overridden_symbols} (SCIP: is_implementation and is_reference) and
 * {@code definition_relationships} (SCIP: is_definition). Running it twice changes nothing.
 */
public final class GeneratedFromRewriter {
  private static final String ANNOTATION = "com/example/style/GeneratedFrom#";
  private static final String ATTRIBUTE = ANNOTATION + "attribute().";

  private final Map<String, SymbolInformation> symtab = new HashMap<>();

  public static void main(String[] args) throws IOException {
    if (args.length != 1) {
      System.err.println("usage: semanticdb-rewriter <targetroot>");
      System.exit(2);
    }
    new GeneratedFromRewriter().run(Path.of(args[0]));
  }

  private void run(Path targetroot) throws IOException {
    Map<Path, TextDocuments> files = new LinkedHashMap<>();
    try (Stream<Path> paths = Files.walk(targetroot)) {
      for (Path path : paths.filter(p -> p.toString().endsWith(".semanticdb")).sorted().toList()) {
        TextDocuments docs = TextDocuments.parseFrom(Files.readAllBytes(path));
        files.put(path, docs);
        docs.getDocumentsList().forEach(doc -> doc.getSymbolsList().forEach(info -> symtab.put(info.getSymbol(), info)));
      }
    }

    int linked = 0;
    for (Map.Entry<Path, TextDocuments> file : files.entrySet()) {
      TextDocuments.Builder docs = file.getValue().toBuilder();
      boolean changed = false;
      for (TextDocument.Builder doc : docs.getDocumentsBuilderList()) {
        for (SymbolInformation.Builder info : doc.getSymbolsBuilderList()) {
          Optional<String> attribute = attribute(info.getAnnotationsList());
          if (attribute.isEmpty()) {
            continue;
          }
          String accessor = findAccessor(owner(info.getSymbol()), attribute.get() + "().");
          if (accessor == null) {
            System.err.println("warning: no accessor " + attribute.get() + "() for " + info.getSymbol());
            continue;
          }
          linked++;
          if (!info.getOverriddenSymbolsList().contains(accessor)) {
            info.addOverriddenSymbols(accessor);
            changed = true;
          }
          if (!info.getDefinitionRelationshipsList().contains(accessor)) {
            info.addDefinitionRelationships(accessor);
            changed = true;
          }
        }
      }
      if (changed) {
        Files.write(file.getKey(), docs.build().toByteArray());
      }
    }
    System.out.println("semanticdb-rewriter: linked " + linked + " generated members");
  }

  /** The {@code attribute} value of a {@code @GeneratedFrom} annotation, if present. */
  private static Optional<String> attribute(List<AnnotationTree> annotations) {
    for (AnnotationTree annotation : annotations) {
      if (!annotation.getTpe().getTypeRef().getSymbol().equals(ANNOTATION)) {
        continue;
      }
      for (Tree parameter : annotation.getParametersList()) {
        AssignTree assign = parameter.getAssignTree();
        if (assign.getLhs().getIdTree().getSymbol().equals(ATTRIBUTE)) {
          return Optional.of(assign.getRhs().getLiteralTree().getConstant().getStringConstant().getValue());
        }
      }
    }
    return Optional.empty();
  }

  /**
   * Finds {@code accessor} in the supertypes of {@code type} or its enclosing types, so a member
   * of {@code User#Builder#} resolves through {@code User#} to {@code UserIF#getEmail().}.
   */
  private String findAccessor(String type, String accessor) {
    for (String owner = type; owner.endsWith("#"); owner = owner(owner)) {
      for (String parent : parents(owner)) {
        String found = findMember(parent, accessor);
        if (found != null) {
          return found;
        }
      }
    }
    return null;
  }

  private String findMember(String type, String member) {
    if (symtab.containsKey(type + member)) {
      return type + member;
    }
    for (String parent : parents(type)) {
      String found = findMember(parent, member);
      if (found != null) {
        return found;
      }
    }
    return null;
  }

  private List<String> parents(String type) {
    SymbolInformation info = symtab.get(type);
    if (info == null) {
      return List.of();
    }
    return info.getSignature().getClassSignature().getParentsList().stream()
      .map(Type::getTypeRef)
      .map(ref -> ref.getSymbol())
      .filter(symbol -> !symbol.isEmpty())
      .toList();
  }

  /** The owner of a global symbol: {@code a/B#c(+1).} becomes {@code a/B#}. */
  static String owner(String symbol) {
    int i = symbol.length() - 2;
    if (symbol.endsWith(").")) {
      i = symbol.lastIndexOf('(', i) - 1;
    }
    if (symbol.charAt(i) == '`') {
      return symbol.substring(0, symbol.lastIndexOf('`', i - 1));
    }
    while (i >= 0 && "#/.".indexOf(symbol.charAt(i)) < 0) {
      i--;
    }
    return symbol.substring(0, i + 1);
  }
}
