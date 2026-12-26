package dev.mrsterner.besmirchment.common.ritualfunction;

import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.item.WitchyDyeItem;
import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import java.util.List;
import java.util.function.Predicate;
import moriyashiine.bewitchment.api.registry.RitualFunction;
import net.minecraft.class_1263;
import net.minecraft.class_1297;
import net.minecraft.class_1472;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_1768;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2390;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_3218;
import net.minecraft.class_5819;
import org.joml.Vector3f;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/ritualfunction/ColorRitualFunction.class */
public class ColorRitualFunction extends RitualFunction {
    public ColorRitualFunction() {
        super(class_2398.field_11208, (Predicate) null);
    }

    public boolean isValid(class_3218 world, class_2338 pos, class_1263 inventory) {
        return super.isValid(world, pos, inventory);
    }

    public void tick(class_1937 world, class_2338 glyphPos, class_2338 effectivePos, boolean catFamiliar) {
        super.tick(world, glyphPos, effectivePos, catFamiliar);
        if (world.field_9236) {
            class_5819 random = world.method_8409();
            class_243 v2 = class_243.method_24457(BSMUtil.HSBtoRGB(random.method_43057(), 1.0f, 1.0f));
            Vector3f rgb = new Vector3f((float) v2.field_1352, (float) v2.field_1351, (float) v2.field_1350);
            world.method_8406(new class_2390(rgb, 1.0f + random.method_43057()), ((double) effectivePos.method_10263()) + 0.5d + (random.method_43059() * 2.0d), effectivePos.method_10264() + (random.method_43057() * 2.0f), ((double) effectivePos.method_10260()) + 0.5d + (random.method_43059() * 2.0d), random.method_43059(), random.method_43059(), random.method_43059());
            return;
        }
        if (world.method_8510() % 10 == 0) {
            int amount = catFamiliar ? 12 : 4;
            class_238 box = new class_238(effectivePos.method_10069(-4, -2, -4), effectivePos.method_10069(4, 2, 4));
            List<class_1297> entityList = world.method_8390(class_1297.class, box, entity -> {
                return (entity instanceof DyeableEntity) || (entity instanceof class_1472) || ((entity instanceof class_1542) && (((class_1542) entity).method_6983().method_7909() instanceof class_1768));
            });
            for (int i4 = 0; i4 < Math.min(amount, entityList.size()); i4++) {
                class_1297 class_1297Var = entityList.get(i4);
                int color = BSMUtil.HSBtoRGB(world.field_9229.method_43057(), 1.0f, 1.0f);
                if ((class_1297Var instanceof DyeableEntity) && !(class_1297Var instanceof class_1657)) {
                    ((DyeableEntity) class_1297Var).setColor(color);
                } else if ((class_1297Var instanceof class_1542) && (((class_1542) class_1297Var).method_6983().method_7909() instanceof class_1768)) {
                    if (((class_1542) class_1297Var).method_6983().method_7909() instanceof WitchyDyeItem) {
                        for (int i10 = 0; i10 < ((class_1542) class_1297Var).method_6983().method_7947(); i10++) {
                            class_1799 stack = new class_1799(BSMObjects.WITCHY_DYE);
                            BSMObjects.WITCHY_DYE.method_7799(stack, world.field_9229.method_43057() < 0.1f ? -69 : BSMUtil.HSBtoRGB(world.field_9229.method_43057(), 1.0f, 1.0f));
                            world.method_8649(new class_1542(world, class_1297Var.method_23317(), class_1297Var.method_23318(), class_1297Var.method_23321(), stack));
                        }
                        class_1297Var.method_5650(class_1297.class_5529.field_26999);
                    } else {
                        ((class_1542) class_1297Var).method_6983().method_7909().method_7799(((class_1542) class_1297Var).method_6983(), color);
                    }
                } else if (class_1297Var instanceof class_1472) {
                    ((class_1472) class_1297Var).method_6631(class_1767.values()[world.field_9229.method_43048(class_1767.values().length)]);
                }
            }
        }
    }
}
