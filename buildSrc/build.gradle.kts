plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
}

tasks.compileKotlin {
    compilerOptions.allWarningsAsErrors = true
}

dependencies {
    implementation("org.json:json:20200518")
}
