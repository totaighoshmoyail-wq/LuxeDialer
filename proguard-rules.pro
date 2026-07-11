# Hilt / Dagger
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
# Room
-keep class * extends androidx.room.RoomDatabase
-keepclassmembers class * { @androidx.room.* <methods>; }
# Keep model classes used with Room / DataStore serialization
-keep class com.luxe.dialer.domain.model.** { *; }
