package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ji extends uh implements v7.v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9399b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q7.d f9400a;

    public ji(q7.d dVar) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.f9400a = dVar;
    }

    @Override // v7.v0
    public final void I(String str, String str2) {
        this.f9400a.c(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        vh.f(parcel);
        I(string, string2);
        parcel2.writeNoException();
        return true;
    }
}
