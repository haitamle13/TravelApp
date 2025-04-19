plugins {
    id("com.android.application")
    id("com.google.gms.google-services")  // Ajout du plugin Google services
}

android {
    namespace = "com.example.travelapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.travelapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Import the Firebase BoM (Bill of Materials)
    implementation(platform("com.google.firebase:firebase-bom:33.12.0"))

    // Firebase Analytics (sans version car gérée par le BoM)
    implementation("com.google.firebase:firebase-analytics")

    // Autres produits Firebase dont vous aurez besoin
    implementation("com.google.firebase:firebase-auth")         // Authentification
    implementation("com.google.firebase:firebase-firestore")    // Base de données Cloud Firestore
    implementation("com.google.firebase:firebase-storage")      // Stockage d'images

    // Dépendances Android standard
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Glide pour les images
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Retrofit pour API
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Google Maps
    implementation("com.google.android.gms:play-services-maps:18.2.0")

    // CircleImageView pour les images de profil circulaires
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // Material Design
    implementation("com.google.android.material:material:1.11.0")
    implementation(libs.activity)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.test:runner:1.5.2")
    androidTestImplementation("androidx.test:rules:1.5.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity:1.8.2")  // Version compatible avec SDK 34
}