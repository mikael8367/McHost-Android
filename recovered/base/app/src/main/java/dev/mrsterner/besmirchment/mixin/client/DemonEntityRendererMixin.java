package dev.mrsterner.besmirchment.mixin.client;

import dev.mrsterner.besmirchment.client.renderer.TamedDemonEntityRenderer;
import moriyashiine.bewitchment.client.model.entity.living.DemonEntityModel;
import moriyashiine.bewitchment.client.render.entity.living.DemonEntityRenderer;
import moriyashiine.bewitchment.common.entity.living.DemonEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_5617;
import net.minecraft.class_927;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/client/DemonEntityRendererMixin.class */
@Mixin(value = {DemonEntityRenderer.class}, remap = false)
@Environment(EnvType.CLIENT)
public abstract class DemonEntityRendererMixin extends class_927<DemonEntity, DemonEntityModel<DemonEntity>> {
    protected /* bridge */ /* synthetic */ boolean method_4055(class_1309 class_1309Var) {
        return super.method_4071((class_1308) class_1309Var);
    }

    protected /* bridge */ /* synthetic */ boolean method_3921(class_1297 class_1297Var) {
        return super.method_4071((class_1308) class_1297Var);
    }

    public DemonEntityRendererMixin(class_5617.class_5618 context, DemonEntityModel<DemonEntity> entityModel, float f10) {
        super(context, entityModel, f10);
    }

    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    private void injectConstructor(class_5617.class_5618 context, CallbackInfo ci2) {
        method_4046(new TamedDemonEntityRenderer((DemonEntityRenderer) this));
    }
}
