package ab;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import cf.g1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends x8.a implements za.t {
    public static final Parcelable.Creator<z> CREATOR = new b(1);
    public String C;
    public boolean D;
    public String E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f392f;

    public z(String str, String str2, String str3, String str4, String str5, String str6, boolean z2, String str7) {
        this.f387a = str;
        this.f388b = str2;
        this.f392f = str3;
        this.C = str4;
        this.f389c = str5;
        this.f390d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f391e = Uri.parse(str6);
        }
        this.D = z2;
        this.E = str7;
    }

    public static z e(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new z(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e10) {
            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
            throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
        }
    }

    @Override // za.t
    public final String d() {
        return this.f388b;
    }

    public final String f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f387a);
            jSONObject.putOpt("providerId", this.f388b);
            jSONObject.putOpt("displayName", this.f389c);
            jSONObject.putOpt("photoUrl", this.f390d);
            jSONObject.putOpt("email", this.f392f);
            jSONObject.putOpt("phoneNumber", this.C);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.D));
            jSONObject.putOpt("rawUserInfo", this.E);
            return jSONObject.toString();
        } catch (JSONException e10) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f387a);
        g1.D(parcel, 2, this.f388b);
        g1.D(parcel, 3, this.f389c);
        g1.D(parcel, 4, this.f390d);
        g1.D(parcel, 5, this.f392f);
        g1.D(parcel, 6, this.C);
        boolean z2 = this.D;
        g1.J(parcel, 7, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g1.D(parcel, 8, this.E);
        g1.L(parcel, iK);
    }
}
