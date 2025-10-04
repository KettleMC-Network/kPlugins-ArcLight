# Integrate kCommon as a submodule (multi-project build)

1) Open `settings.gradle` at the **project root** (the one that already includes :kLoader, :kLanguage, :kEssentials, :kChat)
   and add:
      include(':kCommon')
      project(':kCommon').projectDir = file('kCommon')

   Or copy the content from `settings.gradle.append-kCommon.txt`.

2) Append the snippet from `kEssentials/build.gradle.append-kCommon.txt` to `kEssentials/build.gradle`.
   This makes kEssentials:
     - compile against :kCommon
     - shade :kCommon into the final kEssentials jar through the `internal` configuration
     - exclude any old local stubs under `net/kettlemc/kcommon/**`

3) (Optional) If **kChat** also uses kCommon in your sources, do the same there.

4) Remove any old stub classes we previously added under:
     - kEssentials/src/main/java/net/kettlemc/kcommon/**
     - kChat/src/main/java/net/kettlemc/kcommon/**   (only if present)
   (The exclusion in step 2 prevents duplicate-class compile errors, but cleaning them up is better.)

5) Build:
      ./gradlew :kCommon:clean :kEssentials:clean
      ./gradlew :kEssentials:build

   The resulting jar will contain kCommon shaded into kEssentials.
   Deploy `kEssentials/build/libs/kEssentials-*.jar` to your server's /plugins.

Notes:
- If kCommon source refers to external libraries (e.g., 'slams'), ensure those are provided as either
  real dependencies or keep our minimal stubs in each plugin that needs them.
- If you want kCommon to be a separate plugin (usually not needed), you'd need a plugin.yml in kCommon.
  In this setup, kCommon is a pure library and is shaded into kEssentials.
