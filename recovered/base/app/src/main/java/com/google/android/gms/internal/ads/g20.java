package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g20 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e20 f8159a;

    public g20(e20 e20Var) {
        this.f8159a = e20Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String zzb() {
        v7.n2 liteSdkVersion;
        v7.d1 d1Var = (v7.d1) zq0.n(this.f8159a.a()).f15753c;
        if (d1Var != null) {
            try {
                liteSdkVersion = d1Var.getLiteSdkVersion();
            } catch (RemoteException unused) {
                liteSdkVersion = null;
            }
        } else {
            liteSdkVersion = null;
        }
        if (liteSdkVersion != null) {
            return liteSdkVersion.f34151c;
        }
        return null;
    }
}
