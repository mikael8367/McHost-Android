package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.client.renderer.DyedWerewolfFeatureRenderer;
import dev.mrsterner.besmirchment.common.Besmirchment;
import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import moriyashiine.bewitchment.client.model.entity.living.WerewolfEntityModel;
import moriyashiine.bewitchment.client.render.entity.living.WerewolfEntityRenderer;
import moriyashiine.bewitchment.common.entity.living.WerewolfEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_2960;
import net.minecraft.class_5617;
import net.minecraft.class_927;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/WerewolfEntityRendererMixin.class */
@Mixin(value = {WerewolfEntityRenderer.class}, remap = false)
@Environment(EnvType.CLIENT)
public abstract class WerewolfEntityRendererMixin extends class_927<WerewolfEntity, WerewolfEntityModel<WerewolfEntity>> {
    private static final class_2960 UNTINTED_TEXTURE = Besmirchment.id("textures/entity/werewolf/untinted.png");

    protected /* bridge */ /* synthetic */ boolean method_4055(class_1309 class_1309Var) {
        return super.method_4071((class_1308) class_1309Var);
    }

    protected /* bridge */ /* synthetic */ boolean method_3921(class_1297 class_1297Var) {
        return super.method_4071((class_1308) class_1297Var);
    }

    public WerewolfEntityRendererMixin(class_5617.class_5618 context, WerewolfEntityModel<WerewolfEntity> entityModel, float f10) {
        super(context, entityModel, f10);
    }

    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    private void injectConstructor(class_5617.class_5618 context, CallbackInfo ci2) {
        method_4046(new DyedWerewolfFeatureRenderer((WerewolfEntityRenderer) this));
    }

    @Inject(method = {"getTexture"}, at = {@At("HEAD")}, cancellable = true)
    private void getTexture(WerewolfEntity entity, CallbackInfoReturnable<class_2960> cir) {
        if (((DyeableEntity) entity).getColor() >= 0 || ((DyeableEntity) entity).getColor() == -69) {
            cir.setReturnValue(UNTINTED_TEXTURE);
        }
    }
}
