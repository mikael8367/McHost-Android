package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class em extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u7.d f7670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7672c;

    public em(u7.d dVar, String str, String str2) {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
        this.f7670a = dVar;
        this.f7671b = str;
        this.f7672c = str2;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f7671b);
            return true;
        }
        if (i4 == 2) {
            parcel2.writeNoException();
            parcel2.writeString(this.f7672c);
            return true;
        }
        u7.d dVar = this.f7670a;
        if (i4 == 3) {
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            if (aVarZ1 != null) {
                dVar.l((View) e9.b.G1(aVarZ1));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 4) {
            dVar.zzb();
            parcel2.writeNoException();
            return true;
        }
        if (i4 != 5) {
            return false;
        }
        dVar.mo45zzc();
        parcel2.writeNoException();
        return true;
    }
}
