package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gh0 extends mv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final my f8294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qv f8295b;

    public gh0(my myVar, qv qvVar) {
        this.f8294a = myVar;
        this.f8295b = qvVar;
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void O2(ParcelFileDescriptor parcelFileDescriptor) {
        this.f8294a.b(new ph0(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f8295b));
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void b2(z7.m mVar) {
        mVar.getClass();
        this.f8294a.c(new z7.l(mVar.f37025a, mVar.f37026b));
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void o1(ParcelFileDescriptor parcelFileDescriptor, qv qvVar) {
        this.f8294a.b(new ph0(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), qvVar));
    }
}
