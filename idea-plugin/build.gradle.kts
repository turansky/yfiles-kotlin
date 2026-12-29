import org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21

plugins {
    kotlin("jvm") version "2.5.0"
    id("org.jetbrains.intellij") version "1.17.3"
    id("io.github.turansky.kfc.version") version "19.26.0"
}

repositories {
    mavenCentral()
}

intellij {
    pluginName = "yfiles"

    type = "IU"
    version = "2024.1"

    plugins = listOf(
        "java",
        "org.jetbrains.kotlin",
        "JavaScript"
    )
}

tasks {
    compileKotlin {
        compilerOptions {
            jvmTarget = JVM_21
        }
    }

    runIde {
        jvmArgs(
            "-Xms1g",
            "-Xmx4g"
        )
    }

    patchPluginXml {
        sinceBuild = "241.*"
        untilBuild = "242.*"
    }

    publishPlugin {
        token = project.property("intellij.publish.token") as String
    }

    buildSearchableOptions {
        enabled = false
    }

    wrapper {
        gradleVersion = "9.9.4"
    }
}
