package com.terraformersmc.terraform.boat.impl.mixin;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatHolder;
import net.minecraft.class_1690;
import net.minecraft.class_1935;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/mixin/MixinBoatEntity.class */
@Mixin({class_1690.class})
public class MixinBoatEntity {
    /* JADX WARN: Multi-variable type inference failed */
    @ModifyArg(method = {"fall(DZLnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)V"}, index = 0, at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/vehicle/BoatEntity;dropItem(Lnet/minecraft/item/ItemConvertible;)Lnet/minecraft/entity/ItemEntity;", ordinal = 0))
    private class_1935 replaceTerraformPlanksDropItem(class_1935 original) {
        if (this instanceof TerraformBoatHolder) {
            TerraformBoatType boat = ((TerraformBoatHolder) this).getTerraformBoat();
            return boat.getPlanks();
        }
        return original;
    }
}
