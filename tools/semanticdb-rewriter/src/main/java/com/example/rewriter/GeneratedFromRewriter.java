package com.example.rewriter;

import com.sourcegraph.semanticdb_javac.Semanticdb.AnnotationTree;
import com.sourcegraph.semanticdb_javac.Semanticdb.AssignTree;
import com.sourcegraph.semanticdb_javac.Semanticdb.Scope;
import com.sourcegraph.semanticdb_javac.Semanticdb.SymbolInformation;
import com.sourcegraph.semanticdb_javac.Semanticdb.SymbolOccurrence;
import com.sourcegraph.semanticdb_javac.Semanticdb.SymbolOccurrence.Role;
import com.sourcegraph.semanticdb_javac.Semanticdb.TextDocument;
import com.sourcegraph.semanticdb_javac.Semanticdb.TextDocuments;
import com.sourcegraph.semanticdb_javac.Semanticdb.Tree;
import com.sourcegraph.semanticdb_javac.Semanticdb.Type;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Stream;

/**
 * Gives members that Immutables generated a definition in the hand-written value type, by
 * rewriting the SemanticDB files in a scip-java targetroot before {@code scip-java
 * index-semanticdb}.
 *
 * <p>For each symbol annotated with {@code @GeneratedFrom(attribute = "getEmail")}, it finds
 * {@code getEmail()} in the supertypes of the generated class and adds a definition occurrence of
 * the generated member at the range of {@code getEmail}'s definition in {@code UserIF.java},
 * together with the member's symbol entry. Sourcegraph never sees the generated files, so this
 * gives references such as {@code .setEmail(...)} in {@code Main.java} a definition to go to.
 * Running it twice changes nothing.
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

    Map<String, String> accessors = new TreeMap<>();
    Map<String, SymbolInformation> members = new HashMap<>();
    Map<String, List<SymbolInformation>> parameters = new HashMap<>();
    for (TextDocuments docs : files.values()) {
      for (TextDocument doc : docs.getDocumentsList()) {
        Map<String, SymbolInformation> locals = new HashMap<>();
        doc.getSymbolsList().stream().filter(info -> isLocal(info.getSymbol())).forEach(info -> locals.put(info.getSymbol(), info));
        for (SymbolInformation info : doc.getSymbolsList()) {
          Optional<String> attribute = attribute(info.getAnnotationsList());
          if (attribute.isEmpty() || members.containsKey(info.getSymbol())) {
            continue;
          }
          String accessor = findAccessor(owner(info.getSymbol()), attribute.get() + "().");
          if (accessor == null) {
            System.err.println("warning: no accessor " + attribute.get() + "() for " + info.getSymbol());
            continue;
          }
          accessors.put(info.getSymbol(), accessor);
          members.put(info.getSymbol(), info);
          parameters.put(info.getSymbol(), parameterSymbols(info).stream().map(locals::get).filter(p -> p != null).toList());
        }
      }
    }

    int added = 0;
    for (Map.Entry<Path, TextDocuments> file : files.entrySet()) {
      TextDocuments.Builder docs = file.getValue().toBuilder();
      for (TextDocument.Builder doc : docs.getDocumentsBuilderList()) {
        Map<String, SymbolOccurrence> definitions = new HashMap<>();
        doc.getOccurrencesList().stream().filter(occ -> occ.getRole() == Role.DEFINITION).forEach(occ -> definitions.put(occ.getSymbol(), occ));
        Set<String> present = new HashSet<>();
        doc.getSymbolsList().forEach(info -> present.add(info.getSymbol()));
        for (Map.Entry<String, String> entry : accessors.entrySet()) {
          SymbolOccurrence accessor = definitions.get(entry.getValue());
          if (accessor != null && present.add(entry.getKey())) {
            addDefinition(doc, accessor, members.get(entry.getKey()), parameters.get(entry.getKey()));
            added++;
          }
        }
      }
      TextDocuments result = docs.build();
      if (!result.equals(file.getValue())) {
        Files.write(file.getKey(), result.toByteArray());
      }
    }
    System.out.println("semanticdb-rewriter: added definitions for " + added + " of " + accessors.size() + " generated members");
  }

  /**
   * Adds a definition of {@code member} at the range of {@code accessor}'s definition, with the
   * member's symbol entry and its parameters: scip-java formats signatures from the document's own
   * symbols, so without them the signature would read {@code setEmail()} instead of
   * {@code setEmail(String email)}. Parameters are document-local, so they get fresh numbers.
   */
  private static void addDefinition(
    TextDocument.Builder doc,
    SymbolOccurrence accessor,
    SymbolInformation member,
    List<SymbolInformation> parameters
  ) {
    int next = nextLocal(doc);
    Map<String, String> renamed = new HashMap<>();
    for (SymbolInformation parameter : parameters) {
      String local = "local" + next++;
      renamed.put(parameter.getSymbol(), local);
      doc.addSymbols(parameter.toBuilder().setSymbol(local));
    }
    SymbolInformation.Builder copy = member.toBuilder();
    if (copy.getSignature().hasMethodSignature()) {
      for (Scope.Builder scope : copy.getSignatureBuilder().getMethodSignatureBuilder().getParameterListsBuilderList()) {
        List<String> symlinks = scope.getSymlinksList().stream().map(s -> renamed.getOrDefault(s, s)).toList();
        scope.clearSymlinks().addAllSymlinks(symlinks);
      }
    }
    doc.addSymbols(copy);
    doc.addOccurrences(
      SymbolOccurrence.newBuilder().setRange(accessor.getRange()).setSymbol(member.getSymbol()).setRole(Role.DEFINITION)
    );
  }

  /** The value parameter symbols of a method. Immutables generates no generic members here. */
  private static List<String> parameterSymbols(SymbolInformation info) {
    return info.getSignature().getMethodSignature().getParameterListsList().stream()
      .flatMap(scope -> scope.getSymlinksList().stream())
      .toList();
  }

  private static int nextLocal(TextDocument.Builder doc) {
    return Stream.concat(
      doc.getSymbolsList().stream().map(SymbolInformation::getSymbol),
      doc.getOccurrencesList().stream().map(SymbolOccurrence::getSymbol)
    ).filter(GeneratedFromRewriter::isLocal).mapToInt(s -> Integer.parseInt(s.substring("local".length()))).max().orElse(-1) + 1;
  }

  private static boolean isLocal(String symbol) {
    return symbol.startsWith("local");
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
