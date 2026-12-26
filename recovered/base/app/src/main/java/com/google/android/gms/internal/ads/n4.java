package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n4 implements m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final iz1 f10763d;

    public n4(long j, long j10, boolean z2, iz1 iz1Var) {
        boolean z8 = true;
        if (j != -9223372036854775807L && j10 != -9223372036854775807L && j > j10) {
            z8 = false;
        }
        iz.l(z8);
        this.f10760a = j;
        this.f10761b = j10;
        this.f10762c = z2;
        this.f10763d = iz1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n4.class == obj.getClass()) {
            n4 n4Var = (n4) obj;
            if (this.f10760a == n4Var.f10760a && this.f10761b == n4Var.f10761b && this.f10762c == n4Var.f10762c && Objects.equals(this.f10763d, n4Var.f10763d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f10761b) + ((Long.hashCode(this.f10760a) + 527) * 31);
        iz1 iz1Var = this.f10763d;
        return (((iHashCode * 31) + (this.f10762c ? 1 : 0)) * 31) + (iz1Var != null ? iz1Var.hashCode() : 0);
    }

    public final String toString() {
        String string;
        long j = this.f10760a;
        Object objValueOf = j == -9223372036854775807L ? "UNSET" : Long.valueOf(j);
        long j10 = this.f10761b;
        String string2 = objValueOf.toString();
        if (j10 == -9223372036854775807L) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 12);
            sb2.append(", endTimeMs=");
            sb2.append(j10);
            string = sb2.toString();
        }
        iz1 iz1Var = this.f10763d;
        String strConcat = iz1Var == null ? "" : ", title=".concat(iz1Var.toString());
        String str = true == this.f10762c ? ", hidden" : "";
        StringBuilder sb3 = new StringBuilder(str.length() + string.length() + string2.length() + 21 + strConcat.length());
        a4.a.u(sb3, "Chapter: startTimeMs=", string2, string, str);
        sb3.append(strConcat);
        return sb3.toString();
    }
}
