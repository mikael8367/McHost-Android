package org.betterx.betterend.config;

import org.betterx.bclib.BCLib;
import org.betterx.bclib.config.EntryConfig;
import org.betterx.bclib.config.IdConfig;
import org.betterx.bclib.config.PathConfig;

/* JADX INFO: loaded from: base.apk:mchost-compat/betterend-4010-common-field.bin */
public class Configs {
    public static final PathConfig ENTITY_CONFIG = new PathConfig("betterend", "entities");
    public static final PathConfig BLOCK_CONFIG = new PathConfig("betterend", "blocks");
    public static final PathConfig ITEM_CONFIG = new PathConfig("betterend", "items");
    public static final IdConfig BIOME_CONFIG = new EntryConfig("betterend", "biomes");
    public static final PathConfig GENERATOR_CONFIG = new PathConfig("betterend", "generator", false);
    public static final PathConfig RECIPE_CONFIG = new PathConfig("betterend", "recipes");
    public static final PathConfig ENCHANTMENT_CONFIG = new PathConfig("betterend", "enchantments");
    public static final PathConfig CLENT_CONFIG = new PathConfig("betterend", "client", false);

    public static void saveConfigs() {
        ENTITY_CONFIG.saveChanges();
        BLOCK_CONFIG.saveChanges();
        BIOME_CONFIG.saveChanges();
        ITEM_CONFIG.saveChanges();
        GENERATOR_CONFIG.saveChanges();
        RECIPE_CONFIG.saveChanges();
        ENCHANTMENT_CONFIG.saveChanges();
        if (BCLib.isClient()) {
            CLENT_CONFIG.saveChanges();
        }
    }
}
