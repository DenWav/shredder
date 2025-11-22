plugins {
    `java-library`
    `maven-publish`
}

group = "dev.denwav.shredder"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    compileOnlyApi("org.jspecify:jspecify:1.0.0")

    compileOnly("com.squareup.moshi:moshi:1.15.2")
    compileOnly("com.fasterxml.jackson.core:jackson-databind:2.20.1")
    compileOnly("tools.jackson.core:jackson-databind:3.0.1")
    compileOnly("com.cedarsoftware:json-io:4.62.0")
    compileOnly("com.owlike:genson:1.6")
    compileOnly("org.json:json:20250517")

    testImplementation(compileOnly("com.google.code.gson:gson:2.13.2")!!)

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("org.assertj:assertj-core:3.27.6")
    testImplementation("com.google.jimfs:jimfs:1.3.1")

    val injectResourcesVersion = "1.0.0"
    testImplementation("io.hosuaby:inject-resources-core:$injectResourcesVersion")
    testImplementation("io.hosuaby:inject-resources-junit-jupiter:$injectResourcesVersion")

    testImplementation("ch.qos.logback:logback-classic:1.5.21")
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        register<MavenPublication>("maven") {
            from(components["java"])

            groupId = project.group as String
            artifactId = project.name
            version = project.version as String

            withoutBuildIdentifier()

            pom {
                val repoUrl = "https://github.com/DenWav/shredder"

                name = "shredder"
                description = "Simple library for dealing with Mojang bundler jars"
                url = repoUrl
                inceptionYear = "2025"

                licenses {
                    license {
                        name = "MIT"
                        url = "$repoUrl/blob/main/license.txt"
                        distribution = "repo"
                    }
                }

                issueManagement {
                    system = "GitHub"
                    url = "$repoUrl/issues"
                }

                developers {
                    developer {
                        id = "DenWav"
                        name = "Kyle Wood"
                        email = "kyle@denwav.dev"
                        url = "https://github.com/DenWav"
                    }
                }

                scm {
                    url = repoUrl
                    connection = "scm:git:$repoUrl.git"
                    developerConnection = connection
                }
            }
        }
    }
}
