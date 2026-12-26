package dev.mrsterner.besmirchment.common.entity;

import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMObjects;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import java.util.List;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1768;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_3857;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/WitchyDyeEntity.class */
public class WitchyDyeEntity extends class_3857 {
    public WitchyDyeEntity(class_1937 world, class_1309 owner) {
        super(BSMEntityTypes.WITCHY_DYE, owner, world);
    }

    public WitchyDyeEntity(class_1299<? extends class_3857> entityType, class_1937 world) {
        super(entityType, world);
    }

    protected void method_7488(class_239 hitResult) {
        super.method_7488(hitResult);
        if (!method_37908().field_9236) {
            class_238 box = method_5829().method_1009(2.0d, 2.0d, 2.0d);
            List<class_1309> list = method_37908().method_18467(class_1309.class, box);
            int color = (method_16943().method_7985() && method_16943().method_7969().method_10545("Color")) ? method_16943().method_7969().method_10550("Color") : -1;
            for (class_1309 class_1309Var : list) {
                if ((class_1309Var instanceof DyeableEntity) && (!(class_1309Var instanceof class_1657) || BewitchmentAPI.isWerewolf(class_1309Var, false) || BSMTransformations.isLich(class_1309Var, false))) {
                    ((DyeableEntity) class_1309Var).setColor(color);
                }
                for (class_1799 itemStack : class_1309Var.method_5743()) {
                    if (itemStack.method_7909() instanceof class_1768) {
                        if (color < 0) {
                            if (color == -69) {
                                itemStack.method_7909().method_7799(itemStack, color);
                            } else {
                                itemStack.method_7909().method_7798(itemStack);
                            }
                        } else {
                            itemStack.method_7909().method_7799(itemStack, color);
                        }
                    }
                }
            }
            method_37908().method_20290(2007, method_24515(), BSMObjects.WITCHY_DYE.method_7800(method_16943()));
            method_5650(class_1297.class_5529.field_26999);
        }
    }

    protected class_1792 method_16942() {
        return BSMObjects.WITCHY_DYE;
    }
}
