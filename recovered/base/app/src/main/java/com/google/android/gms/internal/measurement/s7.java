package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s7 extends h6 implements z6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wa.b f17637a;

    public s7(wa.b bVar) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.f17637a = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.z6
    public final void D0(long j, Bundle bundle, String str, String str2) {
        this.f17637a.a(j, bundle, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(this.f17637a);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) i6.a(parcel, Bundle.CREATOR);
        long j = parcel.readLong();
        i6.d(parcel);
        D0(j, bundle, string, string2);
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.z6
    public final int zzf() {
        return System.identityHashCode(this.f17637a);
    }
}
