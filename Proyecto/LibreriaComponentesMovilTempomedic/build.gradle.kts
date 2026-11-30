plugins {
    id("java-library")
    kotlin("jvm") version "2.1.20"
    id("org.jetbrains.dokka") version "2.0.0"
}

group = "com.tempomedic"
version = "1.0.0"

repositories {
    mavenCentral()
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
    withSourcesJar()
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

// Configuración del archivo JAR distribuible (compatible con JavaBeans / NetBeans Matisse)
tasks.jar {
    archiveBaseName.set("TempoMedicComponentes")
    archiveVersion.set("1.0.0")

    manifest {
        attributes(
            "Implementation-Title" to "TempoMedic Componentes Swing",
            "Implementation-Version" to project.version
        )
    }

    val beans = listOf(
        "com/tempomedic/componentes/BuscadorCentro.class",
        "com/tempomedic/componentes/Correo.class",
        "com/tempomedic/componentes/Fecha.class",
        "com/tempomedic/componentes/Hora.class",
        "com/tempomedic/componentes/Medicamento.class",
        "com/tempomedic/componentes/Password.class",
        "com/tempomedic/componentes/Pin.class",
        "com/tempomedic/componentes/VerificarPassword.class"
    )
    beans.forEach { beanPath ->
        manifest.attributes(mapOf("Java-Bean" to "True"), beanPath)
    }
}

//empaquetar la documentación técnica estilo JavaDoc
tasks.register<Jar>("javadocJar") {
    dependsOn(tasks.dokkaHtml)
    archiveBaseName.set("TempoMedicComponentes")
    archiveVersion.set("1.0.0")
    archiveClassifier.set("javadoc")
    from(tasks.dokkaHtml.flatMap { it.outputDirectory })
}