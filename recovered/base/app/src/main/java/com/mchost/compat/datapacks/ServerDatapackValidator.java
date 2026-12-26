package com.mchost.compat.datapacks;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_32;
import net.minecraft.class_8580;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-datapack-validator-12111.jar:com/mchost/compat/datapacks/ServerDatapackValidator.class */
public final class ServerDatapackValidator {

    /* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-datapack-validator-12111.jar:com/mchost/compat/datapacks/ServerDatapackValidator$Holder.class */
    private static final class Holder {
        static final class_8580 FINDER = class_32.method_52235(FabricLoader.getInstance().getGameDir().resolve("allowed_symlinks.txt"));

        private Holder() {
        }
    }

    private ServerDatapackValidator() {
    }

    public static class_8580 finder() {
        return Holder.FINDER;
    }
}
