package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k91 {
    public static /* synthetic */ boolean a(Unsafe unsafe, o91 o91Var, long j, n91 n91Var, n91 n91Var2) {
        while (!unsafe.compareAndSwapObject(o91Var, j, n91Var, n91Var2)) {
            if (unsafe.getObject(o91Var, j) != n91Var) {
                return false;
            }
        }
        return true;
    }
}
