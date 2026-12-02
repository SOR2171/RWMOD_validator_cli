import java.io.File

plugins {
    java
    application
}

group = "com.corrodinggames.rts"
version = "1.0.0"

sourceSets {
    main {
        java {
            setSrcDirs(listOf("src"))
        }
    }
    test {
        java {
            setSrcDirs(listOf("test"))
        }
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(17)
    options.compilerArgs.add("-nowarn")
}

val commonJvmArgs = listOf("-Xmx512m", "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8")

application {
    mainClass.set("com.corrodinggames.rts.validator.Main")
    applicationDefaultJvmArgs = commonJvmArgs
}

tasks.jar {
    manifest {
        attributes("Main-Class" to application.mainClass.get())
    }
}

tasks.named<JavaExec>("run") {
    jvmArgs(commonJvmArgs)
}

val coreAssetsProp = providers.gradleProperty("coreAssets")
val coreUnitsProp = providers.gradleProperty("coreUnits")
val modProp = providers.gradleProperty("mod").orElse(providers.gradleProperty("target"))
val gameVersionProp = providers.gradleProperty("gameVersion")
val strictWorkshopProp = providers.gradleProperty("strictWorkshop")
val jsonProp = providers.gradleProperty("json")
val verboseProp = providers.gradleProperty("verbose")
val envCoreAssets = providers.environmentVariable("RW_CORE_ASSETS")

val selfTest = tasks.register<JavaExec>("selfTest") {
    group = "verification"
    description = "Runs ValidatorSelfTest pure-JDK regression suite (-PcoreAssets=<dir> optional)."
    classpath = sourceSets.test.get().runtimeClasspath
    mainClass.set("com.corrodinggames.rts.validator.ValidatorSelfTest")
    jvmArgs(commonJvmArgs)
    val coreAssets = coreAssetsProp.orNull
    if (!coreAssets.isNullOrEmpty()) {
        args(coreAssets)
    }
}

tasks.named<Test>("test") {
    enabled = false
}

tasks.named("check") {
    dependsOn(selfTest)
}

fun detectCoreAssetsDir(modPath: String?): String? {
    if (modPath.isNullOrEmpty()) return null
    var cur: File? = File(modPath).absoluteFile
    if (cur != null && cur.isFile) {
        cur = cur.parentFile
    }
    while (cur != null) {
        val candidate = File(cur, "assets")
        if (File(candidate, "units").isDirectory) {
            return candidate.absolutePath
        }
        cur = cur.parentFile
    }
    return null
}

tasks.register<JavaExec>("validate") {
    group = "application"
    description = "Validates a .rwmod file or mod folder (-Pmod=<path>, defaults to parent directory ..; auto-detects game assets/ from -PcoreAssets, RW_CORE_ASSETS, ancestor directories, or bundled assets/)."
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("com.corrodinggames.rts.validator.Main")
    jvmArgs(commonJvmArgs)

    doFirst {
        val rawModPath = modProp.orNull
        if (rawModPath.isNullOrEmpty() && args.isNotEmpty()) {
            return@doFirst
        }
        val modPath = if (!rawModPath.isNullOrEmpty()) {
            rawModPath
        } else {
            projectDir.parentFile?.absolutePath
                ?: throw GradleException("Cannot resolve default mod directory (parent of ${projectDir.absolutePath}).")
        }

        val cliArgs = mutableListOf<String>()
        var resolvedCoreAssets = coreAssetsProp.orNull
        val envDirPath = envCoreAssets.orNull
        if (resolvedCoreAssets.isNullOrEmpty() && !envDirPath.isNullOrEmpty()) {
            val envDir = File(envDirPath)
            if (envDir.isDirectory) {
                resolvedCoreAssets = envDir.absolutePath
            }
        }
        if (resolvedCoreAssets.isNullOrEmpty() && coreUnitsProp.orNull.isNullOrEmpty()) {
            resolvedCoreAssets = detectCoreAssetsDir(modPath)
        }
        if (resolvedCoreAssets.isNullOrEmpty() && coreUnitsProp.orNull.isNullOrEmpty()) {
            val bundledAssets = File(projectDir, "assets")
            if (File(bundledAssets, "units").isDirectory) {
                resolvedCoreAssets = bundledAssets.absolutePath
            }
        }

        if (!resolvedCoreAssets.isNullOrEmpty()) {
            cliArgs += listOf("--core-assets", resolvedCoreAssets)
        }
        val coreUnits = coreUnitsProp.orNull
        if (!coreUnits.isNullOrEmpty()) {
            cliArgs += listOf("--core-units", coreUnits)
        }
        val gameVersion = gameVersionProp.orNull
        if (!gameVersion.isNullOrEmpty()) {
            cliArgs += listOf("--game-version", gameVersion)
        }
        if (strictWorkshopProp.orNull == "true") {
            cliArgs += "--strict-workshop"
        }
        if (jsonProp.orNull == "true") {
            cliArgs += "--json"
        }
        if (verboseProp.orNull == "true") {
            cliArgs += "-v"
        }
        cliArgs += modPath
        args = cliArgs
    }
}
