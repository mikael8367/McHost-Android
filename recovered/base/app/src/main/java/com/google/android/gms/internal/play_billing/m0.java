package com.google.android.gms.internal.play_billing;

import cf.hj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends hj {
    @Override // cf.hj
    public final void A(o0 o0Var, o0 o0Var2) {
        o0Var.f18060b = o0Var2;
    }

    @Override // cf.hj
    public final void B(o0 o0Var, Thread thread) {
        o0Var.f18059a = thread;
    }

    @Override // cf.hj
    public final boolean C(y0 y0Var, j0 j0Var, j0 j0Var2) {
        synchronized (y0Var) {
            try {
                if (y0Var.f18068b != j0Var) {
                    return false;
                }
                y0Var.f18068b = j0Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.hj
    public final boolean D(p0 p0Var, Object obj, Object obj2) {
        synchronized (p0Var) {
            try {
                if (p0Var.f18067a != obj) {
                    return false;
                }
                p0Var.f18067a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.hj
    public final boolean E(p0 p0Var, o0 o0Var, o0 o0Var2) {
        synchronized (p0Var) {
            try {
                if (p0Var.f18069c != o0Var) {
                    return false;
                }
                p0Var.f18069c = o0Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.hj
    public final j0 x(y0 y0Var) {
        j0 j0Var;
        j0 j0Var2 = j0.f18010d;
        synchronized (y0Var) {
            try {
                j0Var = y0Var.f18068b;
                if (j0Var != j0Var2) {
                    y0Var.f18068b = j0Var2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j0Var;
    }

    @Override // cf.hj
    public final o0 z(y0 y0Var) {
        o0 o0Var;
        o0 o0Var2 = o0.f18058c;
        synchronized (y0Var) {
            try {
                o0Var = y0Var.f18069c;
                if (o0Var != o0Var2) {
                    y0Var.f18069c = o0Var2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o0Var;
    }
}
