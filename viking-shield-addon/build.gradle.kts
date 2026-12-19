plugins {
    id("net.fabricmc.fabric-loom")
}

loom {
    mods {
        register("vikingmod") {
            sourceSet(sourceSets.main.get())
        }
    }
}

fabricApi {
    configureDataGeneration {
        client = true
        modId = "vikingmod"
    }
}

dependencies {
    minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
    implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")
    implementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")
}

sourceSets {
    main {
        java {
            srcDirs("src/main/java", "../vikingexpansion-26.4.1/src/main/java")
            include(
                "com/example/vikingmod/VikingMod.java",
                "com/example/vikingmod/item/ModItems.java",
                "com/example/vikingmod/item/VikingArmorMaterial.java"
            )
        }
        resources.setSrcDirs(emptyList<String>())
    }
}

tasks.processResources {
    from("src/main/resources")
    from("../vikingexpansion-26.4.1/src/main/resources") {
        exclude("assets/vikingmod/lang/en_us.json")
    }

    val modVersion = project.version
    inputs.property("version", modVersion)

    filesMatching("fabric.mod.json") {
        expand("version" to modVersion)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}
