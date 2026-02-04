pluginManagement {
    repositories {
        maven("https://maven.myket.ir") {
            name = "Myket"
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        maven("https://maven.myket.ir") {
            name = "Myket"
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "DiffUtiles"
include(":app")