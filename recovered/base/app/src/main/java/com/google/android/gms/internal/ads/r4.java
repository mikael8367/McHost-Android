package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r4 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f12305h;

    public r4(int i4, String str, String str2, int i10, int i11, int i12, int i13, byte[] bArr) {
        this.f12298a = i4;
        this.f12299b = str;
        this.f12300c = str2;
        this.f12301d = i10;
        this.f12302e = i11;
        this.f12303f = i12;
        this.f12304g = i13;
        this.f12305h = bArr;
    }

    public static r4 b(bn0 bn0Var) {
        int iB = bn0Var.b();
        String strH = ea.h(bn0Var.k(bn0Var.b(), StandardCharsets.US_ASCII));
        String strK = bn0Var.k(bn0Var.b(), StandardCharsets.UTF_8);
        int iB2 = bn0Var.b();
        int iB3 = bn0Var.b();
        int iB4 = bn0Var.b();
        int iB5 = bn0Var.b();
        int iB6 = bn0Var.b();
        byte[] bArr = new byte[iB6];
        bn0Var.H(bArr, 0, iB6);
        return new r4(iB, strH, strK, iB2, iB3, iB4, iB5, bArr);
    }

    @Override // com.google.android.gms.internal.ads.m7
    public final void a(h6 h6Var) {
        h6Var.a(this.f12298a, this.f12305h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r4.class == obj.getClass()) {
            r4 r4Var = (r4) obj;
            if (this.f12298a == r4Var.f12298a && this.f12299b.equals(r4Var.f12299b) && this.f12300c.equals(r4Var.f12300c) && this.f12301d == r4Var.f12301d && this.f12302e == r4Var.f12302e && this.f12303f == r4Var.f12303f && this.f12304g == r4Var.f12304g && Arrays.equals(this.f12305h, r4Var.f12305h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12305h) + ((((((((((this.f12300c.hashCode() + ((this.f12299b.hashCode() + ((this.f12298a + 527) * 31)) * 31)) * 31) + this.f12301d) * 31) + this.f12302e) * 31) + this.f12303f) * 31) + this.f12304g) * 31);
    }

    public final String toString() {
        String str = this.f12299b;
        int length = String.valueOf(str).length() + 32;
        String str2 = this.f12300c;
        return s.f0.q(new StringBuilder(str2.length() + length), "Picture: mimeType=", str, ", description=", str2);
    }
}
