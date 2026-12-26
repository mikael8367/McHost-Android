package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.BSMConfig;
import dev.mrsterner.besmirchment.common.registry.BSMStatusEffects;
import dev.mrsterner.besmirchment.common.registry.BSMTags;
import java.util.function.Predicate;
import moriyashiine.bewitchment.api.registry.RitualFunction;
import moriyashiine.bewitchment.common.registry.BWComponents;
import moriyashiine.bewitchment.common.ritualfunction.BindFamiliarRitualFunction;
import moriyashiine.bewitchment.common.world.BWUniversalWorldState;
import net.minecraft.class_1263;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2396;
import net.minecraft.class_2487;
import net.minecraft.class_3218;
import net.minecraft.class_3545;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/BindFamiliarRitualFunctionMixin.class */
@Mixin(value = {BindFamiliarRitualFunction.class}, remap = false)
public abstract class BindFamiliarRitualFunctionMixin extends RitualFunction {
    public BindFamiliarRitualFunctionMixin(class_2396<?> startParticle, Predicate<class_1309> sacrifice) {
        super(startParticle, sacrifice);
    }

    @Inject(method = {"start"}, at = {@At(value = "INVOKE_ASSIGN", target = "net/minecraft/entity/LivingEntity.saveSelfNbt(Lnet/minecraft/nbt/NbtCompound;)Z", remap = true)}, locals = LocalCapture.CAPTURE_FAILSOFT, cancellable = true)
    private void start(class_3218 world, class_2338 glyphPos, class_2338 effectivePos, class_1263 inventory, boolean catFamiliar, CallbackInfo ci2, boolean succeeded, class_1799 taglock, class_1309 livingEntity, class_1657 closestPlayer, class_2487 entityTag) {
        if (BSMConfig.universalFamiliars && livingEntity.method_6059(BSMStatusEffects.LOVE) && !livingEntity.method_5864().method_20210(BSMTags.ILLEGAL_FAMILIARS)) {
            BWComponents.FAMILIAR_COMPONENT.get(livingEntity).setFamiliar(true);
            BWUniversalWorldState worldState = BWUniversalWorldState.get(world);
            class_2487 familiarTag = new class_2487();
            familiarTag.method_25927("UUID", entityTag.method_25926("UUID"));
            familiarTag.method_10582("id", class_7923.field_41177.method_10221(livingEntity.method_5864()).toString());
            worldState.familiars.add(new class_3545(closestPlayer.method_5667(), familiarTag));
            worldState.method_80();
            super.start(world, glyphPos, effectivePos, inventory, catFamiliar);
            ci2.cancel();
        }
    }
}
