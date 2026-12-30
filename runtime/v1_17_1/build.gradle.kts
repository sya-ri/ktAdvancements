import io.papermc.paperweight.userdev.internal.setup.UserdevSetupTask

plugins {
    java
}

// Paperweight's mapping workers require Java 21. The 1.17.1 bundle's ForgeFlower
// must still use Java 17 to reproduce the source its patches were generated from.
val legacyDecompiler = sourceSets.create("legacyDecompiler")
val legacyDecompilerJar = tasks.register<Jar>("legacyDecompilerJar") {
    from(legacyDecompiler.output)
    destinationDirectory.set(layout.buildDirectory.dir("tools"))
    archiveFileName.set("legacy-decompiler.jar")
    val java17 = javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
    manifest.attributes(
        "Main-Class" to "LegacyForgeFlower",
        "Java-Executable" to java17.get().executablePath.asFile.absolutePath,
    )
}

tasks.withType<UserdevSetupTask>().configureEach {
    decompilerConfig.setFrom(legacyDecompilerJar, configurations.named("decompiler"))
}
