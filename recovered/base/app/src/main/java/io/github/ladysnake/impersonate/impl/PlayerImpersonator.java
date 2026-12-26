package io.github.ladysnake.impersonate.impl;

import com.mojang.authlib.GameProfile;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import io.github.ladysnake.impersonate.Impersonate;
import io.github.ladysnake.impersonate.Impersonator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2512;
import net.minecraft.class_2540;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2703;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3324;
import net.minecraft.class_7828;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/PlayerImpersonator.class */
public class PlayerImpersonator implements Impersonator, AutoSyncedComponent, CopyableComponent<PlayerImpersonator> {

    @NotNull
    private final class_1657 player;
    private final Map<class_2960, GameProfile> stackedImpersonations = new LinkedHashMap();

    @Nullable
    private GameProfile impersonatedProfile;

    @Nullable
    private GameProfile editedProfile;
    private static final int ID_PRESENT = 1;
    private static final int NAME_PRESENT = 2;

    public PlayerImpersonator(@NotNull class_1657 player) {
        this.player = player;
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    public void impersonate(@NotNull class_2960 key, @NotNull GameProfile profile) {
        this.stackedImpersonations.put(key, profile);
        setImpersonatedProfile(profile);
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    public void stopImpersonations() {
        this.stackedImpersonations.clear();
        resetImpersonation();
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    public GameProfile stopImpersonation(@NotNull class_2960 key) {
        if (isImpersonating()) {
            GameProfile ret = this.stackedImpersonations.remove(key);
            resetImpersonation();
            return ret;
        }
        return null;
    }

    private void resetImpersonation() {
        setImpersonatedProfile(getActiveImpersonation());
    }

    private GameProfile getActiveImpersonation() {
        GameProfile active = null;
        for (GameProfile gameProfile : this.stackedImpersonations.values()) {
            active = gameProfile;
        }
        return active;
    }

    private void setImpersonatedProfile(@Nullable GameProfile profile) {
        if (getImpersonatedProfile() != profile) {
            this.impersonatedProfile = profile;
            this.editedProfile = profile == null ? null : new GameProfile(getActualProfile().getId(), this.impersonatedProfile.getName());
            class_1657 class_1657Var = this.player;
            if (class_1657Var instanceof class_3222) {
                class_3222 serverPlayer = (class_3222) class_1657Var;
                updatePlayerLists(new class_7828(List.of(this.player.method_5667())));
                applyCapeGamerule(serverPlayer, profile);
                ServerPlayerSkins.setSkin(serverPlayer, profile == null ? getActualProfile() : profile);
                updatePlayerLists(new class_2703(class_2703.class_5893.field_29136, serverPlayer));
            }
            Impersonate.IMPERSONATION.sync(this.player);
        }
    }

    private void applyCapeGamerule(class_3222 player, GameProfile impersonatedProfile) {
        if (!player.method_37908().method_8450().method_8355(ImpersonateGamerules.FAKE_CAPES)) {
            if (impersonatedProfile == null) {
                ((PlayerEntityExtensions) player).impersonate_resetCape();
            } else {
                ((PlayerEntityExtensions) player).impersonate_disableCape();
            }
        }
    }

    private void updatePlayerLists(class_2596<class_2602> packet) {
        if (!this.player.method_37908().field_9236) {
            class_3324 playerManager = this.player.field_13995.method_3760();
            if (isAloneOnServer(playerManager)) {
                playerManager.method_14581(packet);
            }
        }
    }

    private boolean isAloneOnServer(class_3324 playerManager) {
        for (class_3222 otherPlayer : playerManager.method_14571()) {
            if (isSamePersonAs(otherPlayer)) {
                return false;
            }
        }
        return true;
    }

    private boolean isSamePersonAs(class_3222 otherPlayer) {
        return otherPlayer != this.player && (Objects.equals(this.impersonatedProfile, Impersonator.get(otherPlayer).getImpersonatedProfile()) || Objects.equals(this.impersonatedProfile, otherPlayer.method_7334()));
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    public boolean isImpersonating() {
        return this.impersonatedProfile != null;
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    @Nullable
    public GameProfile getImpersonatedProfile() {
        return this.impersonatedProfile;
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    @Nullable
    public GameProfile getImpersonatedProfile(@NotNull class_2960 key) {
        return this.stackedImpersonations.get(key);
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    @NotNull
    public GameProfile getActualProfile() {
        return this.player.impersonate_getActualGameProfile();
    }

    @Override // io.github.ladysnake.impersonate.Impersonator
    @NotNull
    public GameProfile getEditedProfile() {
        return this.editedProfile == null ? getActualProfile() : this.editedProfile;
    }

    @Override // dev.onyxstudios.cca.api.v3.component.CopyableComponent
    public void copyFrom(PlayerImpersonator other) {
        stopImpersonations();
        this.stackedImpersonations.putAll(other.stackedImpersonations);
        resetImpersonation();
    }

    @Override // dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent, dev.onyxstudios.cca.api.v3.component.sync.PlayerSyncPredicate
    public boolean shouldSyncWith(class_3222 player) {
        return player == this.player || player.field_13995.method_3760().method_14569(player.method_7334());
    }

    @Override // dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent, dev.onyxstudios.cca.api.v3.component.sync.ComponentPacketWriter
    public void writeSyncPacket(class_2540 buf, class_3222 recipient) {
        GameProfile profile = getImpersonatedProfile();
        UUID id2 = profile == null ? null : profile.getId();
        String name = profile == null ? null : profile.getName();
        buf.writeByte((id2 != null ? 1 : 0) | (name != null ? 2 : 0));
        if (id2 != null) {
            buf.method_10797(id2);
        }
        if (name != null) {
            buf.method_10814(name);
        }
    }

    @Override // dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent
    public void applySyncPacket(class_2540 buf) {
        byte flags = buf.readByte();
        UUID id2 = null;
        String name = null;
        if ((flags & 1) != 0) {
            id2 = buf.method_10790();
        }
        if ((flags & 2) != 0) {
            name = buf.method_19772();
        }
        setImpersonatedProfile((id2 == null && name == null) ? null : new GameProfile(id2, name));
    }

    @Override // dev.onyxstudios.cca.api.v3.component.Component
    public void readFromNbt(@NotNull class_2487 tag) {
        if (tag.method_10573("impersonations", 9)) {
            stopImpersonations();
            class_2499 impersonations = tag.method_10554("impersonations", 10);
            for (int i4 = 0; i4 < impersonations.size(); i4++) {
                class_2487 nbtEntry = impersonations.method_10602(i4);
                class_2960 key = class_2960.method_12829(nbtEntry.method_10558("impersonation_key"));
                GameProfile profile = class_2512.method_10683(nbtEntry);
                if (key != null && profile != null) {
                    this.stackedImpersonations.put(key, profile);
                }
            }
            resetImpersonation();
        }
    }

    @Override // dev.onyxstudios.cca.api.v3.component.Component
    public void writeToNbt(@NotNull class_2487 tag) {
        if (isImpersonating()) {
            class_2499 profiles = new class_2499();
            for (Map.Entry<class_2960, GameProfile> entry : this.stackedImpersonations.entrySet()) {
                class_2487 nbtEntry = new class_2487();
                nbtEntry.method_10582("impersonation_key", entry.getKey().toString());
                profiles.add(class_2512.method_10684(nbtEntry, entry.getValue()));
            }
            tag.method_10566("impersonations", profiles);
        }
    }
}
