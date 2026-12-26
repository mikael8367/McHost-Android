package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l91 {
    public static /* synthetic */ boolean a(Unsafe unsafe, o91 o91Var, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(o91Var, j, obj, obj2)) {
            if (unsafe.getObject(o91Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
