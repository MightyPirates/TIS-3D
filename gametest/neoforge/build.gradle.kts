repositories {
    maven("https://maven.neoforged.net/releases")
}

dependencies {
    neoForge(libs.neoforge.platform)
    implementation(libs.neoforge.architectury)

    implementation("net.neoforged:testframework:${libs.versions.neoforge.platform.get()}") {
        isTransitive = false
    }

    compileOnly(project(path = ":common"))
}
