package dev.mrsterner.besmirchment.common.ritualfunction;

import dev.mrsterner.besmirchment.common.packet.LichRevivePacket;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.registry.RitualFunction;
import moriyashiine.bewitchment.common.BWConfig;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWCurses;
import net.minecraft.class_1263;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2561;
import net.minecraft.class_3218;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/ritualfunction/ReachLichdomRitualFunction.class */
public class ReachLichdomRitualFunction extends RitualFunction {
    public ReachLichdomRitualFunction() {
        super(class_2398.field_11211, living -> {
            return living.method_6046().equals(BewitchmentAPI.DEMON);
        });
    }

    public boolean isValid(class_3218 world, class_2338 pos, class_1263 inventory) {
        class_1657 closestPlayer = world.method_18459(((double) pos.method_10263()) + 0.5d, ((double) pos.method_10264()) + 0.5d, ((double) pos.method_10260()) + 0.5d, 8.0d, false);
        if (BSMTransformations.isLich(closestPlayer, false)) {
            closestPlayer.method_7353(class_2561.method_43471("message.besmirchment.no_liches"), true);
            return false;
        }
        if (!BWComponents.CURSES_COMPONENT.get(closestPlayer).hasCurse(BWCurses.APATHY)) {
            closestPlayer.method_7353(class_2561.method_43471("message.besmirchment.needs_apathy"), true);
            return false;
        }
        return super.isValid(world, pos, inventory);
    }

    public void start(class_3218 world, class_2338 glyphPos, class_2338 effectivePos, class_1263 inventory, boolean catFamiliar) {
        class_1657 closestPlayer = world.method_18459(((double) effectivePos.method_10263()) + 0.5d, ((double) effectivePos.method_10264()) + 0.5d, ((double) effectivePos.method_10260()) + 0.5d, 8.0d, false);
        if (!BSMTransformations.isLich(closestPlayer, false) && (BWComponents.CURSES_COMPONENT.get(closestPlayer).hasCurse(BWCurses.APATHY) || !BWConfig.enableCurses)) {
            BWComponents.TRANSFORMATION_COMPONENT.get(closestPlayer).getTransformation().onRemoved(closestPlayer);
            BWComponents.TRANSFORMATION_COMPONENT.get(closestPlayer).setAlternateForm(false);
            BWComponents.TRANSFORMATION_COMPONENT.get(closestPlayer).setTransformation(BSMTransformations.LICH);
            BWComponents.TRANSFORMATION_COMPONENT.get(closestPlayer).getTransformation().onAdded(closestPlayer);
            LichRevivePacket.send(closestPlayer);
            if (catFamiliar) {
                BWComponents.CURSES_COMPONENT.get(closestPlayer).removeCurse(BWCurses.APATHY);
                closestPlayer.method_6092(new class_1293(class_1294.field_5914, 1200, 2, true, true));
                closestPlayer.method_6092(new class_1293(class_1294.field_5907, 1200, 0, true, true));
            }
        }
        super.start(world, glyphPos, effectivePos, inventory, catFamiliar);
    }
}
