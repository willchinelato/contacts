plugins {
  kotlin("jvm") version "2.2.21"
  kotlin("plugin.spring") version "2.2.21"
  kotlin("plugin.jpa") version "2.2.21"

  id("org.springframework.boot") version "4.0.2"
  id("io.spring.dependency-management") version "1.1.7"

  id("org.jetbrains.kotlinx.kover") version "0.9.7"
  id("idea")
}

group = "com.github.willchinelato"
version = "0.0.1"
description = "A practical demonstration of the differences between a monolithic approach to business modeling and a layered architecture"

val mockitoAgent: Configuration = configurations.create("mockitoAgent")

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(21)
  }
}

repositories {
  mavenCentral()
}

dependencies {
  implementation("org.jetbrains.kotlin:kotlin-reflect")
  implementation("org.springframework.boot:spring-boot-starter-data-jpa")
  implementation("org.springframework.boot:spring-boot-starter-webmvc")
  implementation("tools.jackson.module:jackson-module-kotlin")

  testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
  testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")
  testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
  testImplementation("org.springframework.boot:spring-boot-testcontainers")
  testImplementation("org.testcontainers:testcontainers-junit-jupiter")
  testImplementation("org.testcontainers:testcontainers-postgresql")

  runtimeOnly("org.postgresql:postgresql")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")

  mockitoAgent("org.mockito:mockito-core") { isTransitive = false }
}

kotlin {
  compilerOptions {
    freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
  }
}

allOpen {
  annotation("jakarta.persistence.Entity")
}

tasks.withType<Test> {
  finalizedBy(tasks.koverHtmlReport)
  jvmArgs("-javaagent:${mockitoAgent.asPath}")
  useJUnitPlatform()
}

kover {
  reports {
    filters {
      excludes {
        classes("com.github.willchinelato.contacts.ContactsApplicationKt")
      }
    }
  }
}

idea {
  module {
    isDownloadJavadoc = true
    isDownloadSources = true
  }
}
