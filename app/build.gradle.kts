plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "br.com.screenlite.recorder"
    compileSdk = 35

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
    defaultConfig {
        applicationId = "br.com.screenlite.recorder"
        minSdk = 29
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            // Ofusca os nomes de classes/métodos e remove código/recursos não usados.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // Assina com a chave de debug padrão, só para o APK ficar instalável sem
            // precisar gerar/gerenciar uma keystore própria agora. Troque depois por uma
            // keystore sua para releases "oficiais" (veja README > Assinatura).
            signingConfig = signingConfigs.getByName("debug")
        }
        debug {
            // Build de teste rápido, sem ofuscação, para facilitar a leitura de erros de compilação.
            isMinifyEnabled = false
        }
    }
}
