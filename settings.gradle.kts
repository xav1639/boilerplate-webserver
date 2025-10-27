pluginManagement {
    includeBuild("build-logic")
}

rootProject.name = "boilerplate-webserver"

include("controller")
include("data-access")
include("common")
include("functional-tests")
