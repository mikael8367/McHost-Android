package net.devtech.stacc;

import net.minecraft.class_7922;
import net.minecraft.class_7923;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/stacc-1.5.3-pre.1.jar:net/devtech/stacc/StaccGlobals.class */
public final class StaccGlobals {
    public static final ThreadLocal<Long> COUNT = ThreadLocal.withInitial(() -> {
        return 0L;
    });
    static int max;
    static int lastSize;

    private StaccGlobals() {
    }

    public static int getMax() {
        int max2;
        class_7922 class_7922Var = class_7923.field_41178;
        int size = class_7922Var.method_10235().size();
        if (lastSize != size) {
            int iOrElse = class_7922Var.method_10220().mapToInt((v0) -> {
                return v0.method_7882();
            }).max().orElse(0);
            max2 = iOrElse;
            max = iOrElse;
            lastSize = size;
        } else {
            max2 = max;
        }
        return max2;
    }
}
