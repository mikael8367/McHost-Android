package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ew extends x8.a {
    public static final Parcelable.Creator<ew> CREATOR = new hj(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7750b;

    public ew(String str, int i4) {
        this.f7749a = str;
        this.f7750b = i4;
    }

    public static ew e(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new ew(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ew)) {
            return false;
        }
        ew ewVar = (ew) obj;
        return Objects.equals(this.f7749a, ewVar.f7749a) && Integer.valueOf(this.f7750b).equals(Integer.valueOf(ewVar.f7750b));
    }

    public final int hashCode() {
        return Objects.hash(this.f7749a, Integer.valueOf(this.f7750b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f7749a);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f7750b);
        cf.g1.L(parcel, iK);
    }
}
