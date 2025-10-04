repositories {
    mavenLocal()
    mavenCentral()
    maven {
        name = "spigotmc-repo"
        url = uri("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
    }
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
    maven {
        name = "sonatype"
        url = uri("https://oss.sonatype.org/content/groups/public/")
    }
    maven {
        name = "alessiodpRepoReleases"
        url = uri("https://repo.alessiodp.com/releases/")
    }
    maven {
        name = "jitpack"
        url = uri("https://jitpack.io")
    }
}
