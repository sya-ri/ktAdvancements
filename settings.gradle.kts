plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "ktAdvancements"

include(":api")
file("./runtime").list().forEach {
    if (it.matches("v\\d+_\\d+(_\\d+)?".toRegex())) {
        include(":runtime:$it")
        if (it != "v1_17_1") {
            project(":runtime:$it").buildFileName = "../server.gradle.kts"
        }
    }
}
include(":runtime")
include(":runtime-mojang")
include(":store:mysql")
include(":store:sqlite")
include(":example")
include(":game-test")
