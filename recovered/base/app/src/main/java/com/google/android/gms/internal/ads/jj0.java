package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import android.os.RemoteException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jj0 implements bj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f9410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9411c;

    public /* synthetic */ jj0(Context context, Object obj, int i4) {
        this.f9409a = i4;
        this.f9410b = context;
        this.f9411c = obj;
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final Object a(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) {
        switch (this.f9409a) {
            case 0:
                hx hxVar = new hx(hq0Var, (qt) yi0Var.f14877b, p7.a.APP_OPEN_AD);
                zq0 zq0Var = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                oa0 oa0Var = new oa0(28, hxVar, null);
                r9 r9Var = new r9(hq0Var.f8730a0, 1);
                t20 t20Var = (t20) this.f9411c;
                q20 q20Var = t20Var.f13042c;
                t20 t20Var2 = t20Var.f13043d;
                r20 r20Var = new r20(q20Var, t20Var2, zq0Var, oa0Var, r9Var);
                mt1 mt1Var = r20Var.f12260x0;
                hxVar.f8824e = (s70) mt1Var.zzb();
                ((sj0) yi0Var.f14878c).j4(new yk0((i70) r20Var.B0.zzb(), (u90) r20Var.D0.zzb(), (s70) mt1Var.zzb(), (y70) r20Var.A0.zzb(), (a80) r20Var.E0.zzb(), (z80) t20Var2.S.zzb(), (i80) r20Var.F0.zzb(), (ca0) r20Var.G0.zzb(), (w80) r20Var.H0.zzb(), (q70) r20Var.J0.zzb()));
                return r20Var.T();
            case 1:
                hx hxVar2 = new hx(hq0Var, (qt) yi0Var.f14877b, p7.a.INTERSTITIAL);
                zq0 zq0Var2 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                oa0 oa0Var2 = new oa0(28, hxVar2, null);
                y20 y20Var = (y20) this.f9411c;
                q20 q20Var2 = y20Var.f14722b;
                y20 y20Var2 = y20Var.f14723c;
                x20 x20Var = new x20(q20Var2, y20Var2, zq0Var2, oa0Var2);
                mt1 mt1Var2 = x20Var.f14401w0;
                hxVar2.f8824e = (s70) mt1Var2.zzb();
                ((sj0) yi0Var.f14878c).j4(new yk0((i70) x20Var.A0.zzb(), (u90) x20Var.D0.zzb(), (s70) mt1Var2.zzb(), (y70) x20Var.f14404z0.zzb(), (a80) x20Var.E0.zzb(), (z80) y20Var2.S.zzb(), (i80) x20Var.G0.zzb(), (ca0) x20Var.H0.zzb(), (w80) x20Var.I0.zzb(), (q70) x20Var.K0.zzb()));
                return x20Var.T();
            default:
                hx hxVar3 = new hx(hq0Var, (qt) yi0Var.f14877b, p7.a.REWARDED);
                zq0 zq0Var3 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                rd0 rd0Var = new rd0(hxVar3, null, 0);
                b30 b30Var = (b30) this.f9411c;
                q20 q20Var3 = b30Var.f6424c;
                b30 b30Var2 = b30Var.f6426d;
                a30 a30Var = new a30(q20Var3, b30Var2, zq0Var3, rd0Var);
                mt1 mt1Var3 = a30Var.f6125w0;
                hxVar3.f8824e = (s70) mt1Var3.zzb();
                ((sj0) yi0Var.f14878c).j4(new xk0((i70) a30Var.A0.zzb(), (u90) a30Var.C0.zzb(), (s70) mt1Var3.zzb(), (y70) a30Var.f6128z0.zzb(), (a80) a30Var.D0.zzb(), (q70) a30Var.J0.zzb(), (z80) b30Var2.W.zzb(), (ca0) a30Var.G0.zzb(), (i80) a30Var.F0.zzb(), (y90) a30Var.L0.zzb(), (w80) a30Var.H0.zzb()));
                return a30Var.T();
        }
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final void b(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws uq0 {
        switch (this.f9409a) {
            case 0:
                try {
                    qt qtVar = (qt) yi0Var.f14877b;
                    qtVar.K2(hq0Var.Z);
                    qtVar.s3(hq0Var.U, hq0Var.f8768v.toString(), ((rq0) nq0Var.f10970a.f8039b).f12490d, new e9.b(this.f9410b), new ij0(yi0Var), (ps) yi0Var.f14878c);
                    return;
                } catch (RemoteException e10) {
                    z7.z.l("Remote exception loading an app open RTB ad", e10);
                    throw new uq0(e10);
                }
            case 1:
                try {
                    qt qtVar2 = (qt) yi0Var.f14877b;
                    qtVar2.K2(hq0Var.Z);
                    qtVar2.o2(hq0Var.U, hq0Var.f8768v.toString(), ((rq0) nq0Var.f10970a.f8039b).f12490d, new e9.b(this.f9410b), new wj0(this, yi0Var), (ps) yi0Var.f14878c);
                    return;
                } catch (RemoteException e11) {
                    z7.z.l("Remote exception loading a interstitial RTB ad", e11);
                    throw new uq0(e11);
                }
            default:
                try {
                    Object obj = yi0Var.f14877b;
                    IInterface iInterface = yi0Var.f14878c;
                    qt qtVar3 = (qt) obj;
                    String str = hq0Var.Z;
                    JSONObject jSONObject = hq0Var.f8768v;
                    qtVar3.K2(str);
                    rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
                    int i4 = rq0Var.f12501p.f12355b;
                    Context context = this.f9410b;
                    if (i4 == 3) {
                        qtVar3.i1(hq0Var.U, jSONObject.toString(), rq0Var.f12490d, new e9.b(context), new qk0(this, yi0Var), (ps) iInterface);
                    } else {
                        qtVar3.t3(hq0Var.U, jSONObject.toString(), rq0Var.f12490d, new e9.b(context), new qk0(this, yi0Var), (ps) iInterface);
                    }
                    return;
                } catch (RemoteException e12) {
                    z7.z.l("Remote exception loading a rewarded RTB ad", e12);
                    return;
                }
        }
    }
}
