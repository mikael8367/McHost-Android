package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cb0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ db0 f6844b;

    public /* synthetic */ cb0(db0 db0Var, int i4) {
        this.f6843a = i4;
        this.f6844b = db0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xo xoVar = null;
        switch (this.f6843a) {
            case 0:
                db0 db0Var = this.f6844b;
                db0Var.f7236n.s();
                ib0 ib0Var = db0Var.f7235m;
                synchronized (ib0Var) {
                    try {
                        u00 u00Var = ib0Var.f8990i;
                        if (u00Var != null) {
                            u00Var.destroy();
                            ib0Var.f8990i = null;
                        }
                        u00 u00Var2 = ib0Var.j;
                        if (u00Var2 != null) {
                            u00Var2.destroy();
                            ib0Var.j = null;
                        }
                        u00 u00Var3 = ib0Var.f8991k;
                        if (u00Var3 != null) {
                            u00Var3.destroy();
                            ib0Var.f8991k = null;
                        }
                        ListenableFuture listenableFuture = ib0Var.f8993m;
                        if (listenableFuture != null) {
                            listenableFuture.cancel(false);
                            ib0Var.f8993m = null;
                        }
                        my myVar = ib0Var.f8994n;
                        if (myVar != null) {
                            myVar.cancel(false);
                            ib0Var.f8994n = null;
                        }
                        ib0Var.f8992l = null;
                        ib0Var.f9002v.clear();
                        ib0Var.f9003w.clear();
                        ib0Var.f8983b = null;
                        ib0Var.f8984c = null;
                        ib0Var.f8985d = null;
                        ib0Var.f8986e = null;
                        ib0Var.f8989h = null;
                        ib0Var.f8995o = null;
                        ib0Var.f8996p = null;
                        ib0Var.f8997q = null;
                        ib0Var.f8999s = null;
                        ib0Var.f9000t = null;
                        ib0Var.f9001u = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                db0 db0Var2 = this.f6844b;
                mb0 mb0Var = db0Var2.f7239q;
                try {
                    ib0 ib0Var2 = db0Var2.f7235m;
                    int iQ = ib0Var2.q();
                    if (iQ == 1) {
                        to toVar = mb0Var.f10536a;
                        if (toVar != null) {
                            db0Var2.l();
                            po poVar = (po) db0Var2.f7240r.zzb();
                            Parcel parcelG1 = toVar.g1();
                            vh.e(parcelG1, poVar);
                            toVar.G1(parcelG1, 1);
                            return;
                        }
                        return;
                    }
                    if (iQ == 2) {
                        so soVar = mb0Var.f10537b;
                        if (soVar != null) {
                            db0Var2.l();
                            oo ooVar = (oo) db0Var2.f7241s.zzb();
                            Parcel parcelG2 = soVar.g1();
                            vh.e(parcelG2, ooVar);
                            soVar.G1(parcelG2, 1);
                            return;
                        }
                        return;
                    }
                    if (iQ == 3) {
                        String strG = ib0Var2.g();
                        if (strG != null) {
                            xoVar = (xo) mb0Var.f10541f.get(strG);
                        }
                        if (xoVar != null) {
                            if (ib0Var2.h() != null) {
                                db0Var2.e("Google", true);
                            }
                            xoVar.S0((ro) db0Var2.f7244v.zzb());
                            return;
                        }
                        return;
                    }
                    if (iQ == 6) {
                        bp bpVar = mb0Var.f10538c;
                        if (bpVar != null) {
                            db0Var2.l();
                            bpVar.P2((ep) db0Var2.f7242t.zzb());
                            return;
                        }
                        return;
                    }
                    if (iQ != 7) {
                        int i4 = z7.z.f37050b;
                        a8.m.c("Wrong native template id!");
                        return;
                    }
                    yq yqVar = mb0Var.f10540e;
                    if (yqVar != null) {
                        vq vqVar = (vq) db0Var2.f7243u.zzb();
                        Parcel parcelG3 = yqVar.g1();
                        vh.e(parcelG3, vqVar);
                        yqVar.G1(parcelG3, 1);
                        return;
                    }
                    return;
                } catch (RemoteException e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("RemoteException when notifyAdLoad is called", e10);
                    return;
                }
        }
    }
}
