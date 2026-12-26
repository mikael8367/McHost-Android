package io.github.ladysnake.impersonate.impl.mixin.client;

import net.minecraft.class_640;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/client/AbstractClientPlayerEntityAccessor.class */
@Mixin({class_742.class})
public interface AbstractClientPlayerEntityAccessor {
    @Accessor
    void setPlayerListEntry(class_640 class_640Var);
}
