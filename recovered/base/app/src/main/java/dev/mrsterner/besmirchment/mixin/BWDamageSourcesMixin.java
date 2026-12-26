package dev.mrsterner.besmirchment.mixin;

import com.unity3d.services.UnityAdsConstants;
import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.api.BewitchmentAPI;
import moriyashiine.bewitchment.api.component.BloodComponent;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import net.minecraft.class_1282;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BWDamageSourcesMixin.class */
@Mixin(value = {BWDamageSources.class}, remap = false)
public class BWDamageSourcesMixin {
    @Inject(method = {"handleDamage"}, at = {@At("TAIL")}, cancellable = true)
    private static void handleDamage(class_1309 entity, class_1282 source, float amount, CallbackInfoReturnable<Float> cir) {
        if (BewitchmentAPI.isWeakToSilver(entity) && BewitchmentAPI.isSourceFromSilver(source)) {
            cir.setReturnValue(Float.valueOf(amount + 4.0f));
        } else if (BSMTransformations.isWerepyre(entity, true)) {
            cir.setReturnValue(Float.valueOf(handleWerepyreDamage(entity, source, amount)));
        }
    }

    @Unique
    private static float handleWerepyreDamage(class_1309 entity, class_1282 source, float amount) {
        if (!BWDamageSources.isEffective(source, true) && entity.method_6032() - amount < 1.0f) {
            BloodComponent bloodAccessor = BWComponents.BLOOD_COMPONENT.get(entity);
            while (entity.method_6032() - amount <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && bloodAccessor.getBlood() > 0) {
                amount -= 1.0f;
                bloodAccessor.drainBlood(2, false);
            }
        }
        return amount;
    }
}
