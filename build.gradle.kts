import net.fabricmc.loom.api.LoomGradleExtensionAPI

plugins {
    java
    alias(libs.plugins.architectury)
    alias(libs.plugins.loom) apply false
    alias(libs.plugins.spotless)
}

val modId = providers.gradleProperty("modId").get()
val modVersion = providers.gradleProperty("modVersion").get()
val mavenGroup = providers.gradleProperty("mavenGroup").get()
val enabledPlatforms = providers.gradleProperty("enabledPlatforms").get()
val minecraftVersion: String = libs.versions.minecraft.get()

subprojects {
    apply(plugin = "java")
    apply(plugin = "pmd")
    apply(plugin = rootProject.libs.plugins.architectury.get().pluginId)
    apply(plugin = rootProject.libs.plugins.loom.get().pluginId)

    version = "${modVersion}+${gitRef()}"
    group = mavenGroup
    base.archivesName.set("${modId}-MC${minecraftVersion}-${project.name}")

    architectury {
        minecraft = minecraftVersion
    }

    configure<LoomGradleExtensionAPI> {
        noIntermediateMappings()
    }

    repositories {
        exclusiveContent {
            forRepository { maven("https://api.modrinth.com/maven") }
            filter { includeGroup("maven.modrinth") }
        }
        exclusiveContent {
            forRepository { maven("https://maven.blamejared.com") }
            filter {
                includeGroup("mezz.jei")
                includeGroup("net.mezzdev.config")
            }
        }
        exclusiveContent {
            forRepository { maven("https://fnuecke.github.io/maven") }
            filter { includeGroup("li.cil.markdown_manual") }
        }
    }

    dependencies {
        "minecraft"(rootProject.libs.minecraft)
        "compileOnly"("com.google.code.findbugs:jsr305:3.0.2")
    }

    configureJava()
    configurePmd()
    embedLicenses()
    configureIdeaExcludes()
}

val projectConfigurations = mapOf(
    "fabric" to "Fabric",
    "neoforge" to "NeoForge"
)

for (platform in enabledPlatforms.split(',')) {
    project(":$platform") {
        architectury {
            platformSetupLoomIde()
            loader(platform)
        }

        configure<LoomGradleExtensionAPI> {
            runs {
                named("client") { programArguments.addAll(devPlayerArgs()) }
            }
        }

        val common = configurations.create("common")
        val commonBundle = configurations.create("commonBundle")

        configurations {
            common.isCanBeResolved = true
            common.isCanBeConsumed = false

            compileClasspath.get().extendsFrom(common)
            runtimeClasspath.get().extendsFrom(common)
            getByName("development${projectConfigurations[platform]}").extendsFrom(common)

            commonBundle.isCanBeResolved = true
            commonBundle.isCanBeConsumed = false
        }

        dependencies {
            common(project(path = ":common")) { isTransitive = false }
            commonBundle(
                project(
                    path = ":common",
                    configuration = "transformProduction${projectConfigurations[platform]}"
                )
            ) { isTransitive = false }
        }

        tasks {
            jar {
                duplicatesStrategy = DuplicatesStrategy.EXCLUDE
                from(commonBundle.elements.map { jars -> jars.map { zipTree(it) } })
                exclude("architectury.common.json")
            }
        }
    }
}

for (platform in enabledPlatforms.split(',')) {
    project(":gametest-$platform") {
        architectury {
            platformSetupLoomIde()
            loader(platform)
        }

        val common = configurations.create("common")
        val bundle = configurations.create("bundle")

        configurations {
            common.isCanBeResolved = true
            common.isCanBeConsumed = false

            compileClasspath.get().extendsFrom(common)
            runtimeClasspath.get().extendsFrom(common)
            getByName("development${projectConfigurations[platform]}").extendsFrom(common)

            bundle.isCanBeResolved = true
            bundle.isCanBeConsumed = false
        }

        dependencies {
            common(project(path = ":gametest-common")) { isTransitive = false }
            bundle(
                project(
                    path = ":gametest-common",
                    configuration = "transformProduction${projectConfigurations[platform]}"
                )
            ) { isTransitive = false }
        }

        tasks.jar {
            val bundleFiles = configurations["bundle"]
            dependsOn(bundleFiles)
            from(bundleFiles.elements.map { files -> files.map { zipTree(it) } }) {
                exclude("architectury.common.json", "META-INF/MANIFEST.MF")
            }
            duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        }
    }
}

tasks.named("build") {
    dependsOn("apiJar", "apiSourcesJar")
}

spotless {
    java {
        target("**/src/*/java/li/cil/**/*.java")

        licenseHeader("/* SPDX-License-Identifier: MIT */\n\n")

        endWithNewline()
        trimTrailingWhitespace()
        removeUnusedImports()
        indentWithSpaces()
        importOrder("", "javax|java", "\\#")
    }

    format("packageInfo") {
        target("**/src/*/java/li/cil/**/package-info.java")

        licenseHeader("/* SPDX-License-Identifier: MIT */\n\n", "(/\\*\\*|//|@|package )")
    }
}

serializeArchitecturyTransforms()
registerGameTestTask()
registerPackageInfoTask()
registerLintTask()
registerApiJarTask(minecraftVersion)
configureMavenPublishing(minecraftVersion, "https://github.com/MightyPirates/TIS-3D")
