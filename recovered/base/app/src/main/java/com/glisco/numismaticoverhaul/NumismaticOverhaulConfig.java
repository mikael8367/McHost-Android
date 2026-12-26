package com.glisco.numismaticoverhaul;

import blue.endless.jankson.Jankson;
import io.wispforest.owo.config.ConfigWrapper;
import io.wispforest.owo.config.Option;
import java.util.function.Consumer;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfig.class */
public class NumismaticOverhaulConfig extends ConfigWrapper<NumismaticOverhaulConfigModel> {
    public final Keys keys;
    private final Option<Boolean> enableVillagerTrading;
    private final Option<Boolean> generateCurrencyInChests;
    private final Option<Integer> pursePositionX;
    private final Option<Integer> pursePositionY;
    private final Option<NumismaticOverhaulConfigModel.MoneyMessageLocation> moneyMessageLocation;
    private final Option<Integer> lootOptions_desertMinLoot;
    private final Option<Integer> lootOptions_desertMaxLoot;
    private final Option<Integer> lootOptions_dungeonMinLoot;
    private final Option<Integer> lootOptions_dungeonMaxLoot;
    private final Option<Integer> lootOptions_structureMinLoot;
    private final Option<Integer> lootOptions_structureMaxLoot;
    private final Option<Integer> lootOptions_strongholdLibraryMinLoot;
    private final Option<Integer> lootOptions_strongholdLibraryMaxLoot;
    public final LootOptions_ lootOptions;

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfig$Keys.class */
    public static class Keys {
        public final Option.Key enableVillagerTrading = new Option.Key("enableVillagerTrading");
        public final Option.Key generateCurrencyInChests = new Option.Key("generateCurrencyInChests");
        public final Option.Key pursePositionX = new Option.Key("pursePositionX");
        public final Option.Key pursePositionY = new Option.Key("pursePositionY");
        public final Option.Key moneyMessageLocation = new Option.Key("moneyMessageLocation");
        public final Option.Key lootOptions_desertMinLoot = new Option.Key("lootOptions.desertMinLoot");
        public final Option.Key lootOptions_desertMaxLoot = new Option.Key("lootOptions.desertMaxLoot");
        public final Option.Key lootOptions_dungeonMinLoot = new Option.Key("lootOptions.dungeonMinLoot");
        public final Option.Key lootOptions_dungeonMaxLoot = new Option.Key("lootOptions.dungeonMaxLoot");
        public final Option.Key lootOptions_structureMinLoot = new Option.Key("lootOptions.structureMinLoot");
        public final Option.Key lootOptions_structureMaxLoot = new Option.Key("lootOptions.structureMaxLoot");
        public final Option.Key lootOptions_strongholdLibraryMinLoot = new Option.Key("lootOptions.strongholdLibraryMinLoot");
        public final Option.Key lootOptions_strongholdLibraryMaxLoot = new Option.Key("lootOptions.strongholdLibraryMaxLoot");
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfig$LootOptions.class */
    public interface LootOptions {
        int desertMinLoot();

        void desertMinLoot(int i4);

        int desertMaxLoot();

        void desertMaxLoot(int i4);

        int dungeonMinLoot();

        void dungeonMinLoot(int i4);

        int dungeonMaxLoot();

        void dungeonMaxLoot(int i4);

        int structureMinLoot();

        void structureMinLoot(int i4);

        int structureMaxLoot();

        void structureMaxLoot(int i4);

        int strongholdLibraryMinLoot();

        void strongholdLibraryMinLoot(int i4);

        int strongholdLibraryMaxLoot();

        void strongholdLibraryMaxLoot(int i4);
    }

    private NumismaticOverhaulConfig() {
        super(NumismaticOverhaulConfigModel.class);
        this.keys = new Keys();
        this.enableVillagerTrading = optionForKey(this.keys.enableVillagerTrading);
        this.generateCurrencyInChests = optionForKey(this.keys.generateCurrencyInChests);
        this.pursePositionX = optionForKey(this.keys.pursePositionX);
        this.pursePositionY = optionForKey(this.keys.pursePositionY);
        this.moneyMessageLocation = optionForKey(this.keys.moneyMessageLocation);
        this.lootOptions_desertMinLoot = optionForKey(this.keys.lootOptions_desertMinLoot);
        this.lootOptions_desertMaxLoot = optionForKey(this.keys.lootOptions_desertMaxLoot);
        this.lootOptions_dungeonMinLoot = optionForKey(this.keys.lootOptions_dungeonMinLoot);
        this.lootOptions_dungeonMaxLoot = optionForKey(this.keys.lootOptions_dungeonMaxLoot);
        this.lootOptions_structureMinLoot = optionForKey(this.keys.lootOptions_structureMinLoot);
        this.lootOptions_structureMaxLoot = optionForKey(this.keys.lootOptions_structureMaxLoot);
        this.lootOptions_strongholdLibraryMinLoot = optionForKey(this.keys.lootOptions_strongholdLibraryMinLoot);
        this.lootOptions_strongholdLibraryMaxLoot = optionForKey(this.keys.lootOptions_strongholdLibraryMaxLoot);
        this.lootOptions = new LootOptions_();
    }

