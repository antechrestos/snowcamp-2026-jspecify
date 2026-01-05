
import net.ltgt.gradle.errorprone.errorprone
plugins {
	java
	id("org.springframework.boot") version "4.0.1"
	id("io.spring.dependency-management") version "1.1.7"
	id("net.ltgt.errorprone") version "4.3.0"
}

group = "com.demo"
version = "0.0.1-SNAPSHOT"
description = "Demo project for Jspecify & Spring Boot"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter-restclient")
	implementation("org.springframework.boot:spring-boot-starter-webmvc")
	testImplementation("org.springframework.boot:spring-boot-starter-restclient-test")
	testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	errorprone("com.google.errorprone:error_prone_core:2.42.0") // https://github.com/google/error-prone
	errorprone("com.uber.nullaway:nullaway:0.12.12") // https://github.com/uber/NullAway

}


tasks.withType<JavaCompile> {
	options.errorprone  {
		disableAllChecks = true // Other error prone checks are disabled
//		option("NullAway:OnlyNullMarked", "true") // Enable nullness checks only in null-marked code
		error("NullAway")
		option("NullAway:AnnotatedPackages", "org.demo.jspecify") // all packages :-)
		option("NullAway:JSpecifyMode", "true")
	}
	// Keep a JDK 17 baseline
	options.release = 17
}

tasks.withType<Test> {
	useJUnitPlatform()
}
