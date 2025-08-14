plugins {
    alias(libs.plugins.android.fusedlibrary)
    `maven-publish`
}

androidFusedLibrary {
    namespace = "com.example.mylibrary"

    minSdk = 24

}

dependencies {
}
