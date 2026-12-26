package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.BSMConfig;
import dev.mrsterner.besmirchment.common.entity.ai.DemonAttackWithOwnerGoal;
import dev.mrsterner.besmirchment.common.entity.ai.DemonFollowOwnerGoal;
import dev.mrsterner.besmirchment.common.entity.ai.DemonSitGoal;
import dev.mrsterner.besmirchment.common.entity.ai.DemonTrackAttackerGoal;
import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import java.util.Optional;
import java.util.UUID;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.common.entity.DemonMerchant;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.item.TaglockItem;
import moriyashiine.bewitchment.common.misc.BWUtil;
import moriyashiine.bewitchment.common.registry.BWMaterials;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1347;
import net.minecraft.class_1361;
import net.minecraft.class_1366;
import net.minecraft.class_1376;
import net.minecraft.class_1394;
import net.minecraft.class_1399;
import net.minecraft.class_1400;
import net.minecraft.class_1531;
import net.minecraft.class_1588;
import net.minecraft.class_1657;
import net.minecraft.class_1738;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2398;
import net.minecraft.class_2400;
import net.minecraft.class_2487;
import net.minecraft.class_2561;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3321;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/DemonEntityMixin.class */
@Mixin({DemonEntity.class})
public abstract class DemonEntityMixin extends BWHostileEntity implements TameableDemon, DemonMerchant {
    private static final class_2940<Byte> TAMEABLE_FLAGS = class_2945.method_12791(DemonEntity.class, class_2943.field_13319);
    private static final class_2940<Optional<UUID>> OWNER_UUID = class_2945.method_12791(DemonEntity.class, class_2943.field_13313);
    private boolean sitting;

    protected DemonEntityMixin(class_1299<? extends class_1588> entityType, class_1937 world) {
        super(entityType, world);
    }

    @Nullable
    public class_1309 method_5968() {
        return super.method_5968();
    }

    @Inject(method = {"initGoals"}, at = {@At("HEAD")}, cancellable = true)
    private void initGoals(CallbackInfo ci2) {
        this.field_6201.method_6277(0, new class_1347(this));
        this.field_6201.method_6277(2, new class_1366(this, 1.0d, true));
        this.field_6201.method_6277(3, new class_1394(this, 1.0d));
        this.field_6201.method_6277(4, new class_1361(this, class_1657.class, 8.0f));
        this.field_6201.method_6277(5, new class_1376(this));
        this.field_6185.method_6277(0, new class_1399(this, new Class[0]));
        this.field_6185.method_6277(1, new class_1400(this, class_1309.class, 10, true, false, entity -> {
            return !isTamed() && !(entity instanceof class_1531) && BWUtil.getArmorPieces(entity, stack -> {
                return (stack.method_7909() instanceof class_1738) && stack.method_7909().method_7686() == BWMaterials.BESMIRCHED_ARMOR;
            }) < 3 && (entity.method_6046() != BewitchmentAPI.DEMON || (entity instanceof class_1657));
        }));
        this.field_6201.method_6277(1, new DemonSitGoal((DemonEntity) this));
        this.field_6201.method_6277(3, new DemonFollowOwnerGoal((DemonEntity) this, 1.0d, 10.0f, 2.0f, false));
        this.field_6185.method_6277(1, new DemonTrackAttackerGoal((DemonEntity) this));
        this.field_6185.method_6277(2, new DemonAttackWithOwnerGoal((DemonEntity) this));
        ci2.cancel();
    }

    @Inject(method = {"interactMob"}, at = {@At("HEAD")}, cancellable = true)
    private void interactMob(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
        class_1799 itemStack = player.method_5998(hand);
        class_1792 item = itemStack.method_7909();
        if (method_37908().field_9236 || !isTamed() || !player.method_5715()) {
            if (BSMConfig.enableTamableDemons && !isTamed() && item == BSMObjects.DEMONIC_DEED && TaglockItem.hasTaglock(itemStack) && !method_6510()) {
                if (!player.method_31549().field_7477) {
                    itemStack.method_7956(1, player, breakingPlayer -> {
                        itemStack.method_7934(1);
                    });
                }
                setTamed(true);
                setOwnerUuid(TaglockItem.getTaglockUUID(itemStack));
                this.field_6189.method_6340();
                method_5980(null);
                setSitting(true);
                method_37908().method_8421(this, (byte) 7);
                cir.setReturnValue(class_1269.field_5812);
                return;
            }
            return;
        }
        if (method_37908().field_9229.method_43057() < 0.1d) {
            method_6025(2.0f);
            method_37908().method_8421(this, (byte) 7);
        }
        if (item == class_1802.field_17534) {
            method_6025(40.0f);
            method_6092(new class_1293(class_1294.field_5924, 1, 1200, true, true));
            if (!player.method_31549().field_7477) {
                itemStack.method_7934(1);
            }
            method_37908().method_8421(this, (byte) 7);
            cir.setReturnValue(class_1269.field_5812);
            return;
        }
        class_1269 actionResult = super.method_5992(player, hand);
        if ((!actionResult.method_23665() || method_6109()) && isOwner(player)) {
            setSitting(!isSitting());
            player.method_7353(class_2561.method_43471("besmirchment.message.demon_" + (isSitting() ? "sit" : "follow")), true);
            this.field_6282 = false;
            this.field_6189.method_6340();
            method_5980(null);
            cir.setReturnValue(class_1269.field_5812);
        }
    }

