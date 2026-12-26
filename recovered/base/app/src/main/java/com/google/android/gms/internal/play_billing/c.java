package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends h implements d {
    public c() {
        super("com.android.vending.billing.IInAppBillingGetExternalPaymentDialogIntentCallback", 0);
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean Z(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) i.a(parcel);
        h.m0(parcel);
        p3(bundle);
        return true;
    }
}
