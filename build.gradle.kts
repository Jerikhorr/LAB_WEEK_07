// Top-level build file
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // FIX: Use the new, standard alias
    alias(libs.plugins.secrets.gradle.plugin) apply false
}