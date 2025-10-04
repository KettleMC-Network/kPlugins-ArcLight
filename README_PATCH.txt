# Patch notes for kettle-plugins-1.18.2-ready (runtime errors fix)

This patch fixes the startup errors you saw:
- Unknown dependency in **kEssentials** (`kLoader- kLanguage`) → now two proper entries: `kLoader`, `kLanguage`.
- **kLoader** now **shades Libby** (net.byteflux:libby-bukkit:1.3.1) into the jar and makes the shaded jar the main artifact.
- `dependencies.json` now contains correct coordinates for **SLAMS**:
  `io.github.almighty-satan.slams:slams-core:1.2.2` and `...:slams-minimessage:1.2.2`,
  plus `org.hibernate:hibernate-core:5.6.15.Final`.

## Build
In the repo root:
```bash
./gradlew :kLoader:clean :kLoader:build
./gradlew :kLanguage:bukkit:clean :kLanguage:bukkit:build
./gradlew :kChat:clean :kChat:build
./gradlew :kEssentials:clean :kEssentials:build
```
Or use your existing *build-all* helper.

The new **kLoader** jar will now include Libby so it can download & load the runtime libs before other plugins start. Make sure `kLoader` loads at `STARTUP` (already configured) and that `kLanguage` and `kChat` depend on `kLoader` (already configured).