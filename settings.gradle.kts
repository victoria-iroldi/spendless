pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "SpendLess"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":app")
include(":core")
include(":auth")
include(":lock")
include(":dashboard")
include(":transactions")
include(":add_transaction")
include(":settings")
include(":add_transaction:data")
include(":auth:data")
include(":auth:domain")
include(":add_transaction:domain")
include(":auth:presentation")
include(":core:data")
include(":core:domain")
include(":core:presentation")
include(":dashboard:data")
include(":dashboard:domain")
include(":dashboard:presentation")
include(":lock:data")
include(":lock:domain")
include(":lock:presentation")
include(":settings:data")
include(":settings:domain")
include(":settings:presentation")
include(":transactions:data")
include(":transactions:domain")
include(":transactions:presentation")
include(":add_transaction:presentation")
