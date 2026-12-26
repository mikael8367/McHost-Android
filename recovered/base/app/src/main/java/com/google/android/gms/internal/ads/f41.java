package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7871b;

    public f41(String str, String str2) {
        this.f7870a = str;
        this.f7871b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f41) {
            f41 f41Var = (f41) obj;
            String str = f41Var.f7871b;
            String str2 = f41Var.f7870a;
            String str3 = this.f7870a;
            if (str3 != null ? str3.equals(str2) : str2 == null) {
                String str4 = this.f7871b;
                if (str4 != null ? str4.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f7870a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f7871b;
        return (str2 != null ? str2.hashCode() : 0) ^ ((iHashCode ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str = this.f7870a;
        int length = String.valueOf(str).length();
        String str2 = this.f7871b;
        StringBuilder sb2 = new StringBuilder(length + 50 + String.valueOf(str2).length() + 1);
        a4.a.u(sb2, "OverlayDisplayDismissRequest{sessionToken=", str, ", appId=", str2);
        sb2.append("}");
        return sb2.toString();
    }
}
