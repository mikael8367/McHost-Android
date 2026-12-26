package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends th implements g {
    public final int i4(int i4, String str, String str2, Bundle bundle) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(i4);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        int i10 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 10);
        int i11 = parcelT2.readInt();
        parcelT2.recycle();
        return i11;
    }

    public final Bundle j4(String str, Bundle bundle, String str2) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(9);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle2;
    }

    public final Bundle k4(String str, Bundle bundle, String str2) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(9);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 12);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle2;
    }

    public final Bundle l4(String str, String str2, String str3) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(3);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        parcelN2.writeString(str3);
        parcelN2.writeString(null);
        Parcel parcelT2 = t2(parcelN2, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle;
    }

    public final Bundle m4(int i4, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(i4);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        parcelN2.writeString(str3);
        parcelN2.writeString(null);
        int i10 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle2;
    }

    public final Bundle n4(String str, String str2, String str3) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(3);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        parcelN2.writeString(str3);
        Parcel parcelT2 = t2(parcelN2, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle;
    }

    public final Bundle o4(int i4, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(i4);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        parcelN2.writeString(str3);
        int i10 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle2;
    }

    public final Bundle p4(int i4, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(i4);
        parcelN2.writeString(str);
        parcelN2.writeString(str2);
        int i10 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeInt(1);
        bundle2.writeToParcel(parcelN2, 0);
        Parcel parcelT2 = t2(parcelN2, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) i.a(parcelT2);
        parcelT2.recycle();
        return bundle3;
    }

    public final void q4(String str, Bundle bundle, u6.e eVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(21);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(eVar);
        h4(parcelN2, 1501);
    }

    public final void r4(String str, Bundle bundle, u6.e eVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(22);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(eVar);
        h4(parcelN2, 1801);
    }

    public final void s4(String str, Bundle bundle, com.android.billingclient.api.f fVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(21);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(fVar);
        h4(parcelN2, 1601);
    }

    public final void t4(String str, Bundle bundle, com.android.billingclient.api.g gVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(18);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(gVar);
        O3(parcelN2, 1301);
    }

    public final void u4(String str, Bundle bundle, u6.e eVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(21);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(eVar);
        h4(parcelN2, 1401);
    }

    public final void v4(String str, Bundle bundle, u6.e eVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(24);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(eVar);
        h4(parcelN2, 1701);
    }

    public final void w4(String str, Bundle bundle, com.android.billingclient.api.j jVar) {
        Parcel parcelN2 = n2();
        parcelN2.writeInt(12);
        parcelN2.writeString(str);
        int i4 = i.f18006a;
        parcelN2.writeInt(1);
        bundle.writeToParcel(parcelN2, 0);
        parcelN2.writeStrongBinder(jVar);
        O3(parcelN2, 1201);
    }
}
