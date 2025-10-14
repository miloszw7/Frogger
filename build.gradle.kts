plugins {
    application
    id("java")
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "milosz"
version = "1.0.0"

repositories {
    mavenCentral()
}

val mockitoAgent = configurations.create("mockitoAgent")

dependencies {
    implementation("org.apache.commons:commons-csv:1.12.0")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.vintage:junit-vintage-engine")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("com.pholser:junit-quickcheck-core:1.0")
    testImplementation("com.pholser:junit-quickcheck-generators:1.0")
    testImplementation("org.mockito:mockito-core:5.14.+")
    testImplementation("org.testfx:testfx-core:4.0.16-alpha")
    testImplementation ("org.mockito:mockito-junit-jupiter:5.0.0")
    testImplementation ("org.junit.jupiter:junit-jupiter:5.8.1")
    mockitoAgent("org.mockito:mockito-core:5.14.+") { isTransitive = false }
    implementation("org.openjfx:javafx-base:21")
    implementation("org.openjfx:javafx-graphics:21")
    implementation("org.openjfx:javafx-controls:21")
    implementation("org.openjfx:javafx-media:21")
    implementation(files("./lib/Game_Engine.jar"))
}

tasks.test {
    useJUnitPlatform()
    doFirst {
        jvmArgs("-javaagent:${mockitoAgent.singleFile}")
    }
}


application {
    mainClass = "controller.Main"
    applicationDefaultJvmArgs = listOf(
        "--module-path",
        "/path/to/javafx-sdk-21/lib",
        "--add-modules",
        "javafx.controls,javafx.graphics,javafx.media,javafx.base"
    )
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21

    sourceSets {
        main {
            java {
                srcDirs("src/main/java")
            }
            resources {
                srcDirs("src/main/resources")
            }
        }
    }
}

tasks.withType<Copy> {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}


javafx {
    version = "22.0.1"
    modules = listOf("javafx.controls", "javafx.fxml")
}

