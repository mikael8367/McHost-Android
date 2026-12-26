package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yu extends uh implements qx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k8.a f15389a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu(zu zuVar, k8.a aVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
        this.f15389a = aVar;
    }

    @Override // com.google.android.gms.internal.ads.qx
    public final void B3(String str, Bundle bundle, String str2) {
        this.f15389a.b(new r8.i(new b4.s(str)));
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            parcel.readString();
            parcel.readString();
            vh.f(parcel);
        } else if (i4 == 2) {
            String string = parcel.readString();
            vh.f(parcel);
            zza(string);
        } else {
            if (i4 != 3) {
                return false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
            vh.f(parcel);
            B3(string2, bundle, string3);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.qx
    public final void zza(String str) {
        this.f15389a.a(str);
    }
}