    private NumismaticOverhaulConfig(Consumer<Jankson.Builder> janksonBuilder) {
        super(NumismaticOverhaulConfigModel.class, janksonBuilder);
        this.keys = new Keys();
        this.enableVillagerTrading = optionForKey(this.keys.enableVillagerTrading);
        this.generateCurrencyInChests = optionForKey(this.keys.generateCurrencyInChests);
        this.pursePositionX = optionForKey(this.keys.pursePositionX);
        this.pursePositionY = optionForKey(this.keys.pursePositionY);
        this.moneyMessageLocation = optionForKey(this.keys.moneyMessageLocation);
        this.lootOptions_desertMinLoot = optionForKey(this.keys.lootOptions_desertMinLoot);
        this.lootOptions_desertMaxLoot = optionForKey(this.keys.lootOptions_desertMaxLoot);
        this.lootOptions_dungeonMinLoot = optionForKey(this.keys.lootOptions_dungeonMinLoot);
        this.lootOptions_dungeonMaxLoot = optionForKey(this.keys.lootOptions_dungeonMaxLoot);
        this.lootOptions_structureMinLoot = optionForKey(this.keys.lootOptions_structureMinLoot);
        this.lootOptions_structureMaxLoot = optionForKey(this.keys.lootOptions_structureMaxLoot);
        this.lootOptions_strongholdLibraryMinLoot = optionForKey(this.keys.lootOptions_strongholdLibraryMinLoot);
        this.lootOptions_strongholdLibraryMaxLoot = optionForKey(this.keys.lootOptions_strongholdLibraryMaxLoot);
        this.lootOptions = new LootOptions_();
    }

    public static NumismaticOverhaulConfig createAndLoad() {
        NumismaticOverhaulConfig wrapper = new NumismaticOverhaulConfig();
        wrapper.load();
        return wrapper;
    }

    public static NumismaticOverhaulConfig createAndLoad(Consumer<Jankson.Builder> janksonBuilder) {
        NumismaticOverhaulConfig wrapper = new NumismaticOverhaulConfig(janksonBuilder);
        wrapper.load();
        return wrapper;
    }

    public boolean enableVillagerTrading() {
        return ((Boolean) this.enableVillagerTrading.value()).booleanValue();
    }

    public void enableVillagerTrading(boolean value) {
        this.enableVillagerTrading.set(Boolean.valueOf(value));
    }

    public boolean generateCurrencyInChests() {
        return ((Boolean) this.generateCurrencyInChests.value()).booleanValue();
    }

    public void generateCurrencyInChests(boolean value) {
        this.generateCurrencyInChests.set(Boolean.valueOf(value));
    }

    public int pursePositionX() {
        return ((Integer) this.pursePositionX.value()).intValue();
    }

    public void pursePositionX(int value) {
        this.pursePositionX.set(Integer.valueOf(value));
    }

    public int pursePositionY() {
        return ((Integer) this.pursePositionY.value()).intValue();
    }

    public void pursePositionY(int value) {
        this.pursePositionY.set(Integer.valueOf(value));
    }

    public NumismaticOverhaulConfigModel.MoneyMessageLocation moneyMessageLocation() {
        return (NumismaticOverhaulConfigModel.MoneyMessageLocation) this.moneyMessageLocation.value();
    }

    public void moneyMessageLocation(NumismaticOverhaulConfigModel.MoneyMessageLocation value) {
        this.moneyMessageLocation.set(value);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/NumismaticOverhaulConfig$LootOptions_.class */
    public class LootOptions_ implements LootOptions {
        public LootOptions_() {
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int desertMinLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_desertMinLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void desertMinLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_desertMinLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int desertMaxLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_desertMaxLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void desertMaxLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_desertMaxLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int dungeonMinLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_dungeonMinLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void dungeonMinLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_dungeonMinLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int dungeonMaxLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_dungeonMaxLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void dungeonMaxLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_dungeonMaxLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int structureMinLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_structureMinLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void structureMinLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_structureMinLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int structureMaxLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_structureMaxLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void structureMaxLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_structureMaxLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int strongholdLibraryMinLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_strongholdLibraryMinLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void strongholdLibraryMinLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_strongholdLibraryMinLoot.set(Integer.valueOf(value));
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public int strongholdLibraryMaxLoot() {
            return ((Integer) NumismaticOverhaulConfig.this.lootOptions_strongholdLibraryMaxLoot.value()).intValue();
        }

        @Override // com.glisco.numismaticoverhaul.NumismaticOverhaulConfig.LootOptions
        public void strongholdLibraryMaxLoot(int value) {
            NumismaticOverhaulConfig.this.lootOptions_strongholdLibraryMaxLoot.set(Integer.valueOf(value));
        }
    }
}
