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

scip-java links the generated `User#getEmail()` to `UserIF#getEmail()` because it overrides it, but on its own it has no link from `User#withEmail()`, `User.Builder#setEmail()`, or the field `User#email` back to that accessor. Two steps add those links:

1. `@InjectGeneratedFrom` on the model package makes Immutables put `@GeneratedFrom(attribute = "getEmail")` on each generated field, builder initializer, and `with*` method. It has no effect as a meta-annotation on the style.
2. [`tools/semanticdb-rewriter`](tools/semanticdb-rewriter) runs between scip-java's two phases. It reads that annotation from the SemanticDB files in `target/semanticdb-targetroot`, finds the accessor in the generated class's supertypes, and adds it to the member's `overridden_symbols` and `definition_relationships`. `scip-java index-semanticdb` then emits SCIP `implementation reference` and `definition` relationships, plus the inverse relationships on the accessor.

The rewriter depends on scip-java's out-of-spec SemanticDB fields, so its `semanticdb-java` version must match `SCIP_JAVA_VERSION`.