    @Inject(method = {"writeCustomDataToNbt"}, at = {@At("TAIL")})
    public void writeCustomDataToTag(class_2487 tag, CallbackInfo ci2) {
        if (getOwnerUuid() != null) {
            tag.method_25927("Owner", getOwnerUuid());
        }
        tag.method_10556("Sitting", this.sitting);
    }

    @Inject(method = {"readCustomDataFromNbt"}, at = {@At("TAIL")})
    public void readCustomDataFromTag(class_2487 tag, CallbackInfo ci2) {
        UUID ownerUUID;
        super.method_5749(tag);
        if (tag.method_25928("Owner")) {
            ownerUUID = tag.method_25926("Owner");
        } else {
            String string = tag.method_10558("Owner");
            ownerUUID = class_3321.method_14546(method_5682(), string);
        }
        if (ownerUUID != null) {
            try {
                setOwnerUuid(ownerUUID);
                setTamed(true);
            } catch (Throwable th2) {
                setTamed(false);
            }
        }
        this.sitting = tag.method_10577("Sitting");
    }

    @Inject(method = {"initDataTracker"}, at = {@At("TAIL")})
    protected void initDataTracker(CallbackInfo ci2) {
        this.field_6011.method_12784(TAMEABLE_FLAGS, (byte) 0);
        this.field_6011.method_12784(OWNER_UUID, Optional.empty());
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    @Unique
    public void showEmoteParticle(boolean positive) {
        class_2400 class_2400Var = class_2398.field_11201;
        if (!positive) {
            class_2400Var = class_2398.field_11251;
        }
        for (int i4 = 0; i4 < 7; i4++) {
            double d10 = this.field_5974.method_43059() * 0.02d;
            double e10 = this.field_5974.method_43059() * 0.02d;
            double f10 = this.field_5974.method_43059() * 0.02d;
            method_37908().method_8406(class_2400Var, method_23322(1.0d), method_23319() + 0.5d, method_23325(1.0d), d10, e10, f10);
        }
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public boolean isSitting() {
        return this.sitting;
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public void setSitting(boolean sitting) {
        this.sitting = sitting;
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public boolean isOwner(class_1309 entity) {
        return entity == getOwner();
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public boolean isTamed() {
        return (((Byte) this.field_6011.method_12789(TAMEABLE_FLAGS)).byteValue() & 4) != 0;
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public void setTamed(boolean tamed) {
        byte b10 = ((Byte) this.field_6011.method_12789(TAMEABLE_FLAGS)).byteValue();
        if (tamed) {
            this.field_6011.method_12778(TAMEABLE_FLAGS, Byte.valueOf((byte) (b10 | 4)));
        } else {
            this.field_6011.method_12778(TAMEABLE_FLAGS, Byte.valueOf((byte) (b10 & (-5))));
        }
        onTamedChanged();
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    @Nullable
    public UUID getOwnerUuid() {
        return (UUID) ((Optional) this.field_6011.method_12789(OWNER_UUID)).orElse(null);
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public void setOwnerUuid(@Nullable UUID uuid) {
        this.field_6011.method_12778(OWNER_UUID, Optional.ofNullable(uuid));
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    public void setOwner(class_1657 player) {
        setTamed(true);
        setOwnerUuid(player.method_5667());
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon
    @Nullable
    public class_1309 getOwner() {
        try {
            UUID uUID = getOwnerUuid();
            if (uUID == null) {
                return null;
            }
            return method_37908().method_18470(uUID);
        } catch (IllegalArgumentException e10) {
            return null;
        }
    }
}
