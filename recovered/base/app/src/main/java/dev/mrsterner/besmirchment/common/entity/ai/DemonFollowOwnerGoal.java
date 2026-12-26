package dev.mrsterner.besmirchment.common.entity.ai;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.entity.interfaces.TameableDemon;
import java.util.EnumSet;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.minecraft.class_1309;
import net.minecraft.class_1352;
import net.minecraft.class_14;
import net.minecraft.class_1407;
import net.minecraft.class_1408;
import net.minecraft.class_1409;
import net.minecraft.class_2338;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_4538;
import net.minecraft.class_7;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/ai/DemonFollowOwnerGoal.class */
public class DemonFollowOwnerGoal<T extends DemonEntity & TameableDemon> extends class_1352 {
    private final T tameable;
    private class_1309 owner;
    private final class_4538 world;
    private final double speed;
    private final class_1408 navigation;
    private int updateCountdownTicks;
    private final float maxDistance;
    private final float minDistance;
    private float oldWaterPathfindingPenalty;
    private final boolean leavesAllowed;

    public DemonFollowOwnerGoal(T tameable, double speed, float minDistance, float maxDistance, boolean leavesAllowed) {
        this.tameable = tameable;
        this.world = tameable.method_37908();
        this.speed = speed;
        this.navigation = tameable.method_5942();
        this.minDistance = minDistance;
        this.maxDistance = maxDistance;
        this.leavesAllowed = leavesAllowed;
        method_6265(EnumSet.of(class_1352.class_4134.field_18405, class_1352.class_4134.field_18406));
        if (!(tameable.method_5942() instanceof class_1409) && !(tameable.method_5942() instanceof class_1407)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    public boolean method_6264() {
        class_1309 livingEntity = this.tameable.getOwner();
        if (livingEntity == null || livingEntity.method_7325() || this.tameable.isSitting() || this.tameable.method_5858(livingEntity) < this.minDistance * this.minDistance) {
            return false;
        }
        this.owner = livingEntity;
        return true;
    }

    public boolean method_6266() {
        return (this.navigation.method_6357() || this.tameable.isSitting() || this.tameable.method_5858(this.owner) <= ((double) (this.maxDistance * this.maxDistance))) ? false : true;
    }

    public void method_6269() {
        this.updateCountdownTicks = 0;
        this.oldWaterPathfindingPenalty = this.tameable.method_5944(class_7.field_18);
        this.tameable.method_5941(class_7.field_18, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public void method_6270() {
        this.owner = null;
        this.navigation.method_6340();
        this.tameable.method_5941(class_7.field_18, this.oldWaterPathfindingPenalty);
    }

    public void method_6268() {
        this.tameable.method_5988().method_6226(this.owner, 10.0f, this.tameable.method_5978());
        int i4 = this.updateCountdownTicks - 1;
        this.updateCountdownTicks = i4;
        if (i4 <= 0) {
            this.updateCountdownTicks = 10;
            if (this.tameable.method_5934() || this.tameable.method_5765()) {
                return;
            }
            if (this.tameable.method_5858(this.owner) >= 144.0d) {
                tryTeleport();
            } else {
                this.navigation.method_6335(this.owner, this.speed);
            }
        }
    }

    private void tryTeleport() {
        class_2338 blockPos = this.owner.method_24515();
        for (int i4 = 0; i4 < 10; i4++) {
            int j = getRandomInt(-3, 3);
            int k10 = getRandomInt(-1, 1);
            int l10 = getRandomInt(-3, 3);
            boolean bl = tryTeleportTo(blockPos.method_10263() + j, blockPos.method_10264() + k10, blockPos.method_10260() + l10);
            if (bl) {
                return;
            }
        }
    }

    private boolean tryTeleportTo(int x3, int y2, int z2) {
        if ((Math.abs(((double) x3) - this.owner.method_23317()) < 2.0d && Math.abs(((double) z2) - this.owner.method_23321()) < 2.0d) || !canTeleportTo(new class_2338(x3, y2, z2))) {
            return false;
        }
        this.tameable.method_5808(((double) x3) + 0.5d, y2, ((double) z2) + 0.5d, this.tameable.method_36454(), this.tameable.method_36455());
        this.navigation.method_6340();
        return true;
    }

    private boolean canTeleportTo(class_2338 pos) {
        class_7 pathNodeType = class_14.method_23476(this.world, pos.method_25503());
        if (pathNodeType != class_7.field_12) {
            return false;
        }
        class_2680 blockState = this.world.method_8320(pos.method_10074());
        if (!this.leavesAllowed && (blockState.method_26204() instanceof class_2397)) {
            return false;
        }
        class_2338 blockPos = pos.method_10059(this.tameable.method_24515());
        return this.world.method_8587(this.tameable, this.tameable.method_5829().method_996(blockPos));
    }

    private int getRandomInt(int min, int max) {
        return this.tameable.method_6051().method_43048((max - min) + 1) + min;
    }
}
