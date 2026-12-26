package com.terraformersmc.terraform.boat.api.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.class_2960;
import net.minecraft.class_554;
import net.minecraft.class_5601;
import net.minecraft.class_7752;
import net.minecraft.class_7753;
import net.minecraft.class_7754;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/api/client/TerraformBoatClientHelper.class */
@Environment(EnvType.CLIENT)
public final class TerraformBoatClientHelper {
    private TerraformBoatClientHelper() {
    }

    private static class_2960 getLayerId(class_2960 boatId, boolean raft, boolean chest) {
        String str;
        if (raft) {
            str = chest ? "chest_raft/" : "raft/";
        } else {
            str = chest ? "chest_boat/" : "boat/";
        }
        String prefix = str;
        return new class_2960(boatId.method_12836(), prefix + boatId.method_12832());
    }

    public static class_5601 getLayer(class_2960 boatId, boolean raft, boolean chest) {
        return new class_5601(getLayerId(boatId, raft, chest), "main");
    }

    private static EntityModelLayerRegistry.TexturedModelDataProvider getTexturedModelDataProvider(boolean raft, boolean chest) {
        if (raft) {
            return chest ? class_7753::method_45709 : class_7754::method_45714;
        }
        return chest ? class_7752::method_45708 : class_554::method_31985;
    }

    private static void registerModelLayer(class_2960 boatId, boolean raft, boolean chest) {
        EntityModelLayerRegistry.registerModelLayer(getLayer(boatId, raft, chest), getTexturedModelDataProvider(raft, chest));
    }

    public static void registerModelLayers(class_2960 boatId, boolean raft) {
        registerModelLayer(boatId, raft, false);
        registerModelLayer(boatId, raft, true);
    }
}
