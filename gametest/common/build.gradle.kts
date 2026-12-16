val enabledPlatforms = providers.gradleProperty("enabledPlatforms").get()

architectury {
    common(enabledPlatforms.split(","))
}

dependencies {
    implementation(libs.fabric.loader)
    api(libs.architectury.api)

    compileOnly(project(path = ":common"))
}
