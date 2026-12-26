package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 extends os implements z70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ps f12858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b1.p f12859b;

    @Override // com.google.android.gms.internal.ads.z70
    public final synchronized void G1(b1.p pVar) {
        this.f12859b = pVar;
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void V3(v7.z1 z1Var) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.V3(z1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void W(gw gwVar) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.W(gwVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void a() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.a();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void c4(int i4, String str) {
        b1.p pVar = this.f12859b;
        if (pVar != null) {
            synchronized (pVar) {
                try {
                    if (!pVar.f1846a) {
                        pVar.f1846a = true;
                        if (str == null) {
                            str = al0.c(i4, ((yi0) pVar.f1847b).f14876a);
                        }
                        pVar.m(new v7.z1(i4, str, "undefined", null, null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void d() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.d();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void g() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.g();
        }
    }

    public final synchronized void j4(bl0 bl0Var) {
        this.f12858a = bl0Var;
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void k() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.k();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void k3(ro roVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void r2(v7.z1 z1Var) {
        b1.p pVar = this.f12859b;
        if (pVar != null) {
            synchronized (pVar) {
                if (!pVar.f1846a) {
                    pVar.f1846a = true;
                    pVar.m(z1Var);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void s2() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.s2();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void v3(ew ewVar) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.v3(ewVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void x(int i4) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.x(i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void y(String str) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.y(str);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void z3(String str, String str2) {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.z3(str, str2);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zze() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzf() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzg(int i4) {
        b1.p pVar = this.f12859b;
        if (pVar != null) {
            pVar.h(i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzh() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzi() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzj() {
        try {
            ps psVar = this.f12858a;
            if (psVar != null) {
                psVar.zzj();
            }
            b1.p pVar = this.f12859b;
            if (pVar != null) {
                synchronized (pVar) {
                    ((my) pVar.f1848c).b(null);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzk() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final synchronized void zzn() {
        ps psVar = this.f12858a;
        if (psVar != null) {
            psVar.zzn();
        }
    }
}
