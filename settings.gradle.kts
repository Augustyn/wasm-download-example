rootProject.name = "wasm-download-example"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        maven {
            name = "gradle plugins mirror"
            url = uri("https://your.gradle.plugins.mirrir.url")
            credentials {
                username = System.getenv("mirrorUsername") ?: ""
                password = System.getenv("mirrorPassword") ?: ""
            }
        }
        maven {
            name = "maven central mirror"
            url = uri("https://your.maven.central.url")
            credentials {
                username = System.getenv("mirrorUsername") ?: ""
                password = System.getenv("mirrorPassword") ?: ""
            }
        }
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenLocal()
        maven {
            name = "maven central mirror"
            url = uri("https://your.maven.central.url")
            credentials {
                username = System.getenv("mirrorUsername") ?: ""
                password = System.getenv("mirrorPassword") ?: ""
            }
        }
    }
}

include(":composeApp")
include(":server")
include(":shared")