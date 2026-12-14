
plugins {
    java
}

group = "me.powerroulette"
version = "1.0.0"

repositories {
    maven {
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.277-stable")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
