Kettle Plugins - Fixed Sources

Build with JDK 17 or upgrade the Gradle wrapper to >= 8.4.
Build order:
  1) kLanguage (this embeds :core into the Bukkit jar)
  2) kLoader
  3) kChat
  4) kEssentials

Place the built jars into your /plugins folder.

kLoader downloads runtime libs from src/main/resources/dependencies.json:
  - org.hibernate:hibernate-core:5.6.15.Final
  - io.github.almightysatan:slams:REPLACE_WITH_VERSION
  - io.github.almightysatan:slams-minimessage:REPLACE_WITH_VERSION
  - net.kettlemc:kcommon-bukkit:REPLACE_WITH_VERSION

Replace the placeholder versions with the ones you actually use in your Gradle files.
