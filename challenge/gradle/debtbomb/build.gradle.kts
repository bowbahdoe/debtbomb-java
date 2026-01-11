plugins {
    `java-library`
}

sourceSets {
    // only necessary because source is not in the conventional location relative to this project
    getByName("main") {
        java.setSrcDirs(listOf("../../../dev.mccue.debtbomb/src"))
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
        vendor = JvmVendorSpec.ADOPTIUM
    }
}

dependencies {
}
