package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lq extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ my f10300a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(mq mqVar, my myVar) {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
        this.f10300a = myVar;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) vh.b(parcel, ParcelFileDescriptor.CREATOR);
        vh.f(parcel);
        this.f10300a.b(parcelFileDescriptor);
        return true;
    }
}
