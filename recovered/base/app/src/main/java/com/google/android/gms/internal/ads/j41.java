package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9275b;

    public j41(String str, String str2) {
        this.f9274a = str;
        this.f9275b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j41) {
            j41 j41Var = (j41) obj;
            String str = j41Var.f9275b;
            String str2 = j41Var.f9274a;
            String str3 = this.f9274a;
            if (str3 != null ? str3.equals(str2) : str2 == null) {
                String str4 = this.f9275b;
                if (str4 != null ? str4.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f9274a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f9275b;
        return (str2 != null ? str2.hashCode() : 0) ^ ((iHashCode ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str = this.f9274a;
        int length = String.valueOf(str).length();
        String str2 = this.f9275b;
        StringBuilder sb2 = new StringBuilder(length + 49 + String.valueOf(str2).length() + 1);
        a4.a.u(sb2, "OverlayDisplayUpdateRequest{sessionToken=", str, ", appId=", str2);
        sb2.append("}");
        return sb2.toString();
    }
}
