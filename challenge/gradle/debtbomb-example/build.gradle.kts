plugins {
    `java-library`
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
        vendor = JvmVendorSpec.ADOPTIUM
    }
}

sourceSets {
    // only necessary because source is not in the conventional location relative to this project
    getByName("main") {
        java.setSrcDirs(listOf("../../../dev.mccue.debtbomb.example/src"))
    }
}

dependencies {
    implementation(project(":debtbomb"))
    annotationProcessor(project(":debtbomb-processor"))
}

tasks.withType<JavaCompile>().configureEach {
    // https://github.com/gradle/gradle/issues/27660
    // options.compilerArgs.add("--processor-module-path")
    // options.compilerArgs.add("${annotationProcessor.asPath}")
    // options.compilerArgs.add("--add-modules")
    // options.compilerArgs.add("ALL-MODULE-PATH")

    // Due to lack of module-path support for annotation processing in Gradle, this is NOT
    // running as a module. Since the "upstream" processor library does not support legacy
    // ServiceLoader discovery, we name the processor explicitly as a discovery workaround.
    options.compilerArgs.add("-processor")
    options.compilerArgs.add("dev.mccue.debtbomb.processor.DebtBombProcessor")
}
