package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h9.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w8.z;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new g(28);
    public final long C;
    public final String D;
    public final List E;
    public final String F;
    public final String G;
    public final HashSet H = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f5918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5919f;

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.f5914a = str;
        this.f5915b = str2;
        this.f5916c = str3;
        this.f5917d = str4;
        this.f5918e = uri;
        this.f5919f = str5;
        this.C = j;
        this.D = str6;
        this.E = arrayList;
        this.F = str7;
        this.G = str8;
    }

    public static GoogleSignInAccount e(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            hashSet.add(new Scope(1, jSONArray.getString(i4)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        z.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f5919f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.D.equals(this.D)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.E);
        hashSet.addAll(googleSignInAccount.H);
        HashSet hashSet2 = new HashSet(this.E);
        hashSet2.addAll(this.H);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int iHashCode = this.D.hashCode() + 527;
        HashSet hashSet = new HashSet(this.E);
        hashSet.addAll(this.H);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f5914a);
        g1.D(parcel, 3, this.f5915b);
        g1.D(parcel, 4, this.f5916c);
        g1.D(parcel, 5, this.f5917d);
        g1.C(parcel, 6, this.f5918e, i4);
        g1.D(parcel, 7, this.f5919f);
        g1.J(parcel, 8, 8);
        parcel.writeLong(this.C);
        g1.D(parcel, 9, this.D);
        g1.H(parcel, 10, this.E);
        g1.D(parcel, 11, this.F);
        g1.D(parcel, 12, this.G);
        g1.L(parcel, iK);
    }
}
