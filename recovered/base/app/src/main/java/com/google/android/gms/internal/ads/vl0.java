package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vl0 implements n70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rl0 f13915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yq f13916b;

    public /* synthetic */ vl0(rl0 rl0Var, yq yqVar) {
        this.f13915a = rl0Var;
        this.f13916b = yqVar;
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        this.f13915a.m(z1Var);
        yq yqVar = this.f13916b;
        if (yqVar != null) {
            try {
                Parcel parcelG1 = yqVar.g1();
                vh.c(parcelG1, z1Var);
                yqVar.G1(parcelG1, 3);
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
        if (yqVar != null) {
            try {
                int i4 = z1Var.f34185a;
                Parcel parcelG2 = yqVar.g1();
                parcelG2.writeInt(i4);
                yqVar.G1(parcelG2, 2);
            } catch (RemoteException e11) {
                a8.m.i("#007 Could not call remote method.", e11);
            }
        }
    }
}
