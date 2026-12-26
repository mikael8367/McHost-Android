package com.glisco.numismaticoverhaul.mixin;

import io.wispforest.owo.ui.layers.Layer;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/mixin/LayerInstanceAccessor.class */
@Mixin({Layer.Instance.class})
public interface LayerInstanceAccessor {
    @Accessor("layoutUpdaters")
    List<Runnable> numismatic$getLayoutUpdaters();
}
