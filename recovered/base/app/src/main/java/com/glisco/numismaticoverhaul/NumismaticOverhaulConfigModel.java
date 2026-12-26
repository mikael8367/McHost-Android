package com.glisco.numismaticoverhaul;

import blue.endless.jankson.Comment;
import com.unity3d.services.UnityAdsConstants;
import io.github.ladysnake.pal.AbilitySource;
import io.wispforest.owo.config.Option;
import io.wispforest.owo.config.annotation.Config;
import io.wispforest.owo.config.annotation.Modmenu;
import io.wispforest.owo.config.annotation.Nest;
import io.wispforest.owo.config.annotation.RestartRequired;
import io.wispforest.owo.config.annotation.Sync;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfigModel.class */
@Modmenu(modId = NumismaticOverhaul.MOD_ID)
@Config(name = NumismaticOverhaul.MOD_ID, wrapperName = "NumismaticOverhaulConfig")
public class NumismaticOverhaulConfigModel {

    @Comment("Whether villagers should use Numismatic currency for trading")
    @RestartRequired
    public boolean enableVillagerTrading = true;

    @Comment("Whether Numismatic currency should be injected into the loot tables of loot chests")
    @RestartRequired
    public boolean generateCurrencyInChests = true;

    @Comment("Where the purse in your inventory should be placed on the X axis")
    public int pursePositionX = 27;

    @Comment("Where the purse in your inventory should be placed on the Y axis")
    public int pursePositionY = -28;

    @Comment("Where the notification for adding/removing money from the purse should be (requires rejoining to apply)")
    @Sync(Option.SyncMode.INFORM_SERVER)
    public MoneyMessageLocation moneyMessageLocation = MoneyMessageLocation.ACTIONBAR;

    @Nest
    public LootOptions lootOptions = new LootOptions();

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfigModel$LootOptions.class */
    public static class LootOptions {

        @Comment("Affects money gained from Desert Temple chests")
        public int desertMinLoot = 300;

        @Comment("Affects money gained from Desert Temple chests")
        public int desertMaxLoot = 1200;

        @Comment("Affects money gained from Dungeon and Mineshaft chests")
        public int dungeonMinLoot = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;

        @Comment("Affects money gained from Dungeon and Mineshaft chests")
        public int dungeonMaxLoot = AbilitySource.FREE;

        @Comment("Affects money gained from Bastion, Stronghold, Outpost and Buried Treasure chests")
        public int structureMinLoot = 1500;
        public int structureMaxLoot = 4000;
        public int strongholdLibraryMinLoot = AbilitySource.FREE;
        public int strongholdLibraryMaxLoot = 6000;
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfigModel$MoneyMessageLocation.class */
    public enum MoneyMessageLocation {
        ACTIONBAR,
        CHAT,
        DISABLED
    }
}
