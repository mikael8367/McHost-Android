package com.google.android.gms.internal.play_billing;

import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x4 extends pj {
    @Override // cf.pj
    public final boolean A(z4 z4Var, y4 y4Var, y4 y4Var2) {
        synchronized (z4Var) {
            try {
                if (z4Var.f18174c != y4Var) {
                    return false;
                }
                z4Var.f18174c = y4Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.pj
    public final void w(y4 y4Var, y4 y4Var2) {
        y4Var.f18155b = y4Var2;
    }

    @Override // cf.pj
    public final void x(y4 y4Var, Thread thread) {
        y4Var.f18154a = thread;
    }

    @Override // cf.pj
    public final boolean y(z4 z4Var, u2 u2Var, u2 u2Var2) {
        synchronized (z4Var) {
            try {
                if (z4Var.f18173b != u2Var) {
                    return false;
                }
                z4Var.f18173b = u2Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.pj
    public final boolean z(z4 z4Var, Object obj, Object obj2) {
        synchronized (z4Var) {
            try {
                if (z4Var.f18172a != obj) {
                    return false;
                }
                z4Var.f18172a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
