package com.google.android.gms.internal.ads;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ca1 extends t91 {
    public ba1 L;

    @Override // com.google.android.gms.internal.ads.g91
    public final void l() {
        ba1 ba1Var = this.L;
        if (ba1Var != null) {
            ba1Var.g();
        }
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void s(int i4) {
        this.H = null;
        if (i4 == 1) {
            this.L = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void y() {
        ba1 ba1Var = this.L;
        if (ba1Var != null) {
            try {
                ba1Var.f6526c.execute(ba1Var);
            } catch (RejectedExecutionException e10) {
                ba1Var.f6527d.f(e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void x(int i4, Object obj) {
    }
}
