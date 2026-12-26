package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s4 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f12611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12613f;

    public s4(int i4, int i10, String str, String str2, String str3, boolean z2) {
        boolean z8 = true;
        if (i10 != -1 && i10 <= 0) {
            z8 = false;
        }
        iz.l(z8);
        this.f12608a = i4;
        this.f12609b = str;
        this.f12610c = str2;
        this.f12611d = str3;
        this.f12612e = z2;
        this.f12613f = i10;
    }

    @Override // com.google.android.gms.internal.ads.m7
    public final void a(h6 h6Var) {
        String str = this.f12610c;
        if (str != null) {
            h6Var.f8572y = str;
        }
        String str2 = this.f12609b;
        if (str2 != null) {
            h6Var.f8571x = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s4.class == obj.getClass()) {
            s4 s4Var = (s4) obj;
            if (this.f12608a == s4Var.f12608a && Objects.equals(this.f12609b, s4Var.f12609b) && Objects.equals(this.f12610c, s4Var.f12610c) && Objects.equals(this.f12611d, s4Var.f12611d) && this.f12612e == s4Var.f12612e && this.f12613f == s4Var.f12613f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f12609b;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.f12610c;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i4 = ((this.f12608a + 527) * 31) + iHashCode;
        String str3 = this.f12611d;
        return (((((((i4 * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f12612e ? 1 : 0)) * 31) + this.f12613f;
    }

    public final String toString() {
        String str = this.f12610c;
        int length = String.valueOf(str).length();
        String str2 = this.f12609b;
        int length2 = String.valueOf(str2).length();
        int i4 = this.f12608a;
        int length3 = String.valueOf(i4).length();
        int i10 = this.f12613f;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 28, length2, 11, length3) + 19 + String.valueOf(i10).length());
        a4.a.u(sb2, "IcyHeaders: name=\"", str, "\", genre=\"", str2);
        return x8.b.b(sb2, "\", bitrate=", i4, ", metadataInterval=", i10);
    }
}
