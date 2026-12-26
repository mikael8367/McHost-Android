package com.terraformersmc.terraform.boat.impl.mixin;

import com.mojang.datafixers.util.Pair;
import com.terraformersmc.terraform.boat.impl.client.TerraformBoatEntityRenderer;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatHolder;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1690;
import net.minecraft.class_2960;
import net.minecraft.class_554;
import net.minecraft.class_881;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/mixin/MixinBoatEntityRenderer.class */
@Mixin({class_881.class})
@Environment(EnvType.CLIENT)
public class MixinBoatEntityRenderer {
    /* JADX WARN: Multi-variable type inference failed */
    @Redirect(method = {"render"}, at = @At(value = "INVOKE", target = "Ljava/util/Map;get(Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object getTerraformBoatTextureAndModel(Map<class_1690.class_1692, Pair<class_2960, class_554>> map, Object type, class_1690 entity) {
        if ((entity instanceof TerraformBoatHolder) && (this instanceof TerraformBoatEntityRenderer)) {
            return ((TerraformBoatEntityRenderer) this).getTextureAndModel((TerraformBoatHolder) entity);
        }
        return map.get(type);
    }
}
