plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.google.devtools.ksp") version "2.3.15" apply false
}

tasks.register<Delete>("clean") {
    group = "build"
    description = "Delete the build directory to obtain a clean project"
    delete(getLayout().buildDirectory)
}