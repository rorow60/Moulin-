plugins {
    java
}

group = "dev.deaddinner"
version = "1.0.0"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    // Paper 26.3 (si la résolution échoue, mets la version exacte : voir https://papermc.io/downloads/paper)
    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
}

// Zip du resource pack -> embarqué dans le jar sous "pack.zip"
val zipPack by tasks.registering(Zip::class) {
    from("resourcepack")
    archiveFileName.set("pack.zip")
    destinationDirectory.set(layout.buildDirectory.dir("pack"))
    isPreserveFileTimestamps = false
    isReproducibleFileOrder = true
}

tasks.processResources {
    dependsOn(zipPack)
    from(zipPack) { into("/") }
    filesMatching("plugin.yml") { expand("version" to project.version) }
}

tasks.withType<JavaCompile>().configureEach { options.encoding = "UTF-8"; options.release.set(25) }
