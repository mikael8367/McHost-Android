package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g81 extends j81 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char[] f8213g;

    public g81(f81 f81Var) {
        super(f81Var, (Character) null);
        this.f8213g = new char[512];
        iz.l(f81Var.f7915b.length == 16);
        for (int i4 = 0; i4 < 256; i4++) {
            char[] cArr = this.f8213g;
            char[] cArr2 = f81Var.f7915b;
            cArr[i4] = cArr2[i4 >>> 4];
            cArr[i4 | 256] = cArr2[i4 & 15];
        }
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final void a(StringBuilder sb2, byte[] bArr, int i4) {
        iz.X(0, i4, bArr.length);
        for (int i10 = 0; i10 < i4; i10++) {
            int i11 = bArr[i10] & 255;
            char[] cArr = this.f8213g;
            sb2.append(cArr[i11]);
            sb2.append(cArr[i11 | 256]);
        }
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final int b(byte[] bArr, CharSequence charSequence) throws i81 {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            throw new i81(s.f0.m(length, "Invalid input length ", new StringBuilder(String.valueOf(length).length() + 21)));
        }
        int i4 = 0;
        int i10 = 0;
        while (i4 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i4);
            f81 f81Var = this.f9323a;
            bArr[i10] = (byte) ((f81Var.a(cCharAt) << 4) | f81Var.a(charSequence.charAt(i4 + 1)));
            i4 += 2;
            i10++;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final j81 c(f81 f81Var, Character ch2) {
        return new g81(f81Var);
    }
}
