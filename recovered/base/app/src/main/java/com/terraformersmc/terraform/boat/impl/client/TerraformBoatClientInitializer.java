package com.terraformersmc.terraform.boat.impl.client;

import com.terraformersmc.terraform.boat.impl.TerraformBoatInitializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/client/TerraformBoatClientInitializer.class */
@Environment(EnvType.CLIENT)
public final class TerraformBoatClientInitializer implements ClientModInitializer {
    public void onInitializeClient() {
        EntityRendererRegistry.register(TerraformBoatInitializer.BOAT, context -> {
            return new TerraformBoatEntityRenderer(context, false);
        });
        EntityRendererRegistry.register(TerraformBoatInitializer.CHEST_BOAT, context2 -> {
            return new TerraformBoatEntityRenderer(context2, true);
        });
    }
}
