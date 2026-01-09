import org.springframework.boot.gradle.plugin.SpringBootPlugin

plugins {
  java
  id("org.springframework.boot") version "4.0.1"
  id("org.openapi.generator") version "7.18.0"
}

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(21)
  }
}

repositories {
  mavenCentral()
}

dependencies {
  implementation(platform(SpringBootPlugin.BOM_COORDINATES))
  implementation("com.fasterxml.jackson.core:jackson-annotations")
  implementation("com.fasterxml.jackson.core:jackson-core")
  implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
  implementation("org.apache.httpcomponents.client5:httpclient5:5.6")
  implementation("org.springframework.boot:spring-boot-starter")
  testImplementation("org.springframework.boot:spring-boot-starter-test")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
  useJUnitPlatform()
}

val basePackage = "com.gradle.develocity"
openApiGenerate {
  generatorName = "java"
  inputSpec = file("develocity-api-specification.yaml").toString()
  outputDir = file("build/generated/api").toString()
  ignoreFileOverride = file(".openapi-generator-ignore").toString()
  modelPackage = "$basePackage.model"
  apiPackage = "$basePackage.api"
  invokerPackage = "$basePackage.client"
  openapiNormalizer = mapOf("REF_AS_PARENT_IN_ALLOF" to "true")
  configOptions = mapOf(
    "library" to "apache-httpclient",
    "dateLibrary" to "java8",
    "openApiNullable" to "false",
    "useBeanValidation" to "false",
    "useJakartaEe" to "true",
    "disallowAdditionalPropertiesIfNotPresent" to "false",
    "additionalModelTypeAnnotations" to  "@com.fasterxml.jackson.annotation.JsonInclude(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL)",
    "sourceFolder" to "",  // makes IDEs like IntelliJ more reliably interpret the class packages.
    "containerDefaultToNull" to "true"
  )
}

val createApiVersionFile = tasks.register<CreateApiVersionFile>("createApiVersionFile") {
  specificationFile = file(openApiGenerate.inputSpec)
  outputFile = file(openApiGenerate.outputDir.map { "$it/api-version.txt" })
}

tasks.compileJava {
  dependsOn(createApiVersionFile)
}

sourceSets {
  main {
    java {
      srcDir(tasks.openApiGenerate)
    }
  }
}
