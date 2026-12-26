package com.google.android.gms.internal.p000firebaseauthapi;

import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16439b;

    public g0(String str, String str2) {
        this.f16438a = str;
        this.f16439b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            String str = g0Var.f16439b;
            String str2 = g0Var.f16438a;
            String str3 = this.f16438a;
            if (str3 != null ? str3.equals(str2) : str2 == null) {
                String str4 = this.f16439b;
                if (str4 != null ? str4.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f16438a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f16439b;
        return (str2 != null ? str2.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return c.j("RecaptchaEnforcementState{provider=", this.f16438a, ", enforcementState=", this.f16439b, "}");
    }
}
