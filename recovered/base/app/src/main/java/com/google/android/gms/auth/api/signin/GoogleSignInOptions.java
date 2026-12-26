package com.google.android.gms.auth.api.signin;

import a2.f;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h9.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInOptions extends a implements b, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final GoogleSignInOptions G;
    public static final Scope H;
    public static final Scope I;
    public static final Scope J;
    public static final Scope K;
    public static final f L;
    public final String C;
    public final String D;
    public final ArrayList E;
    public final String F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Account f5922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5925f;

    static {
        Scope scope = new Scope(1, "profile");
        H = new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        I = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        J = scope3;
        K = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(K)) {
            Scope scope4 = J;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        G = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(K)) {
            Scope scope5 = J;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new g(29);
        L = new f(7);
    }

    public GoogleSignInOptions(int i4, ArrayList arrayList, Account account, boolean z2, boolean z8, boolean z10, String str, String str2, HashMap map, String str3) {
        this.f5920a = i4;
        this.f5921b = arrayList;
        this.f5922c = account;
        this.f5923d = z2;
        this.f5924e = z8;
        this.f5925f = z10;
        this.C = str;
        this.D = str2;
        this.E = new ArrayList(map.values());
        this.F = str3;
    }

    public static GoogleSignInOptions e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i4 = 0; i4 < length; i4++) {
            hashSet.add(new Scope(1, jSONArray.getString(i4)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    public static HashMap f(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                r8.a aVar = (r8.a) obj;
                map.put(Integer.valueOf(aVar.f31489b), aVar);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.C;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.f5921b;
            String str2 = googleSignInOptions.C;
            Account account = googleSignInOptions.f5922c;
            if (this.E.isEmpty() && googleSignInOptions.E.isEmpty()) {
                ArrayList arrayList2 = this.f5921b;
                if (arrayList2.size() == new ArrayList(arrayList).size() && arrayList2.containsAll(new ArrayList(arrayList))) {
                    Account account2 = this.f5922c;
                    if (account2 == null) {
                        if (account != null) {
                            return false;
                        }
                    } else if (!account2.equals(account)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            return false;
                        }
                    } else if (!str.equals(str2)) {
                        return false;
                    }
                    return this.f5925f == googleSignInOptions.f5925f && this.f5923d == googleSignInOptions.f5923d && this.f5924e == googleSignInOptions.f5924e && TextUtils.equals(this.F, googleSignInOptions.F);
                }
                return false;
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f5921b;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((Scope) arrayList2.get(i4)).f5935b);
        }
        Collections.sort(arrayList);
        int iHashCode = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f5922c;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.C;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.f5925f ? 1 : 0)) * 31) + (this.f5923d ? 1 : 0)) * 31) + (this.f5924e ? 1 : 0)) * 31;
        String str2 = this.F;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f5920a);
        g1.H(parcel, 2, new ArrayList(this.f5921b));
        g1.C(parcel, 3, this.f5922c, i4);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f5923d ? 1 : 0);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f5924e ? 1 : 0);
        g1.J(parcel, 6, 4);
        parcel.writeInt(this.f5925f ? 1 : 0);
        g1.D(parcel, 7, this.C);
        g1.D(parcel, 8, this.D);
        g1.H(parcel, 9, this.E);
        g1.D(parcel, 10, this.F);
        g1.L(parcel, iK);
    }
}
