package dev.mrsterner.besmirchment.common.transformation;

import moriyashiine.bewitchment.api.registry.Transformation;
import net.minecraft.class_1657;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/transformation/LichTransformation.class */
public class LichTransformation extends Transformation {
    public void onAdded(class_1657 entity) {
        if (entity instanceof LichAccessor) {
            ((LichAccessor) entity).updateCachedSouls();
        }
    }

    public void onRemoved(class_1657 entity) {
        if (entity instanceof LichAccessor) {
            ((LichAccessor) entity).updateCachedSouls();
            LichLogic.addAttributes(entity, -1);
        }
    }
}
