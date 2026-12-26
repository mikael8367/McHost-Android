package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9226b;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public iz1(String str, String str2) {
        this.f9225a = zr0.q(str);
        this.f9226b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iz1.class == obj.getClass()) {
            iz1 iz1Var = (iz1) obj;
            if (Objects.equals(this.f9225a, iz1Var.f9225a) && Objects.equals(this.f9226b, iz1Var.f9226b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9226b.hashCode() * 31;
        String str = this.f9225a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f9225a;
        int length = String.valueOf(str).length();
        String str2 = this.f9226b;
        StringBuilder sb2 = new StringBuilder(length + 10 + String.valueOf(str2).length() + 3);
        a4.a.u(sb2, "{ lang=", str, ", '", str2);
        sb2.append("' }");
        return sb2.toString();
    }
}
