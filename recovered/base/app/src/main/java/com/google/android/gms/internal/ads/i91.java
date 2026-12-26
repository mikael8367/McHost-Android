package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i91 extends s80 {
    @Override // com.google.android.gms.internal.ads.s80
    public final boolean J(o91 o91Var, n91 n91Var, n91 n91Var2) {
        synchronized (o91Var) {
            try {
                if (o91Var.f11252c != n91Var) {
                    return false;
                }
                o91Var.f11252c = n91Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean P(g91 g91Var, d91 d91Var, d91 d91Var2) {
        synchronized (g91Var) {
            try {
                if (g91Var.f11251b != d91Var) {
                    return false;
                }
                g91Var.f11251b = d91Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final n91 R(g91 g91Var) {
        n91 n91Var;
        n91 n91Var2 = n91.f10817c;
        synchronized (g91Var) {
            try {
                n91Var = g91Var.f11252c;
                if (n91Var != n91Var2) {
                    g91Var.f11252c = n91Var2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return n91Var;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final d91 W(g91 g91Var) {
        d91 d91Var;
        d91 d91Var2 = d91.f7206d;
        synchronized (g91Var) {
            try {
                d91Var = g91Var.f11251b;
                if (d91Var != d91Var2) {
                    g91Var.f11251b = d91Var2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d91Var;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean b0(o91 o91Var, Object obj, Object obj2) {
        synchronized (o91Var) {
            try {
                if (o91Var.f11250a != obj) {
                    return false;
                }
                o91Var.f11250a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void o(n91 n91Var, Thread thread) {
        n91Var.f10818a = thread;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void y(n91 n91Var, n91 n91Var2) {
        n91Var.f10819b = n91Var2;
    }
}
