plugins {
    alias(libs.plugins.sidelo.compose.library)
    alias(libs.plugins.sidelo.publication)
}

sideloPublication {
    description.set("Miuix widgets, OS4 glass navigation, and theme from Sidelo")
}

android {
    namespace = "com.rosan.installer.ui.miuix"
}

dependencies {
    api(projects.uiCore)
    api(libs.miuix.core)
    api(libs.miuix.icons.symbol)
    api(libs.miuix.ui)

    implementation(libs.androidx.activity.compose)
    implementation(libs.miuix.glass)
    implementation(libs.miuix.material)
    implementation(libs.miuix.preference)
}
