package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class od0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ib0 f11295a;

    public od0(ib0 ib0Var) {
        this.f11295a = ib0Var;
    }

    public final void a() {
        v7.a2 a2VarR = this.f11295a.r();
        v7.b2 b2VarZzo = null;
        if (a2VarR != null) {
            try {
                b2VarZzo = a2VarR.zzo();
            } catch (RemoteException unused) {
            }
        }
        if (b2VarZzo == null) {
            return;
        }
        try {
            b2VarZzo.zze();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Unable to call onVideoEnd()", e10);
        }
    }
}
