# Local Libby jars (glob)
Place the two files in `kLoader/libs/` (any compatible version, e.g. 1.2.0 or 1.3.1):
  - libby-bukkit-<version>.jar
  - libby-core-<version>.jar

The Gradle file uses a wildcard to pick them up automatically.

**Steps:**
1) Copy the two jars into `kLoader/libs/`
2) Ensure the shadow block from `kLoader/build-shadow-append.txt` is added to the bottom of `kLoader/build.gradle`
3) Build: `./gradlew :kLoader:clean :kLoader:build`
