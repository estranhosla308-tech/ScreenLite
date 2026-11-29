# Regras do ScreenLite para a build de release (R8/ProGuard).
# As Activities e o Service já ficam protegidos automaticamente pelas regras
# padrão do Android Gradle Plugin (qualquer classe citada no AndroidManifest.xml
# é mantida). As linhas abaixo cobrem casos específicos deste projeto.

# Mantém a anotação @Keep, caso seja usada no futuro.
-keep class androidx.annotation.Keep
-keepattributes *Annotation*

# Kotlin: evita avisos sobre metadados internos do compilador.
-dontwarn kotlin.**
-keepclassmembers class kotlin.Metadata { *; }
