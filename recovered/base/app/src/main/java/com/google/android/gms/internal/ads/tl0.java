package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tl0 implements v7.a, v90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v7.u f13274a;

    @Override // com.google.android.gms.internal.ads.v90
    public final synchronized void r() {
    }

    @Override // v7.a
    public final synchronized void u() {
        v7.u uVar = this.f13274a;
        if (uVar != null) {
            try {
                uVar.c();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.g("Remote Exception at onAdClicked.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final synchronized void w() {
        v7.u uVar = this.f13274a;
        if (uVar != null) {
            try {
                uVar.c();
            } catch (RemoteException e10) {
                int i4 = z7.z.f37050b;
                a8.m.g("Remote Exception at onPhysicalClick.", e10);
            }
        }
    }
}
