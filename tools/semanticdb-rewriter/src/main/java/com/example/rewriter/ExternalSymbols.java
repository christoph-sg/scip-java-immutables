package com.example.rewriter;

import com.sourcegraph.Scip.Document;
import com.sourcegraph.Scip.Index;
import com.sourcegraph.Scip.Relationship;
import com.sourcegraph.Scip.SymbolInformation;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

/**
 * Copies the symbol entries that have an is_definition relationship, which only the members
 * linked by {@link GeneratedFromRewriter} have, into the SCIP index's {@code external_symbols}.
 *
 * <p>Sourcegraph drops the generated documents on upload because their paths are not in Git, and
 * it reads is_definition from the entry in the document where navigation starts. It also injects
 * an external symbol into every document that references it and has no entry of its own, so
 * {@code .setEmail(...)} in {@code Main.java} gets the entry and go to definition lands on
 * {@code UserIF#getEmail()}. Running it twice changes nothing.
 */
public final class ExternalSymbols {
  private ExternalSymbols() {}

  public static void main(String[] args) throws IOException {
    if (args.length != 1) {
      System.err.println("usage: external-symbols <index.scip>");
      System.exit(2);
    }
    Path path = Path.of(args[0]);
    Index index = Index.parseFrom(Files.readAllBytes(path));
    Index.Builder builder = index.toBuilder();
    Set<String> external = new HashSet<>();
    index.getExternalSymbolsList().forEach(info -> external.add(info.getSymbol()));
    for (Document doc : index.getDocumentsList()) {
      for (SymbolInformation info : doc.getSymbolsList()) {
        if (info.getRelationshipsList().stream().anyMatch(Relationship::getIsDefinition) && external.add(info.getSymbol())) {
          builder.addExternalSymbols(info);
        }
      }
    }
    Files.write(path, builder.build().toByteArray());
    System.out.println("external-symbols: " + builder.getExternalSymbolsCount() + " external symbols");
  }
}
