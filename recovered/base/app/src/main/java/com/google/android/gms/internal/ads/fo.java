package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fo extends th implements go {
    public fo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage", 0);
    }

    @Override // com.google.android.gms.internal.ads.go
    public final e9.a zza() {
        return s.f0.j(z1(g1(), 1));
    }

    @Override // com.google.android.gms.internal.ads.go
    public final Uri zzb() {
        Parcel parcelZ1 = z1(g1(), 2);
        Uri uri = (Uri) vh.b(parcelZ1, Uri.CREATOR);
        parcelZ1.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final double zzc() {
        Parcel parcelZ1 = z1(g1(), 3);
        double d10 = parcelZ1.readDouble();
        parcelZ1.recycle();
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final int zzd() {
        Parcel parcelZ1 = z1(g1(), 4);
        int i4 = parcelZ1.readInt();
        parcelZ1.recycle();
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final int zze() {
        Parcel parcelZ1 = z1(g1(), 5);
        int i4 = parcelZ1.readInt();
        parcelZ1.recycle();
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final Map zzf() {
        Parcel parcelZ1 = z1(g1(), 6);
        HashMap hashMap = parcelZ1.readHashMap(vh.f13893a);
        parcelZ1.recycle();
        return hashMap;
    }
}
