# scip-java + Immutables

A small Maven project whose value types use [Immutables](https://immutables.github.io/) with the naming settings of [HubSpot's style](https://github.com/HubSpot/hubspot-immutables/blob/master/hubspot-style/src/main/java/com/hubspot/immutables/style/HubSpotStyle.java#L20-L23): `UserIF` generates `User` and `AbstractTeam` generates `Team`, with `get*`/`is*` accessors and `set*` builder methods. The goal is to index it with [scip-java](https://github.com/sourcegraph/scip-java) and build an extension that adds synthetic symbols for navigating the generated members.

Requires JDK 17+ and Maven. `make tools` downloads pinned scip-java and scip binaries into `.tools/`.

```sh
make index           # scip-java index -> index.scip
make snapshot        # regenerate snapshots/ from the index
make check-snapshot  # fail if snapshots/ differs from what is committed
```

`snapshots/` holds the golden output of `scip snapshot`, including the Immutables-generated sources under `snapshots/target/generated-sources/`. The JDK major version appears in symbols (`jdk 21`), so regenerate snapshots with the same JDK.

The generated `User#getEmail()` already has an `implementation` relationship to `UserIF#getEmail()`, but `User#withEmail()` and `User.Builder#setEmail()` have no link back to the property they set.
