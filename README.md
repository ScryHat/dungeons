# ScryHat Dungeons

A Minecraft 26.2 mod for dungeons. This starter includes Fabric and NeoForge
entrypoints but no gameplay yet.

With JDK 25 installed, run `./gradlew :fabric:build :neoforge:build`
(`gradlew.bat :fabric:build :neoforge:build` on Windows). Use the JAR for
your loader from `fabric/build/libs/` or `neoforge/build/libs/`, not both.

Both loaders compile `common/src/main/java`. Keep loader-specific code in
`fabric/` and `neoforge/`. The mod ID is `scryhat_dungeons`.

## Releases

Dungeons is unpublished. Pull requests, non-main branches and tags run
read-only builds. A push to `main` must pass the same Fabric and NeoForge
builds and tests on JDK 25 before the shared ScryHat publisher runs.

Only a root `release.json` declares release intent. Leave it absent while
developing the starter. For a release, update the subproject version in
`build.gradle` and commit `release.json` with exactly three fields:
`version`, `channel` and a plain-text `changelog`. Use `beta` for
`x.y.z-beta.N` or `stable` for `x.y.z`. The publisher does not inject a
version: both built JAR descriptors must match `version` exactly.
