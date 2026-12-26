package na;

import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f28430d;

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        super(new a("base16()", charArray), (Character) null);
        this.f28430d = new char[512];
        th.i(charArray.length == 16);
        for (int i4 = 0; i4 < 256; i4++) {
            char[] cArr = this.f28430d;
            cArr[i4] = charArray[i4 >>> 4];
            cArr[i4 | 256] = charArray[i4 & 15];
        }
    }

    @Override // na.d
    public final void c(StringBuilder sb2, byte[] bArr, int i4) {
        th.o(0, i4, bArr.length);
        for (int i10 = 0; i10 < i4; i10++) {
            int i11 = bArr[i10] & 255;
            char[] cArr = this.f28430d;
            sb2.append(cArr[i11]);
            sb2.append(cArr[i11 | 256]);
        }
    }
}
