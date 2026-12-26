package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bu implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6673c;

    public /* synthetic */ bu(int i4, Object obj, boolean z2) {
        this.f6671a = i4;
        this.f6673c = obj;
        this.f6672b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z2 = false;
        switch (this.f6671a) {
            case 0:
                ((cu) this.f6673c).C(this.f6672b);
                break;
            case 1:
                db0 db0Var = (db0) this.f6673c;
                boolean z8 = this.f6672b;
                ?? r7 = db0Var.f7245w;
                if (r7 != 0) {
                    db0Var.f7236n.m(null, r7.E0(), db0Var.f7245w.zzh(), db0Var.f7245w.zzi(), z8, db0Var.k(), 0);
                } else {
                    int i4 = z7.z.f37050b;
                    a8.m.a("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                }
                break;
            case 2:
                bc0 bc0Var = (bc0) this.f6673c;
                boolean z10 = this.f6672b;
                bc0Var.getClass();
                String str = zr0.f15760a;
                wu1 wu1Var = ((pu1) bc0Var.f6536c).f11749a;
                if (wu1Var.f14318m0 != z10) {
                    wu1Var.f14318m0 = z10;
                    zg0 zg0Var = wu1Var.I;
                    zg0Var.c(23, new en1(z10));
                    zg0Var.d();
                    break;
                }
                break;
            case 3:
                ((h8.q) this.f6673c).d(this.f6672b, false);
                break;
            case 4:
                u7.e eVar = (u7.e) this.f6673c;
                boolean z11 = this.f6672b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    u7.e.p(eVar.F, eVar.H, z11, eVar.I).k();
                } catch (NullPointerException e10) {
                    eVar.D.c(2027, System.currentTimeMillis() - jCurrentTimeMillis, e10);
                    return;
                }
                break;
            default:
                x9.k2 k2Var = (x9.k2) this.f6673c;
                x9.j1 j1Var = (x9.j1) k2Var.f20791a;
                boolean zA = j1Var.a();
                boolean z12 = j1Var.U != null && j1Var.U.booleanValue();
                boolean z13 = this.f6672b;
                j1Var.U = Boolean.valueOf(z13);
                if (z12 == z13) {
                    x9.t0 t0Var = j1Var.f35599f;
                    x9.j1.l(t0Var);
                    t0Var.J.f(Boolean.valueOf(z13), "Default data collection state already set to");
                }
                if (j1Var.a() != zA) {
                    boolean zA2 = j1Var.a();
                    if (j1Var.U != null && j1Var.U.booleanValue()) {
                        z2 = true;
                    }
                    if (zA2 != z2) {
                        x9.t0 t0Var2 = j1Var.f35599f;
                        x9.j1.l(t0Var2);
                        t0Var2.G.g("Default data collection is different than actual status", Boolean.valueOf(z13), Boolean.valueOf(zA));
                    }
                } else {
                    x9.t0 t0Var3 = j1Var.f35599f;
                    x9.j1.l(t0Var3);
                    t0Var3.G.g("Default data collection is different than actual status", Boolean.valueOf(z13), Boolean.valueOf(zA));
                }
                k2Var.R();
                break;
        }
    }

    public bu(x9.k2 k2Var, boolean z2) {
        this.f6671a = 5;
        this.f6672b = z2;
        Objects.requireNonNull(k2Var);
        this.f6673c = k2Var;
    }
}
