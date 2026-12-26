package q9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f30387e;

    public b0(a0 a0Var) {
        super(a0Var, (Character) null);
        this.f30387e = new char[512];
        char[] cArr = a0Var.f30380b;
        if (cArr.length != 16) {
            throw new IllegalArgumentException();
        }
        for (int i4 = 0; i4 < 256; i4++) {
            char[] cArr2 = this.f30387e;
            cArr2[i4] = cArr[i4 >>> 4];
            cArr2[i4 | 256] = cArr[i4 & 15];
        }
    }

    @Override // q9.d0
    public final void a(StringBuilder sb2, byte[] bArr, int i4) {
        a.m(0, i4, bArr.length);
        for (int i10 = 0; i10 < i4; i10++) {
            int i11 = bArr[i10] & 255;
            char[] cArr = this.f30387e;
            sb2.append(cArr[i11]);
            sb2.append(cArr[i11 | 256]);
        }
    }
}
