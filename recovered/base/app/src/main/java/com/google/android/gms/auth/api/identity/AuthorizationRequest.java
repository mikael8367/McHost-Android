package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h9.g;
import java.util.Arrays;
import java.util.List;
import w8.z;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AuthorizationRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new g(17);
    public final String C;
    public final boolean D;
    public final Bundle E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Account f5912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5913f;

    public AuthorizationRequest(List list, String str, boolean z2, boolean z8, Account account, String str2, String str3, boolean z10, Bundle bundle) {
        boolean z11 = false;
        if (list != null && !list.isEmpty()) {
            z11 = true;
        }
        z.a("requestedScopes cannot be null or empty", z11);
        this.f5908a = list;
        this.f5909b = str;
        this.f5910c = z2;
        this.f5911d = z8;
        this.f5912e = account;
        this.f5913f = str2;
        this.C = str3;
        this.D = z10;
        this.E = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        List list = authorizationRequest.f5908a;
        List list2 = this.f5908a;
        if (list2.size() == list.size() && list2.containsAll(list)) {
            Bundle bundle = authorizationRequest.E;
            Bundle bundle2 = this.E;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (String str : bundle2.keySet()) {
                        if (!z.l(bundle2.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.f5910c == authorizationRequest.f5910c && this.D == authorizationRequest.D && this.f5911d == authorizationRequest.f5911d && z.l(this.f5909b, authorizationRequest.f5909b) && z.l(this.f5912e, authorizationRequest.f5912e) && z.l(this.f5913f, authorizationRequest.f5913f) && z.l(this.C, authorizationRequest.C)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5908a, this.f5909b, Boolean.valueOf(this.f5910c), Boolean.valueOf(this.D), Boolean.valueOf(this.f5911d), this.f5912e, this.f5913f, this.C, this.E});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.H(parcel, 1, this.f5908a);
        g1.D(parcel, 2, this.f5909b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f5910c ? 1 : 0);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f5911d ? 1 : 0);
        g1.C(parcel, 5, this.f5912e, i4);
        g1.D(parcel, 6, this.f5913f);
        g1.D(parcel, 7, this.C);
        g1.J(parcel, 8, 4);
        parcel.writeInt(this.D ? 1 : 0);
        g1.v(parcel, 9, this.E);
        g1.L(parcel, iK);
    }
}
