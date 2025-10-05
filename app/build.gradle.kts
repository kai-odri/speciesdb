plugins {
    java
    war
    application
    // Eclipse / WTP generation
    id("eclipse")
    id("eclipse-wtp")
}

group = "speciesapp"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application {
    // Correct Kotlin DSL setter
    mainClass.set("speciesapp.Main")
}

dependencies {
    // JUnit (explicit version rather than libs.*)
    testImplementation("org.junit.jupiter:junit-jupiter:5.9.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.9.2")

    // Guava (example replacement for libs.guava)
    implementation("com.google.guava:guava:31.1-jre")

    // Jakarta Servlet API (compileOnly because Jetty provides runtime)
    compileOnly("jakarta.servlet:jakarta.servlet-api:5.0.0")

    // JSTL (Jakarta)
    implementation("jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:2.0.0")
    runtimeOnly("org.glassfish.web:jakarta.servlet.jsp.jstl:2.0.0")

    // Jetty (embedded) + JSP support
    implementation("org.eclipse.jetty:jetty-server:11.0.17")
    implementation("org.eclipse.jetty:jetty-servlet:11.0.17")
    implementation("org.eclipse.jetty:jetty-webapp:11.0.17")
    implementation("org.eclipse.jetty:apache-jsp:11.0.17")
    implementation("org.eclipse.jetty:jetty-annotations:11.0.17")
    implementation("org.eclipse.jetty:jetty-jndi:11.0.17")

    // MySQL / MariaDB connector
    implementation("mysql:mysql-connector-java:8.0.33")
}

java {
    toolchain {
        // Use a JDK version you actually have installed
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.test {
    useJUnitPlatform()
}

