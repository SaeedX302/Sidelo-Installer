plugins {
    alias(libs.plugins.sidelo.compose.library)
    alias(libs.plugins.sidelo.publication)
}

sideloPublication {
    description.set("Material 3 Expressive widgets and theme from Sidelo")
}

android {
    namespace = "com.rosan.installer.ui.md3"
}

dependencies {
    api(projects.uiCore)
    api(libs.compose.material3)

    implementation(libs.androidx.activity.compose)
    implementation(libs.miuix.material)

    testImplementation(libs.kotlin.test.junit)
}
