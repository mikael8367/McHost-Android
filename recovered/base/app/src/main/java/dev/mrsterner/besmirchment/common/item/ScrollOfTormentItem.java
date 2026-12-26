package dev.mrsterner.besmirchment.common.item;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.BSMConfig;
import dev.mrsterner.besmirchment.common.entity.BeelzebubEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1452;
import net.minecraft.class_1538;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1814;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_2398;
import net.minecraft.class_3966;
import net.minecraft.class_5328;
import net.minecraft.class_5362;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/item/ScrollOfTormentItem.class */
public class ScrollOfTormentItem extends class_1792 {
    public ScrollOfTormentItem() {
        super(new FabricItemSettings().maxCount(1).rarity(class_1814.field_8907).fireproof());
    }

    public class_1799 method_7861(class_1799 stack, class_1937 world, class_1309 user) {
        class_3966 hit;
        if (!world.field_9236 && BSMConfig.enableBeelzebub && (user instanceof class_1657) && BewitchmentAPI.drainMagic((class_1657) user, 1, false) && (hit = BSMUtil.hitscanEntity(world, user, 8.0d, target -> {
            return (target instanceof class_1309) && !target.method_7325() && user.method_6057(target);
        })) != null && (hit.method_17782() instanceof class_1452)) {
            world.method_8454(hit.method_17782(), world.method_48963().method_48831(), (class_5362) null, hit.method_17784().field_1352, hit.method_17784().field_1351, hit.method_17784().field_1350, 1.0f, true, class_1937.class_7867.field_40888);
            class_1538 lightning = class_1299.field_6112.method_5883(world);
            lightning.method_5814(hit.method_17784().field_1352, hit.method_17784().field_1351, hit.method_17784().field_1350);
            world.method_8649(lightning);
            BeelzebubEntity beelzebub = BSMEntityTypes.BEELZEBUB.method_5883(world);
            beelzebub.method_5641(hit.method_17784().field_1352, hit.method_17784().field_1351, hit.method_17784().field_1350, user.method_6051().method_43057() * 360.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            hit.method_17782().method_5643(BWDamageSources.create(world, BWDamageSources.MAGIC_COPY), 42069.0f);
            world.method_8649(beelzebub);
            stack.method_7934(1);
        }
        return super.method_7861(stack, world, user);
    }

    public void method_7852(class_1937 world, class_1309 user, class_1799 stack, int remainingUseTicks) {
        if (!BSMConfig.enableBeelzebub) {
            return;
        }
        class_3966 hit = BSMUtil.hitscanEntity(world, user, 8.0d, target -> {
            return (target instanceof class_1309) && !target.method_7325() && user.method_6057(target);
        });
        if (world.field_9236) {
            if (hit != null && (hit.method_17782() instanceof class_1452)) {
                world.method_8406(class_2398.field_11226, hit.method_17782().method_23322(0.5d), hit.method_17782().method_23319(), hit.method_17782().method_23325(0.5d), 0.45d, 0.0d, 0.0d);
            }
        } else {
            if (hit != null && (hit.method_17782() instanceof class_1452)) {
                hit.method_17782().method_6092(new class_1293(class_1294.field_5909, 40, 10, true, false));
            }
            BewitchmentAPI.drainMagic((class_1657) user, 1, false);
        }
        super.method_7852(world, user, stack, remainingUseTicks);
    }

    public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
        return class_5328.method_29282(world, user, hand);
    }

    public int method_7881(class_1799 stack) {
        return 90;
    }

    public class_1839 method_7853(class_1799 stack) {
        return class_1839.field_8953;
    }
}
