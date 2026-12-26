package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j91 {
    public static /* synthetic */ boolean a(Unsafe unsafe, g91 g91Var, long j, d91 d91Var, d91 d91Var2) {
        while (!unsafe.compareAndSwapObject(g91Var, j, d91Var, d91Var2)) {
            if (unsafe.getObject(g91Var, j) != d91Var) {
                return false;
            }
        }
        return true;
    }
}
