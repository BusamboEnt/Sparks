# Add default ProGuard rules file for the Android app.
# For more details, see:
# http://developer.android.com/guide/developing/tools/proguard.html

# Uncomment the following line to preserve the line number information
# for debugging stack traces:
#-keepattributes SourceFile,LineNumberTable

# Keep public classes that extend Android components
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application
-keep public class * extends android.app.Fragment
