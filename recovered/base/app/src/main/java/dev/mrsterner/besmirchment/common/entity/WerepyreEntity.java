package dev.mrsterner.besmirchment.common.entity;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.entity.interfaces.VillagerWerepyreAccessor;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.CursesComponent;
import moriyashiine.bewitchment.client.packet.SpawnSmokeParticlesPacket;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWSoundEvents;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.tag.convention.v1.ConventionalBiomeTags;
import net.minecraft.class_1266;
import net.minecraft.class_1267;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1310;
import net.minecraft.class_1315;
import net.minecraft.class_1347;
import net.minecraft.class_1352;
import net.minecraft.class_1361;
import net.minecraft.class_1366;
import net.minecraft.class_1376;
import net.minecraft.class_1394;
import net.minecraft.class_1399;
import net.minecraft.class_1400;
import net.minecraft.class_1472;
import net.minecraft.class_1588;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_1936;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3414;
import net.minecraft.class_3730;
import net.minecraft.class_3988;
import net.minecraft.class_5425;
import net.minecraft.class_5819;
import net.minecraft.class_6880;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/WerepyreEntity.class */
public class WerepyreEntity extends BWHostileEntity {
    public static final class_2940<Integer> JUMP_TICKS = class_2945.method_12791(WerepyreEntity.class, class_2943.field_13327);
    public class_2487 storedVillager;
    public float jumpBeginProgress;

