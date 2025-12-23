# Proguard rules for Sandwitch app

# Keep all classes in our app package
-keep class com.sandwitch.** { *; }

# Keep JSch library
-keep class com.jcraft.jsch.** { *; }
-keep interface com.jcraft.jsch.** { *; }

# Keep Android classes
-keep class androidx.** { *; }
-keep interface androidx.** { *; }

# Keep classes that are used via reflection
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
}

# Keep onEvent methods
-keepclasseswithmembers class * {
    public void on*(***);
}

# Preserve line numbers for stack traces
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep native methods
-keepclasseswithmembers class * {
    native <methods>;
}

# Keep enum classes
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Optimization settings
-optimizationpasses 5
-dontusemixedcaseclassnames

# Verbose output
-verbose

# Naming
-obfuscationdictionary dictionary.txt
-classnamestobemissed class2map.txt
