package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vn extends uh implements go {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f13943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f13944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f13945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f13948f;

    public vn(Drawable drawable, Uri uri, double d10, int i4, int i10, HashMap map) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        this.f13943a = drawable;
        this.f13944b = uri;
        this.f13945c = d10;
        this.f13946d = i4;
        this.f13947e = i10;
        this.f13948f = map;
    }

    public static go i4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof go ? (go) iInterfaceQueryLocalInterface : new fo(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 1:
                e9.a aVarZza = zza();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZza);
                return true;
            case 2:
                parcel2.writeNoException();
                vh.d(parcel2, this.f13944b);
                return true;
            case 3:
                parcel2.writeNoException();
                parcel2.writeDouble(this.f13945c);
                return true;
            case 4:
                parcel2.writeNoException();
                parcel2.writeInt(this.f13946d);
                return true;
            case 5:
                parcel2.writeNoException();
                parcel2.writeInt(this.f13947e);
                return true;
            case 6:
                parcel2.writeNoException();
                parcel2.writeMap(this.f13948f);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.go
    public final e9.a zza() {
        return new e9.b(this.f13943a);
    }

    @Override // com.google.android.gms.internal.ads.go
    public final Uri zzb() {
        return this.f13944b;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final double zzc() {
        return this.f13945c;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final int zzd() {
        return this.f13946d;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final int zze() {
        return this.f13947e;
    }

    @Override // com.google.android.gms.internal.ads.go
    public final Map zzf() {
        return this.f13948f;
    }
}
