plugins {
    kotlin("jvm") version "2.3.21"
    // kotlin插件，表明面向JVM
    application
}

kotlin {
    jvmToolchain(21)
    // 表明使用JAVA编译器和虚拟机21版本
}

application {
    mainClass = "MainKt"
    applicationDefaultJvmArgs = listOf("--enable-native-access=ALL-UNNAMED")
}

repositories {
    mavenCentral()
    // 指定了应于程序依赖项的来源
}

dependencies {
    implementation(libs.datetime.jvm)
    implementation(libs.mordant)
    // 指定依赖项本身
}
