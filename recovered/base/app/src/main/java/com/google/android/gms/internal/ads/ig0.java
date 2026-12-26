package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ig0 implements y7.k, q10 {
    public long C;
    public v7.o1 D;
    public boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f9051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public gg0 f9052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u00 f9053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9055f;

    public ig0(Context context, a8.a aVar) {
        this.f9050a = context;
        this.f9051b = aVar;
    }

    public final synchronized void a(v7.o1 o1Var, up upVar, jp jpVar, up upVar2) {
        if (c(o1Var)) {
            try {
                u7.k kVar = u7.k.C;
                mr mrVar = kVar.f33310d;
                u00 u00VarE = mr.e(this.f9050a, new y0(0, 0, 0), "", false, false, null, null, this.f9051b, null, null, new pj(), null, null, null, null, null);
                this.f9053d = u00VarE;
                o10 o10VarP = u00VarE.P();
                if (o10VarP == null) {
                    int i4 = z7.z.f37050b;
                    a8.m.f("Failed to obtain a web view for the ad inspector");
                    try {
                        kVar.f33314h.d("InspectorUi.openInspector 2", new NullPointerException("Failed to obtain a web view for the ad inspector"));
                        o1Var.b1(s80.M(17, "Failed to obtain a web view for the ad inspector", null));
                        return;
                    } catch (RemoteException e10) {
                        u7.k.C.f33314h.d("InspectorUi.openInspector 3", e10);
                        return;
                    }
                }
                this.D = o1Var;
                Context context = this.f9050a;
                o10VarP.j(null, null, null, null, null, false, null, null, null, null, null, null, null, upVar, null, new jp(context, 6), jpVar, upVar2, null, null, null, null, null);
                o10VarP.C = this;
                this.f9053d.loadUrl((String) v7.r.f34166e.f34169c.a(yl.Da));
                x9.a0.j(context, new AdOverlayInfoParcel(this, this.f9053d, this.f9051b), true, null);
                kVar.f33316k.getClass();
                this.C = System.currentTimeMillis();
            } catch (d10 e11) {
                int i10 = z7.z.f37050b;
                a8.m.g("Failed to obtain a web view for the ad inspector", e11);
                try {
                    u7.k.C.f33314h.d("InspectorUi.openInspector 0", e11);
                    o1Var.b1(s80.M(17, "Failed to obtain a web view for the ad inspector", null));
                } catch (RemoteException e12) {
                    u7.k.C.f33314h.d("InspectorUi.openInspector 1", e12);
                }
            }
        }
    }

    public final synchronized void b() {
        if (this.f9054e && this.f9055f) {
            ky.f9968f.execute(new g40(this, 12));
        }
    }

    public final synchronized boolean c(v7.o1 o1Var) {
        ul ulVar = yl.Ca;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            int i4 = z7.z.f37050b;
            a8.m.f("Ad inspector had an internal error.");
            try {
                o1Var.b1(s80.M(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.f9052c == null) {
            int i10 = z7.z.f37050b;
            a8.m.f("Ad inspector had an internal error.");
            try {
                u7.k.C.f33314h.d("InspectorUi.shouldOpenUi", new NullPointerException("InspectorManager null"));
                o1Var.b1(s80.M(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.f9054e && !this.f9055f) {
            u7.k.C.f33316k.getClass();
            if (System.currentTimeMillis() >= this.C + ((long) ((Integer) rVar.f34169c.a(yl.Fa)).intValue())) {
                return true;
            }
        }
        int i11 = z7.z.f37050b;
        a8.m.f("Ad inspector cannot be opened because it is already open.");
        try {
            o1Var.b1(s80.M(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q10
    public final synchronized void q(String str, int i4, String str2, boolean z2) {
        if (z2) {
            z7.z.k("Ad inspector loaded.");
            this.f9054e = true;
            b();
            return;
        }
        int i10 = z7.z.f37050b;
        a8.m.f("Ad inspector failed to load.");
        try {
            ey eyVar = u7.k.C.f33314h;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 46 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
            sb2.append("Failed to load UI. Error code: ");
            sb2.append(i4);
            sb2.append(", Description: ");
            sb2.append(str);
            sb2.append(", Failing URL: ");
            sb2.append(str2);
            eyVar.d("InspectorUi.onAdWebViewFinishedLoading 0", new Exception(sb2.toString()));
            v7.o1 o1Var = this.D;
            if (o1Var != null) {
                o1Var.b1(s80.M(17, null, null));
            }
        } catch (RemoteException e10) {
            u7.k.C.f33314h.d("InspectorUi.onAdWebViewFinishedLoading 1", e10);
        }
        this.E = true;
        this.f9053d.destroy();
    }

    @Override // y7.k
    public final synchronized void t2(int i4) {
        this.f9053d.destroy();
        if (!this.E) {
            z7.z.k("Inspector closed.");
            v7.o1 o1Var = this.D;
            if (o1Var != null) {
                try {
                    o1Var.b1(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.f9055f = false;
        this.f9054e = false;
        this.C = 0L;
        this.E = false;
        this.D = null;
    }

    @Override // y7.k
    public final synchronized void zzh() {
        this.f9055f = true;
        b();
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void g1() {
    }

    @Override // y7.k
    public final void i0() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }
}
