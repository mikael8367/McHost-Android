package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y4 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14760d;

    public y4(String str, String str2, String str3) {
        super("COMM");
        this.f14758b = str;
        this.f14759c = str2;
        this.f14760d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y4.class == obj.getClass()) {
            y4 y4Var = (y4) obj;
            if (Objects.equals(this.f14759c, y4Var.f14759c) && Objects.equals(this.f14758b, y4Var.f14758b) && Objects.equals(this.f14760d, y4Var.f14760d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f14759c.hashCode() + ((this.f14758b.hashCode() + 527) * 31);
        String str = this.f14760d;
        return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length();
        String str2 = this.f14760d;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f14758b;
        int length3 = str3.length() + length + 11 + 14;
        String str4 = this.f14759c;
        StringBuilder sb2 = new StringBuilder(str4.length() + length3 + 7 + length2);
        a4.a.u(sb2, str, ": language=", str3, ", description=");
        return a4.a.j(sb2, str4, ", text=", str2);
    }
}
