package za;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import cf.g1;
import com.google.android.gms.internal.p000firebaseauthapi.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends n {
    public static final Parcelable.Creator<r> CREATOR = new x9.v(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f37098d;

    public r(String str, String str2, long j, x0 x0Var) {
        w8.z.e(str);
        this.f37095a = str;
        this.f37096b = str2;
        this.f37097c = j;
        w8.z.i(x0Var, "totpInfo cannot be null.");
        this.f37098d = x0Var;
    }

    public static r g(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
        }
        long jOptLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") == null) {
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        return new r(jSONObject.optString("uid"), jSONObject.optString("displayName"), jOptLong, new x0());
    }

    @Override // za.n
    public final String e() {
        return "totp";
    }

    @Override // za.n
    public final JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f37095a);
            jSONObject.putOpt("displayName", this.f37096b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f37097c));
            jSONObject.putOpt("totpInfo", this.f37098d);
            return jSONObject;
        } catch (JSONException e10) {
            Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
            throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37095a);
        g1.D(parcel, 2, this.f37096b);
        g1.J(parcel, 3, 8);
        parcel.writeLong(this.f37097c);
        g1.C(parcel, 4, this.f37098d, i4);
        g1.L(parcel, iK);
    }
}