    public WerepyreEntity(class_1299<? extends class_1588> entityType, class_1937 world) {
        super(entityType, world);
        this.jumpBeginProgress = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public void method_5773() {
        super.method_5773();
        if (!method_37908().field_9236 && method_37908().method_8530() && !method_37908().method_8419() && method_37908().method_8311(method_24515())) {
            method_5639(8);
        }
        if (this.storedVillager == null || this.field_6012 % 20 != 0) {
            return;
        }
        if (method_37908().method_8530() || BewitchmentAPI.getMoonPhase(method_37908()) != 0) {
            VillagerWerepyreAccessor villagerWerepyreAccessor = (class_1646) class_1299.field_6077.method_5883(method_37908());
            if (villagerWerepyreAccessor instanceof VillagerWerepyreAccessor) {
                PlayerLookup.tracking(this).forEach(player -> {
                    SpawnSmokeParticlesPacket.send(player, this);
                });
                method_37908().method_43128((class_1657) null, method_23317(), method_23318(), method_23321(), BWSoundEvents.ENTITY_GENERIC_TRANSFORM, method_5634(), method_6107(), method_6017());
                villagerWerepyreAccessor.method_5651(this.storedVillager);
                villagerWerepyreAccessor.method_5641(method_23317(), method_23318(), method_23321(), this.field_5974.method_43057() * 360.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                villagerWerepyreAccessor.method_6033(villagerWerepyreAccessor.method_6063() * (method_6032() / method_6063()));
                villagerWerepyreAccessor.method_20803(method_20802());
                villagerWerepyreAccessor.method_6012();
                Collection collectionMethod_6026 = method_6026();
                Objects.requireNonNull(villagerWerepyreAccessor);
                collectionMethod_6026.forEach(villagerWerepyreAccessor::method_6092);
                BWComponents.CURSES_COMPONENT.get(this).getCurses().clear();
                List curses = BWComponents.CURSES_COMPONENT.get(this).getCurses();
                CursesComponent cursesComponent = BWComponents.CURSES_COMPONENT.get(this);
                Objects.requireNonNull(cursesComponent);
                curses.forEach(cursesComponent::addCurse);
                villagerWerepyreAccessor.setStoredWerepyre(method_5647(new class_2487()));
                method_37908().method_8649(villagerWerepyreAccessor);
                method_5650(class_1297.class_5529.field_26999);
            }
        }
    }

    public void method_6007() {
        super.method_6007();
        if (getLastJumpTime() < 200) {
            setLastJumpTime(getLastJumpTime() + 1);
        }
        if (method_37908().field_9236) {
            if (getLastJumpTime() > 20) {
                if (this.jumpBeginProgress > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    this.jumpBeginProgress = (float) (((double) this.jumpBeginProgress) - 0.1d);
                }
            } else if (this.jumpBeginProgress < 1.0f) {
                this.jumpBeginProgress = (float) (((double) this.jumpBeginProgress) + 0.1d);
            }
        }
    }

    public boolean method_5747(float fallDistance, float damageMultiplier, class_1282 damageSource) {
        return super.method_5747(Math.max(fallDistance - 12.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), damageMultiplier, damageSource);
    }

    protected boolean hasShiny() {
        return true;
    }

    public int getVariants() {
        return getVariantsStatic();
    }

    public class_1310 method_6046() {
        return BewitchmentAPI.DEMON;
    }

    @Nullable
    protected class_3414 method_5994() {
        return BWSoundEvents.ENTITY_WEREWOLF_AMBIENT;
    }

    protected class_3414 method_6011(class_1282 source) {
        return BWSoundEvents.ENTITY_WEREWOLF_HURT;
    }

    protected class_3414 method_6002() {
        return BWSoundEvents.ENTITY_WEREWOLF_DEATH;
    }

    public class_1315 method_5943(class_5425 world, class_1266 difficulty, class_3730 spawnReason, @Nullable class_1315 entityData, @Nullable class_2487 entityTag) {
        class_1315 data = super.method_5943(world, difficulty, spawnReason, entityData, entityTag);
        if (((Integer) this.field_6011.method_12789(VARIANT)).intValue() != 0) {
            class_6880<class_1959> biome = world.method_23753(method_24515());
            if (biome.method_40220(ConventionalBiomeTags.FOREST)) {
                this.field_6011.method_12778(VARIANT, Integer.valueOf(this.field_5974.method_43056() ? 2 : 3));
            } else if (biome.method_40220(ConventionalBiomeTags.TAIGA)) {
                this.field_6011.method_12778(VARIANT, Integer.valueOf(this.field_5974.method_43056() ? 1 : 4));
            }
            if (biome.method_40220(ConventionalBiomeTags.ICY)) {
                this.field_6011.method_12778(VARIANT, Integer.valueOf(this.field_5974.method_43056() ? 3 : 4));
            } else {
                this.field_6011.method_12778(VARIANT, Integer.valueOf(this.field_5974.method_43048(getVariants() - 1) + 1));
            }
        }
        if (spawnReason == class_3730.field_16459) {
            this.storedVillager = class_1299.field_6077.method_5883((class_1937) world).method_5647(new class_2487());
        }
        return data;
    }

    protected void method_5693() {
        super.method_5693();
        this.field_6011.method_12784(JUMP_TICKS, 40);
    }

    public int getLastJumpTime() {
        return ((Integer) this.field_6011.method_12789(JUMP_TICKS)).intValue();
    }

    public void setLastJumpTime(int ticks) {
        this.field_6011.method_12778(JUMP_TICKS, Integer.valueOf(ticks));
    }

    public void method_5749(class_2487 tag) {
        super.method_5749(tag);
        setLastJumpTime(tag.method_10550("LastJumpTicks"));
    }

    public void method_5652(class_2487 tag) {
        super.method_5652(tag);
        tag.method_10569("LastJumpTicks", getLastJumpTime());
    }

    protected void method_5959() {
        this.field_6201.method_6277(0, new class_1347(this));
        this.field_6201.method_6277(1, new PounceAtTargetGoal());
        this.field_6201.method_6277(2, new class_1366(this, 1.0d, true));
        this.field_6201.method_6277(3, new class_1394(this, 1.0d));
        this.field_6201.method_6277(4, new class_1361(this, class_1657.class, 8.0f));
        this.field_6201.method_6277(5, new class_1376(this));
        this.field_6185.method_6277(0, new class_1399(this, new Class[0]));
        this.field_6185.method_6277(1, new class_1400(this, class_1309.class, 10, true, false, entity -> {
            return (entity instanceof class_1657) || (entity instanceof class_1472) || (entity instanceof class_3988) || entity.method_6046() == class_1310.field_6291;
        }));
    }

    public static int getVariantsStatic() {
        return 5;
    }

    public boolean canJump() {
        return getLastJumpTime() > 5;
    }

    public static boolean isValidMoonPhase(class_1936 world) {
        int phase = BewitchmentAPI.getMoonPhase(world);
        return phase == 0;
    }

    public static boolean canSpawn(class_1299<WerepyreEntity> type, class_5425 world, class_3730 spawnReason, class_2338 pos, class_5819 random) {
        return world.method_8407() != class_1267.field_5801 && world.method_8401().method_188() > 24000 && isValidMoonPhase(world) && class_1588.method_20680(type, world, spawnReason, pos, random);
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/WerepyreEntity$PounceAtTargetGoal.class */
    public class PounceAtTargetGoal extends class_1352 {
        private class_1309 target;

        public PounceAtTargetGoal() {
            method_6265(EnumSet.of(class_1352.class_4134.field_18407, class_1352.class_4134.field_18405));
        }

        public boolean method_6264() {
            this.target = WerepyreEntity.this.method_5968();
            if (this.target == null) {
                return false;
            }
            double d10 = WerepyreEntity.this.method_5739(this.target);
            return d10 >= 3.0d && d10 <= 14.0d && WerepyreEntity.this.canJump() && WerepyreEntity.this.method_6051().method_43048(5) == 0;
        }

        public boolean method_6266() {
            return !WerepyreEntity.this.canJump();
        }

        public void method_6269() {
            WerepyreEntity.this.setLastJumpTime(0);
            WerepyreEntity.this.method_5951(this.target, 60.0f, 60.0f);
            class_243 vec3d = WerepyreEntity.this.method_18798();
            class_243 vec3d2 = new class_243(this.target.method_23317() - WerepyreEntity.this.method_23317(), (this.target.method_23318() + 1.0d) - WerepyreEntity.this.method_23318(), this.target.method_23321() - WerepyreEntity.this.method_23321());
            if (vec3d2.method_1027() > 1.0E-7d) {
                vec3d2 = vec3d2.method_1029().method_1021(0.8d).method_1019(vec3d.method_1021(0.2d));
            }
            WerepyreEntity.this.method_18800(vec3d2.field_1352, vec3d2.field_1351, vec3d2.field_1350);
        }
    }
}
