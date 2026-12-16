dependencies {
    implementation(libs.fabric.loader)
    implementation(libs.fabric.api)
    implementation(libs.fabric.architectury)

    compileOnly(project(path = ":common"))
}
