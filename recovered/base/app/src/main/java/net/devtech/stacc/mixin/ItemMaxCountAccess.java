package net.devtech.stacc.mixin;

import net.minecraft.class_1792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/mixin/ItemMaxCountAccess.class */
@Mixin({class_1792.class})
public interface ItemMaxCountAccess {
    @Accessor
    @Mutable
    void setMaxCount(int i4);
}
