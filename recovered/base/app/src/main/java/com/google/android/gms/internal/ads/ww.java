package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ww extends uh implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14339b;

    public ww(String str, int i4) {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        this.f14338a = str;
        this.f14339b = i4;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f14338a);
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f14339b);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.gw
    public final String zze() {
        return this.f14338a;
    }

    @Override // com.google.android.gms.internal.ads.gw
    public final int zzf() {
        return this.f14339b;
    }
}
