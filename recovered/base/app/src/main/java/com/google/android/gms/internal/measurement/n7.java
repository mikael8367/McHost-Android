package com.google.android.gms.internal.measurement;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n7 extends h6 implements x6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x9.f2 f17482a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(j7 j7Var, x9.f2 f2Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f17482a = f2Var;
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 2) {
            return false;
        }
        zze();
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.x6
    public final void zze() {
        this.f17482a.run();
    }
}
