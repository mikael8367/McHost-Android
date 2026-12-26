package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v91 extends yv0 {
    @Override // com.google.android.gms.internal.ads.yv0
    public final void g(t91 t91Var, Set set) {
        synchronized (t91Var) {
            try {
                if (t91Var.D == null) {
                    t91Var.D = set;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yv0
    public final int r(t91 t91Var) {
        int i4;
        synchronized (t91Var) {
            i4 = t91Var.E - 1;
            t91Var.E = i4;
        }
        return i4;
    }
}
