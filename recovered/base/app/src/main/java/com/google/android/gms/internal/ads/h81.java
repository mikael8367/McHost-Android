package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h81 extends j81 {
    public h81(f81 f81Var, Character ch2) {
        super(f81Var, ch2);
        iz.l(f81Var.f7915b.length == 64);
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final void a(StringBuilder sb2, byte[] bArr, int i4) {
        int i10 = 0;
        iz.X(0, i4, bArr.length);
        for (int i11 = i4; i11 >= 3; i11 -= 3) {
            int i12 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16) | (bArr[i10 + 2] & 255);
            char[] cArr = this.f9323a.f7915b;
            sb2.append(cArr[i12 >>> 18]);
            sb2.append(cArr[(i12 >>> 12) & 63]);
            sb2.append(cArr[(i12 >>> 6) & 63]);
            sb2.append(cArr[i12 & 63]);
            i10 += 3;
        }
        if (i10 < i4) {
            d(sb2, bArr, i10, i4 - i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final int b(byte[] bArr, CharSequence charSequence) throws i81 {
        CharSequence charSequenceE = e(charSequence);
        int length = charSequenceE.length();
        f81 f81Var = this.f9323a;
        if (!f81Var.f7921h[length % f81Var.f7918e]) {
            int length2 = charSequenceE.length();
            throw new i81(s.f0.m(length2, "Invalid input length ", new StringBuilder(String.valueOf(length2).length() + 21)));
        }
        int i4 = 0;
        int i10 = 0;
        while (i4 < charSequenceE.length()) {
            int i11 = i10 + 1;
            int iA = (f81Var.a(charSequenceE.charAt(i4 + 1)) << 12) | (f81Var.a(charSequenceE.charAt(i4)) << 18);
            bArr[i10] = (byte) (iA >>> 16);
            int i12 = i4 + 2;
            if (i12 < charSequenceE.length()) {
                int i13 = i4 + 3;
                int iA2 = iA | (f81Var.a(charSequenceE.charAt(i12)) << 6);
                int i14 = i10 + 2;
                bArr[i11] = (byte) ((iA2 >>> 8) & 255);
                if (i13 < charSequenceE.length()) {
                    i4 += 4;
                    i10 += 3;
                    bArr[i14] = (byte) ((iA2 | f81Var.a(charSequenceE.charAt(i13))) & 255);
                } else {
                    i10 = i14;
                    i4 = i13;
                }
            } else {
                i4 = i12;
                i10 = i11;
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.j81
    public final j81 c(f81 f81Var, Character ch2) {
        return new h81(f81Var, ch2);
    }

    public h81(String str, String str2) {
        this(new f81(str, str2.toCharArray()), (Character) '=');
    }
}
