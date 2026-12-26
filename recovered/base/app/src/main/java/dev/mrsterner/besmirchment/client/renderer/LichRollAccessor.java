package dev.mrsterner.besmirchment.client.renderer;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/client/renderer/LichRollAccessor.class */
public interface LichRollAccessor {
    @Environment(EnvType.CLIENT)
    int getLastRollTicks();
}
