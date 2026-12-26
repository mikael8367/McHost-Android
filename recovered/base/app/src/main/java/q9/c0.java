package q9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends d0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public c0(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new a0(str, charArray), (Character) '=');
        if (charArray.length != 64) {
            throw new IllegalArgumentException();
        }
    }

    @Override // q9.d0
    public final void a(StringBuilder sb2, byte[] bArr, int i4) {
        int i10 = 0;
        a.m(0, i4, bArr.length);
        for (int i11 = i4; i11 >= 3; i11 -= 3) {
            int i12 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16) | (bArr[i10 + 2] & 255);
            a0 a0Var = this.f30391a;
            char[] cArr = a0Var.f30380b;
            char[] cArr2 = a0Var.f30380b;
            sb2.append(cArr[i12 >>> 18]);
            sb2.append(cArr2[(i12 >>> 12) & 63]);
            sb2.append(cArr2[(i12 >>> 6) & 63]);
            sb2.append(cArr2[i12 & 63]);
            i10 += 3;
        }
        if (i10 < i4) {
            b(sb2, bArr, i10, i4 - i10);
        }
    }
}
