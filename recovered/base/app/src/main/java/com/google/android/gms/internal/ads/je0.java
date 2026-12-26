package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class je0 implements r80, b80, n70, t70, v7.a, c90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pj f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9385b = false;

    public je0(pj pjVar, tp0 tp0Var) {
        this.f9384a = pjVar;
        pjVar.b(2);
        if (tp0Var != null) {
            pjVar.b(1101);
        }
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void A(tk tkVar) {
        pj pjVar = this.f9384a;
        synchronized (pjVar) {
            if (pjVar.f11665c) {
                try {
                    pjVar.f11664b.h(tkVar);
                } catch (NullPointerException e10) {
                    u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e10);
                }
            }
        }
        pjVar.b(1103);
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void e(boolean z2) {
        this.f9384a.b(true != z2 ? 1106 : 1105);
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void f(tk tkVar) {
        pj pjVar = this.f9384a;
        synchronized (pjVar) {
            if (pjVar.f11665c) {
                try {
                    pjVar.f11664b.h(tkVar);
                } catch (NullPointerException e10) {
                    u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e10);
                }
            }
        }
        pjVar.b(1102);
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        this.f9384a.a(new p80(nq0Var));
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void k() {
        this.f9384a.b(1109);
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        int i4 = z1Var.f34185a;
        pj pjVar = this.f9384a;
        switch (i4) {
            case 1:
                pjVar.b(101);
                break;
            case 2:
                pjVar.b(102);
                break;
            case 3:
                pjVar.b(5);
                break;
            case 4:
                pjVar.b(103);
                break;
            case 5:
                pjVar.b(104);
                break;
            case 6:
                pjVar.b(105);
                break;
            case 7:
                pjVar.b(106);
                break;
            default:
                pjVar.b(4);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void n(boolean z2) {
        this.f9384a.b(true != z2 ? 1108 : 1107);
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void p(tk tkVar) {
        pj pjVar = this.f9384a;
        synchronized (pjVar) {
            if (pjVar.f11665c) {
                try {
                    pjVar.f11664b.h(tkVar);
                } catch (NullPointerException e10) {
                    u7.k.C.f33314h.d("AdMobClearcutLogger.modify", e10);
                }
            }
        }
        pjVar.b(1104);
    }

    @Override // v7.a
    public final synchronized void u() {
        if (this.f9385b) {
            this.f9384a.b(8);
        } else {
            this.f9384a.b(7);
            this.f9385b = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final synchronized void x() {
        this.f9384a.b(6);
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        this.f9384a.b(3);
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
    }
}
