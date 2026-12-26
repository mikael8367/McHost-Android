package za;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import cf.g1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends n {
    public static final Parcelable.Creator<p> CREATOR = new x9.v(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37093d;

    public p(long j, String str, String str2, String str3) {
        w8.z.e(str);
        this.f37090a = str;
        this.f37091b = str2;
        this.f37092c = j;
        w8.z.e(str3);
        this.f37093d = str3;
    }

    public static p g(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
        }
        return new p(jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optString("phoneNumber"));
    }

    @Override // za.n
    public final String e() {
        return "phone";
    }

    @Override // za.n
    public final JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f37090a);
            jSONObject.putOpt("displayName", this.f37091b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f37092c));
            jSONObject.putOpt("phoneNumber", this.f37093d);
            return jSONObject;
        } catch (JSONException e10) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37090a);
        g1.D(parcel, 2, this.f37091b);
        g1.J(parcel, 3, 8);
        parcel.writeLong(this.f37092c);
        g1.D(parcel, 4, this.f37093d);
        g1.L(parcel, iK);
    }
}
