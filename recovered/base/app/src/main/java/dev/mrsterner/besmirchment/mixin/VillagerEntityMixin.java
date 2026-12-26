package dev.mrsterner.besmirchment.mixin;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.BSMConfig;
import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.entity.interfaces.VillagerWerepyreAccessor;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMStatusEffects;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.CursesComponent;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2487;
import net.minecraft.class_3988;
import net.minecraft.class_4136;
import net.minecraft.class_4139;
import net.minecraft.class_4151;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/VillagerEntityMixin.class */
@Mixin({class_1646.class})
public abstract class VillagerEntityMixin extends class_3988 implements VillagerWerepyreAccessor {

    @Shadow
    @Final
    private class_4136 field_18534;

    @Unique
    private class_2487 storedWerepyre;

    @Unique
    private int despawnTimer;

    public VillagerEntityMixin(class_1299<? extends class_3988> entityType, class_1937 world) {
        super(entityType, world);
        this.despawnTimer = 2400;
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.VillagerWerepyreAccessor
    public void setStoredWerepyre(class_2487 storedWerepyre) {
        this.storedWerepyre = storedWerepyre;
    }

    @Inject(method = {"tick"}, at = {@At("TAIL")})
    private void tick(CallbackInfo callbackInfo) {
        WerepyreEntity entity;
        if (!method_37908().field_9236 && this.storedWerepyre != null) {
            if (this.despawnTimer > 0) {
                this.despawnTimer--;
                if (this.despawnTimer == 0) {
                    method_5650(class_1297.class_5529.field_26999);
                }
            }
            if (this.field_6012 % 20 == 0 && method_37908().method_23886() && BewitchmentAPI.getMoonPhase(method_37908()) == 0 && method_37908().method_8311(method_24515()) && (entity = BSMEntityTypes.WEREPYRE.method_5883(method_37908())) != null) {
                PlayerLookup.tracking(this).forEach(player -> {
                    SpawnSmokeParticlesPacket.send(player, this);
                });
                method_37908().method_43128((class_1657) null, method_23317(), method_23318(), method_23321(), BWSoundEvents.ENTITY_GENERIC_TRANSFORM, method_5634(), method_6107(), method_6017());
                entity.method_5651(this.storedWerepyre);
                entity.method_5641(method_23317(), method_23318(), method_23321(), this.field_5974.method_43057() * 360.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                entity.method_6033(entity.method_6063() * (method_6032() / method_6063()));
                entity.method_20803(method_20802());
                entity.method_6012();
                Collection collectionMethod_6026 = method_6026();
                Objects.requireNonNull(entity);
                collectionMethod_6026.forEach(entity::method_6092);
                BWComponents.CURSES_COMPONENT.get(entity).getCurses().clear();
                List curses = BWComponents.CURSES_COMPONENT.get(this).getCurses();
                CursesComponent cursesComponent = BWComponents.CURSES_COMPONENT.get(entity);
                Objects.requireNonNull(cursesComponent);
                curses.forEach(cursesComponent::addCurse);
                if (this.despawnTimer >= 0) {
                    this.despawnTimer = 2400;
                }
                entity.storedVillager = method_5647(new class_2487());
                method_37908().method_8649(entity);
                method_5650(class_1297.class_5529.field_26999);
            }
        }
    }

    @Inject(method = {"interactMob"}, at = {@At("HEAD")})
    private void interactMob(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> callbackInfo) {
        this.despawnTimer = -1;
    }

    @Inject(method = {"readCustomDataFromNbt"}, at = {@At("TAIL")})
    private void readCustomDataFromTag(class_2487 tag, CallbackInfo callbackInfo) {
        if (tag.method_10545("BSMStoredWerepyre")) {
            this.storedWerepyre = tag.method_10562("BSMStoredWerepyre");
        }
        if (tag.method_10545("BSMDespawnTimer")) {
            this.despawnTimer = tag.method_10550("BSMDespawnTimer");
        }
    }

    @Inject(method = {"writeCustomDataToNbt"}, at = {@At("TAIL")})
    private void writeCustomDataToTag(class_2487 tag, CallbackInfo callbackInfo) {
        if (this.storedWerepyre != null) {
            tag.method_10566("BSMStoredWerepyre", this.storedWerepyre);
        }
        tag.method_10569("BSMDespawnTimer", this.despawnTimer);
    }

    @Inject(method = {"isReadyToBreed"}, at = {@At("HEAD")}, cancellable = true)
    private void isWillingToBreed(CallbackInfoReturnable<Boolean> cir) {
        if (method_6059(BSMStatusEffects.LOVE) && method_5618() > -1) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = {"onInteractionWith"}, at = {@At("HEAD")}, cancellable = true)
    private void onInteraction(class_4151 interaction, class_1297 entity, CallbackInfo ci2) {
        if ((entity instanceof class_1657) && BewitchmentAPI.getFamiliar((class_1657) entity) == class_1299.field_6077) {
            if (interaction == class_4151.field_18474) {
                this.field_18534.method_19072(entity.method_5667(), class_4139.field_18427, 40);
                this.field_18534.method_19072(entity.method_5667(), class_4139.field_18426, 50);
            } else if (interaction == class_4151.field_18478) {
                this.field_18534.method_19072(entity.method_5667(), class_4139.field_18428, 5);
            } else if (interaction == class_4151.field_18476) {
                this.field_18534.method_19072(entity.method_5667(), class_4139.field_18425, 10);
            } else if (interaction == class_4151.field_18477) {
                this.field_18534.method_19072(entity.method_5667(), class_4139.field_18424, 5);
            }
            ci2.cancel();
        }
    }

    @Inject(method = {"getReputation"}, at = {@At("RETURN")}, cancellable = true)
    private void getReputation(class_1657 player, CallbackInfoReturnable<Integer> cir) {
        if (((Integer) cir.getReturnValue()).intValue() < BSMConfig.villagerFamiliarReputationBase && BewitchmentAPI.getFamiliar(player) == class_1299.field_6077) {
            cir.setReturnValue(Integer.valueOf(BSMConfig.villagerFamiliarReputationBase));
        }
    }
}
