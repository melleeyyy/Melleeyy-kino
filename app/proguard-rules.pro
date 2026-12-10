# yt-dlp and its FFmpeg helper are loaded through reflection and JNI, so their classes and
# native methods must keep their original names when R8 shrinks the app.
-keep class com.yausername.** { *; }
-keepclassmembers class com.yausername.** { *; }
-dontwarn com.yausername.**

# JNI entry points anywhere in the app.
-keepclasseswithmembernames class * {
    native <methods>;
}

# Metadata the Compose runtime and the Kotlin reflection in libraries still read.
-keepattributes *Annotation*, Signature, InnerClasses, EnclosingMethod

# Optional providers these libraries mention but never ship.
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
