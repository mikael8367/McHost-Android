package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fh0 extends mv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hh0 f8008a;

    public fh0(hh0 hh0Var) {
        this.f8008a = hh0Var;
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void O2(ParcelFileDescriptor parcelFileDescriptor) {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        hh0 hh0Var = this.f8008a;
        hh0Var.f8656a.b(new ph0(autoCloseInputStream, hh0Var.f8660e));
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void b2(z7.m mVar) {
        my myVar = this.f8008a.f8656a;
        mVar.getClass();
        myVar.c(new z7.l(mVar.f37025a, mVar.f37026b));
    }

    @Override // com.google.android.gms.internal.ads.nv
    public final void o1(ParcelFileDescriptor parcelFileDescriptor, qv qvVar) {
        this.f8008a.f8656a.b(new ph0(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), qvVar));
    }
}
