package com.mchost.compat.completeconfig;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/* JADX INFO: loaded from: base.apk:mchost-compat/completeconfig-server-field-250.jar:com/mchost/compat/completeconfig/BooleanEntryServerFieldMixin.class */
@Mixin(targets = {"me.lortseam.completeconfig.data.BooleanEntry"}, remap = false)
public abstract class BooleanEntryServerFieldMixin {

    @Unique
    private boolean checkbox;
}
