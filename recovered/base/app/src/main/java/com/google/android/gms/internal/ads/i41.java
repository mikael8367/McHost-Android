package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f8918d;

    public i41(int i4, String str, int i10, Boolean bool) {
        this.f8915a = i4;
        this.f8916b = str;
        this.f8917c = i10;
        this.f8918d = bool;
    }

    public final boolean equals(Object obj) {
        String str;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i41) {
            i41 i41Var = (i41) obj;
            Boolean bool2 = i41Var.f8918d;
            String str2 = i41Var.f8916b;
            if (this.f8915a == i41Var.f8915a && ((str = this.f8916b) != null ? str.equals(str2) : str2 == null) && this.f8917c == i41Var.f8917c && ((bool = this.f8918d) != null ? bool.equals(bool2) : bool2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8916b;
        int iHashCode = str == null ? 0 : str.hashCode();
        Boolean bool = this.f8918d;
        return (bool != null ? bool.hashCode() : 0) ^ ((((iHashCode ^ ((this.f8915a ^ 1000003) * 1000003)) * 1000003) ^ this.f8917c) * 1000003);
    }

    public final String toString() {
        int i4 = this.f8915a;
        int length = String.valueOf(i4).length();
        String str = this.f8916b;
        int length2 = String.valueOf(str).length();
        int i10 = this.f8917c;
        int length3 = String.valueOf(i10).length();
        Boolean bool = this.f8918d;
        StringBuilder sb2 = new StringBuilder(length + 46 + length2 + 9 + length3 + 17 + String.valueOf(bool).length() + 1);
        sb2.append("OverlayDisplayState{statusCode=");
        sb2.append(i4);
        sb2.append(", sessionToken=");
        sb2.append(str);
        sb2.append(", uiMode=");
        sb2.append(i10);
        sb2.append(", userInteracted=");
        sb2.append(bool);
        sb2.append("}");
        return sb2.toString();
    }
}
