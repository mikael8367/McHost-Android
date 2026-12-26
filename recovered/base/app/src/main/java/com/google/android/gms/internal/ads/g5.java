package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g5 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8186c;

    public g5(String str, String str2, String str3) {
        super(str);
        this.f8185b = str2;
        this.f8186c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g5.class == obj.getClass()) {
            g5 g5Var = (g5) obj;
            if (this.f6140a.equals(g5Var.f6140a) && Objects.equals(this.f8185b, g5Var.f8185b) && Objects.equals(this.f8186c, g5Var.f8186c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f6140a.hashCode() + 527;
        String str = this.f8185b;
        return this.f8186c.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length() + 6;
        String str2 = this.f8186c;
        return a4.a.j(new StringBuilder(str2.length() + length), str, ": url=", str2);
    }
}
