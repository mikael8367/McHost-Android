package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dq0 implements l8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ th f7361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ uh f7362c;

    public /* synthetic */ dq0(uh uhVar, th thVar, int i4) {
        this.f7360a = i4;
        this.f7361b = thVar;
        this.f7362c = uhVar;
    }

    @Override // l8.a
    public final void f() {
        int i4 = this.f7360a;
        th thVar = this.f7361b;
        uh uhVar = this.f7362c;
        switch (i4) {
            case 0:
                if (((eq0) uhVar).F != null) {
                    try {
                        v7.p1 p1Var = (v7.p1) thVar;
                        p1Var.G1(p1Var.g1(), 1);
                    } catch (RemoteException e10) {
                        int i10 = z7.z.f37050b;
                        a8.m.i("#007 Could not call remote method.", e10);
                        return;
                    }
                }
                break;
            default:
                if (((fq0) uhVar).f8070d != null) {
                    try {
                        v7.m0 m0Var = (v7.m0) thVar;
                        m0Var.G1(m0Var.g1(), 1);
                    } catch (RemoteException e11) {
                        int i11 = z7.z.f37050b;
                        a8.m.i("#007 Could not call remote method.", e11);
                    }
                }
                break;
        }
    }
}
