package dev.mrsterner.besmirchment.mixin;

import dev.mrsterner.besmirchment.common.registry.BSMTransformations;
import moriyashiine.bewitchment.common.registry.BWDamageSources;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_3222;
import net.minecraft.class_8103;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/mixin/WerepyreHackMixin.class */
@Mixin({class_1297.class, class_1309.class, class_1657.class, class_3222.class})
public class WerepyreHackMixin {
    @ModifyVariable(method = {"damage"}, at = @At("HEAD"))
    private class_1282 modifyDamage(class_1282 source) {
        class_1297 entity = (class_1297) class_1297.class.cast(this);
        if (source.method_48789(class_8103.field_42246) && BSMTransformations.isWerepyre(entity, true)) {
            return BWDamageSources.create(entity.method_37908(), BWDamageSources.SUN);
        }
        return source;
    }
}
