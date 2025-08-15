plugins {
	java
	id("org.springframework.boot") version "3.5.3"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "com.makoks1ch"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	//Spring
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa:3.5.3")
	implementation("org.springframework.boot:spring-boot-starter-data-jpa:3.5.3")
	implementation("org.springframework.boot:spring-boot-starter-actuator:3.5.3")
	implementation("org.springframework.boot:spring-boot-starter-validation:3.5.3")

	//PostgresSQL
	implementation("org.postgresql:postgresql:42.7.7")

	//Lombok
	compileOnly("org.projectlombok:lombok:1.18.38")

	//Test
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
