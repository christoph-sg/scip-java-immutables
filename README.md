# scip-java + Immutables

A small Maven project whose value types use [Immutables](https://immutables.github.io/) with the naming settings of [HubSpot's style](https://github.com/HubSpot/hubspot-immutables/blob/master/hubspot-style/src/main/java/com/hubspot/immutables/style/HubSpotStyle.java#L20-L23): `UserIF` generates `User` and `AbstractTeam` generates `Team`, with `get*`/`is*` accessors and `set*` builder methods. The goal is to index it with [scip-java](https://github.com/sourcegraph/scip-java) and build an extension that adds synthetic symbols for navigating the generated members.

Requires JDK 17+ and Maven. `make tools` downloads pinned scip-java and scip binaries into `.tools/`.

```sh
make index           # scip-java index, link generated members, re-convert -> index.scip
make snapshot        # regenerate snapshots/ from the index
make check-snapshot  # fail if snapshots/ differs from what is committed
make rewrite-diff    # target/rewrite.diff: snapshot changes made by the rewrite step
```

`snapshots/` holds the golden output of `scip snapshot`, including the Immutables-generated sources under `snapshots/target/generated-sources/`. The JDK major version appears in symbols (`jdk 21`), so regenerate snapshots with the same JDK.

## Linking generated members

Sourcegraph only uploads documents whose paths are in Git, so the generated `User.java` under `target/` never reaches it. Go to definition reads `is_definition` relationships from the symbol entry in the document where you click, so `.setEmail(...)` in `Main.java` needs an entry for `User#Builder#setEmail()` that points at `UserIF#getEmail()`. Three steps provide it:

1. `@InjectGeneratedFrom` on the model package makes Immutables put `@GeneratedFrom(attribute = "getEmail")` on each generated field, builder initializer, and `with*` method. It has no effect as a meta-annotation on the style.
2. `GeneratedFromRewriter` in [`tools/semanticdb-rewriter`](tools/semanticdb-rewriter) runs between scip-java's two phases. It reads that annotation from the SemanticDB files in `target/semanticdb-targetroot`, finds the accessor in the generated class's supertypes, and adds it to the member's `definition_relationships`. `scip-java index-semanticdb` turns that into an `is_definition` relationship.
3. `ExternalSymbols` copies those entries into the index's `external_symbols` (snapshot: `snapshots/external_symbols.txt`). On upload, Sourcegraph injects an external symbol into every document that references it and has no entry of its own.

The rewriter depends on scip-java's out-of-spec SemanticDB fields, so its scip-java dependencies must match `SCIP_JAVA_VERSION`.
