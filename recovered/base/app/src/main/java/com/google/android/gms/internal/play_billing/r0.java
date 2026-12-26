package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, p0 p0Var, long j, Object obj, Object obj2) {
        while (!q0.a(unsafe, p0Var, j, obj, obj2)) {
            if (unsafe.getObject(p0Var, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
