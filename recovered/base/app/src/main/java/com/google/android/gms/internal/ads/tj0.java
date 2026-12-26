package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tj0 extends cw implements z70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public vk0 f13266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b1.p f13267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hx f13268c;

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void A2(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13912c.v1(x70.f14474d);
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void B1(e9.a aVar) {
        b1.p pVar = this.f13267b;
        if (pVar != null) {
            synchronized (pVar) {
                ((my) pVar.f1848c).b(null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void D(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13910a.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void E2() {
        hx hxVar = this.f13268c;
        if (hxVar != null) {
            String str = ((yi0) hxVar.f8823d).f14876a;
            int i4 = z7.z.f37050b;
            a8.m.f("Fail to initialize adapter ".concat(String.valueOf(str)));
        }
    }

    @Override // com.google.android.gms.internal.ads.z70
    public final synchronized void G1(b1.p pVar) {
        this.f13267b = pVar;
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void H1(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13913d.t(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void K(e9.a aVar) {
        hx hxVar = this.f13268c;
        if (hxVar != null) {
            yi0 yi0Var = (yi0) hxVar.f8823d;
            int i4 = 8;
            ((pk0) hxVar.f8824e).f11673c.execute(new s1(i4, (nq0) hxVar.f8821b, (hq0) hxVar.f8822c, yi0Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void Z3(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13911b.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void k1(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13913d.c();
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void l2(e9.a aVar, ew ewVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13913d.t(ewVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void n1() {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.f13912c.A1();
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void w(e9.a aVar) {
        vk0 vk0Var = this.f13266a;
        if (vk0Var != null) {
            vk0Var.w(aVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.dw
    public final synchronized void y0(e9.a aVar, int i4) {
        b1.p pVar = this.f13267b;
        if (pVar != null) {
            pVar.h(i4);
        }
    }
}
