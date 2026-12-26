package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.entity.WerepyreEntity;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import dev.mrsterner.besmirchment.common.transformation.WerepyreAccessor;
import java.util.List;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.item.PoppetItem;
import moriyashiine.bewitchment.api.misc.PoppetData;
import moriyashiine.bewitchment.common.entity.living.util.BWHostileEntity;
import moriyashiine.bewitchment.common.registry.BWObjects;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BewitchmentAPIMixin.class */
@Mixin(value = {BewitchmentAPI.class}, remap = false)
public class BewitchmentAPIMixin {
    @Inject(method = {"getTransformedPlayerEntity"}, at = {@At("RETURN")}, cancellable = true)
    private static void getTransformedPlayerEntity(class_1657 player, CallbackInfoReturnable<class_1309> cir) {
        if (BSMTransformations.isWerepyre(player, false)) {
            WerepyreEntity entity = BSMEntityTypes.WEREPYRE.method_5883(player.method_37908());
            entity.method_5841().method_12778(BWHostileEntity.VARIANT, Integer.valueOf(((WerepyreAccessor) player).getWerepyreVariant()));
            entity.setLastJumpTime(((WerepyreAccessor) player).getLastJumpTicks());
            entity.jumpBeginProgress = ((WerepyreAccessor) player).getLastJumpProgress();
            cir.setReturnValue(entity);
        }
        if (cir.getReturnValue() instanceof DyeableEntity) {
            ((class_1309) cir.getReturnValue()).setColor(((DyeableEntity) player).getColor());
        }
    }

    @Inject(method = {"isWerewolf"}, at = {@At("HEAD")}, cancellable = true)
    private static void isWerewolf(class_1297 entity, boolean includeHumanForm, CallbackInfoReturnable<Boolean> cir) {
        if (BSMTransformations.isWerepyre(entity, includeHumanForm)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = {"isPledged"}, at = {@At("HEAD")}, cancellable = true)
    private static void isPledged(class_1657 player, String pledge, CallbackInfoReturnable<Boolean> cir) {
        if (pledge.equals("pledge.bewitchment.herne") && BSMTransformations.hasWerepyrePledge(player)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = {"getPoppetFromInventory"}, at = {@At("HEAD")}, cancellable = true)
    private static void getPoppet(class_1937 world, PoppetItem item, class_1297 owner, List<class_1799> inventory, CallbackInfoReturnable<PoppetData> cir) {
        if (item == BWObjects.VAMPIRIC_POPPET) {
            if (BSMTransformations.isWerepyre(owner, true) || BSMTransformations.isWerepyre(owner, true)) {
                cir.setReturnValue(PoppetData.EMPTY);
            }
        }
    }
}
