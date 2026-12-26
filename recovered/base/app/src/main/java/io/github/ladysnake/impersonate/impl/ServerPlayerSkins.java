package io.github.ladysnake.impersonate.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Pair;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import io.github.ladysnake.impersonate.Impersonate;
import io.github.ladysnake.impersonate.Impersonator;
import io.github.ladysnake.impersonate.impl.mixin.EntityTrackerAccessor;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_2703;
import net.minecraft.class_2724;
import net.minecraft.class_2748;
import net.minecraft.class_2749;
import net.minecraft.class_2752;
import net.minecraft.class_2783;
import net.minecraft.class_2960;
import net.minecraft.class_3215;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3518;
import net.minecraft.class_4543;
import net.minecraft.class_7828;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/ServerPlayerSkins.class */
public final class ServerPlayerSkins {
    public static final class_2960 RELOAD_SKIN_PACKET;
    private static final boolean FORCE_VANILLA_RELOADING;
    private static final ExecutorService THREADPOOL;
    private static CompletableFuture<Pair<String, String>> currentSkinTask;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ServerPlayerSkins.class.desiredAssertionStatus();
        RELOAD_SKIN_PACKET = new class_2960("impersonate", "impersonation");
        FORCE_VANILLA_RELOADING = Boolean.getBoolean("impersonate.force_vanilla_reloading");
        THREADPOOL = Executors.newCachedThreadPool();
        currentSkinTask = CompletableFuture.completedFuture(null);
    }

    public static synchronized void setSkin(@NotNull class_3222 player, GameProfile profile) {
        CompletableFuture<Pair<String, String>> completableFuture = currentSkinTask;
        currentSkinTask = CompletableFuture.supplyAsync(() -> {
            try {
                HttpURLConnection connection = (HttpURLConnection) new URL("https://sessionserver.mojang.com/session/minecraft/profile/" + profile.getId().toString().replace("-", "") + "?unsigned=false").openConnection();
                if (connection.getResponseCode() == 200) {
                    String reply = IOUtils.toString(new InputStreamReader(connection.getInputStream()));
                    JsonObject json = class_3518.method_15285(reply);
                    for (JsonElement prop : class_3518.method_15261(json, "properties")) {
                        JsonObject property = class_3518.method_15295(prop, "property");
                        if (class_3518.method_15265(property, MediationMetaData.KEY_NAME).equals("textures")) {
                            return Pair.of(class_3518.method_15265(property, "value"), class_3518.method_15265(property, InAppPurchaseMetaData.KEY_SIGNATURE));
                        }
                    }
                    throw new JsonSyntaxException("No skin texture data in response for " + profile.getName());
                }
                return Pair.of((Object) null, (Object) null);
            } catch (IOException e10) {
                throw new UncheckedIOException(e10);
            }
        }, THREADPOOL).exceptionally(e10 -> {
            Impersonate.LOGGER.error("Failed to retrieve skin for " + profile.getName(), e10);
            return Pair.of((Object) null, (Object) null);
        });
        currentSkinTask.thenAcceptBothAsync((CompletionStage) completableFuture, (pair, o2) -> {
            setPlayerSkin(player, (String) pair.getFirst(), (String) pair.getSecond());
        }, (Executor) player.method_37908().method_8503());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setPlayerSkin(class_3222 player, @Nullable String value, @Nullable String signature) {
        PropertyMap realProperties = Impersonator.get(player).getActualProfile().getProperties();
        PropertyMap editedProperties = Impersonator.get(player).getEditedProfile().getProperties();
        realProperties.removeAll("textures");
        editedProperties.removeAll("textures");
        if (value != null && signature != null) {
            realProperties.put("textures", new Property("textures", value, signature));
            editedProperties.put("textures", new Property("textures", value, signature));
        }
        reloadSkin(player);
    }

    private static void reloadSkin(class_3222 player) {
        for (class_3222 other : ((MinecraftServer) Objects.requireNonNull(player.method_5682())).method_3760().method_14571()) {
            other.field_13987.method_14364(new class_7828(List.of(player.method_5667())));
            other.field_13987.method_14364(new class_2703(class_2703.class_5893.field_29136, player));
        }
        class_3215 class_3215VarMethod_8398 = player.method_37908().method_8398();
        if (!$assertionsDisabled && !(class_3215VarMethod_8398 instanceof class_3215)) {
            throw new AssertionError();
        }
        EntityTrackerAccessor trackerEntry = (EntityTrackerAccessor) class_3215VarMethod_8398.field_17254.getEntityTrackers().get(player.method_5628());
        for (class_3222 tracking : PlayerLookup.tracking(player)) {
            trackerEntry.getEntry().method_18760(tracking);
        }
        if (FORCE_VANILLA_RELOADING || !ServerPlayNetworking.canSend(player, RELOAD_SKIN_PACKET)) {
            reloadSkinVanilla(player);
        } else {
            ServerPlayNetworking.send(player, RELOAD_SKIN_PACKET, PacketByteBufs.empty());
        }
    }

    private static void reloadSkinVanilla(class_3222 player) {
        class_3218 targetWorld = player.method_37908();
        player.field_13987.method_14364(new class_2724(targetWorld.method_44013(), targetWorld.method_27983(), class_4543.method_27984(targetWorld.method_8412()), player.field_13974.method_14257(), player.field_13974.method_30119(), targetWorld.method_27982(), targetWorld.method_28125(), (byte) 1, player.method_43122(), player.method_51848()));
        player.field_13987.method_14363(player.method_23317(), player.method_23318(), player.method_23321(), player.method_36454(), player.method_36455());
        player.field_13995.method_3760().method_14576(player);
        player.field_13987.method_14364(new class_2748(player.field_7510, player.field_7495, player.field_7520));
        player.field_13987.method_14364(new class_2749(player.method_6032(), player.method_7344().method_7586(), player.method_7344().method_7589()));
        for (class_1293 statusEffect : player.method_6026()) {
            player.field_13987.method_14364(new class_2783(player.method_5628(), statusEffect));
        }
        player.method_7355();
        player.field_13995.method_3760().method_14606(player, targetWorld);
        class_1297 vehicle = player.method_5854();
        if (vehicle != null) {
            player.field_13987.method_14364(new class_2752(vehicle));
        }
        player.field_13995.method_3760().method_14594(player);
    }
}
