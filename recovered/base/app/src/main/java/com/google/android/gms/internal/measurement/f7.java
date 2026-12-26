package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f7 extends x8.a {
    public static final Parcelable.Creator<f7> CREATOR = new e7(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f17172c;

    public f7(int i4, String str, Intent intent) {
        this.f17170a = i4;
        this.f17171b = str;
        this.f17172c = intent;
    }

    public static f7 e(Activity activity) {
        return new f7(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f7)) {
            return false;
        }
        f7 f7Var = (f7) obj;
        return this.f17170a == f7Var.f17170a && Objects.equals(this.f17171b, f7Var.f17171b) && Objects.equals(this.f17172c, f7Var.f17172c);
    }

    public final int hashCode() {
        return this.f17170a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f17170a);
        cf.g1.D(parcel, 2, this.f17171b);
        cf.g1.C(parcel, 3, this.f17172c, i4);
        cf.g1.L(parcel, iK);
    }
}
