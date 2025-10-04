# Disable remote Libby resolution (kLoader)

This Gradle script removes *any* Libby module dependency (old 'com.alessiodp' or 'net.byteflux')
from all configurations, so Gradle will no longer try to resolve Libby from remote repositories.

## How to apply

1) Put both files into `kLoader/` (same level as build.gradle).
2) In `kLoader/build.gradle`, **after** the `plugins {}` block, add:
   apply from: "kill-remote-libby.gradle"

Keep your local-jar setup (fileTree in `kLoader/libs` + shadowJar that shades only `internal`).

## Verify
- Run: `./gradlew :kLoader:dependencies --configuration compileClasspath`
  → There must be **no** `libby-*` coming from a repository; only local file entries.
