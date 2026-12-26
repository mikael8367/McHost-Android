package io.github.ladysnake.pal.impl.mixin;

import com.mojang.authlib.GameProfile;
import io.github.ladysnake.pal.AbilityTracker;
import io.github.ladysnake.pal.PlayerAbility;
import io.github.ladysnake.pal.VanillaAbilities;
import io.github.ladysnake.pal.impl.PalInternals;
import io.github.ladysnake.pal.impl.PlayerAbilityView;
import io.github.ladysnake.pal.impl.VanillaAbilityTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2960;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/PlayerAbilityLib-1.8.0.jar:io/github/ladysnake/pal/impl/mixin/ServerPlayerEntityMixin.class */
@Mixin({class_3222.class})
public abstract class ServerPlayerEntityMixin extends class_1657 implements PlayerAbilityView {

    @Unique
    private final Map<PlayerAbility, AbilityTracker> palAbilities;

    public ServerPlayerEntityMixin(class_1937 world, class_2338 pos, float yaw, GameProfile gameProfile) {
        super(world, pos, yaw, gameProfile);
        this.palAbilities = new LinkedHashMap();
    }

    @Inject(method = {"<init>"}, at = {@At("RETURN")})
    private void init(MinecraftServer server, class_3218 world, GameProfile profile, CallbackInfo ci2) {
        PalInternals.populate(this, this.palAbilities);
    }

    @Override // io.github.ladysnake.pal.impl.PlayerAbilityView
    public Iterable<PlayerAbility> listPalAbilities() {
        return this.palAbilities.keySet();
    }

    @Override // io.github.ladysnake.pal.impl.PlayerAbilityView
    public AbilityTracker get(PlayerAbility abilityId) {
        return this.palAbilities.get(abilityId);
    }

    @Override // io.github.ladysnake.pal.impl.PlayerAbilityView
    public void refreshAllPalAbilities(boolean syncVanilla) {
        for (PlayerAbility ability : listPalAbilities()) {
            if (ability != VanillaAbilities.FLYING) {
                get(ability).refresh(false);
            }
        }
        if (syncVanilla) {
            method_7355();
        }
    }

    @Inject(method = {"copyFrom"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerPlayerInteractionManager;setGameMode(Lnet/minecraft/world/GameMode;Lnet/minecraft/world/GameMode;)V", shift = At.Shift.AFTER)})
    private void copyAbilitiesAfterRespawn(class_3222 oldPlayer, boolean alive, CallbackInfo ci2) {
        if (alive) {
            class_2487 nbt = new class_2487();
            ((ServerPlayerEntityMixin) oldPlayer).writeAbilitiesToTag(nbt, null);
            readAbilitiesFromTag(nbt, null);
        }
    }

    @Inject(method = {"sendAbilitiesUpdate"}, at = {@At(value = "NEW", target = "net/minecraft/network/packet/s2c/play/PlayerAbilitiesS2CPacket")})
    private void checkAbilityConsistency(CallbackInfo ci2) {
        for (PlayerAbility ability : listPalAbilities()) {
            AbilityTracker tracker = get(ability);
            if ((tracker instanceof VanillaAbilityTracker) && ability != VanillaAbilities.FLYING) {
                ((VanillaAbilityTracker) tracker).checkConflict();
            }
        }
    }

    @Inject(method = {"writeCustomDataToNbt"}, at = {@At("RETURN")})
    private void writeAbilitiesToTag(class_2487 tag, CallbackInfo ci2) {
        class_2499 list = new class_2499();
        for (Map.Entry<PlayerAbility, AbilityTracker> entry : this.palAbilities.entrySet()) {
            class_2487 abilityTag = new class_2487();
            abilityTag.method_10582("ability_id", entry.getKey().getId().toString());
            entry.getValue().save(abilityTag);
            list.add(abilityTag);
        }
        tag.method_10566("playerabilitylib:abilities", list);
    }

    @Inject(method = {"readCustomDataFromNbt"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;readCustomDataFromNbt(Lnet/minecraft/nbt/NbtCompound;)V", shift = At.Shift.AFTER)})
    private void readAbilitiesFromTag(class_2487 tag, CallbackInfo ci2) {
        for (class_2487 abilityTag : tag.method_10554("playerabilitylib:abilities", 10)) {
            if (abilityTag.method_10573("ability_id", 8)) {
                String abilityId = abilityTag.method_10558("ability_id");
                AbilityTracker tracker = this.palAbilities.get(PalInternals.getAbility(class_2960.method_12829(abilityId)));
                if (tracker != null) {
                    tracker.load(abilityTag);
                } else {
                    PalInternals.LOGGER.warn("Encountered unknown ability {} while deserializing data for {}", abilityId, this);
                }
            }
        }
    }
}
