package od;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28612c;

    public c(int i4) {
        this.f28611b = new byte[256];
        this.f28612c = 0;
        if (i4 < 1 || i4 > 256) {
            throw new IllegalArgumentException();
        }
        this.f28610a = i4;
    }

    public int a() {
        return ((this.f28611b.length - this.f28610a) * 8) - this.f28612c;
    }

    public int b(int i4) {
        if (i4 <= 0 || i4 > 32 || i4 > a()) {
            throw new IllegalArgumentException(String.valueOf(i4));
        }
        int i10 = this.f28612c;
        int i11 = 0;
        byte[] bArr = this.f28611b;
        if (i10 > 0) {
            int i12 = 8 - i10;
            int iMin = Math.min(i4, i12);
            int i13 = i12 - iMin;
            int i14 = this.f28610a;
            int i15 = (((255 >> (8 - iMin)) << i13) & bArr[i14]) >> i13;
            i4 -= iMin;
            int i16 = this.f28612c + iMin;
            this.f28612c = i16;
            if (i16 == 8) {
                this.f28612c = 0;
                this.f28610a = i14 + 1;
            }
            i11 = i15;
        }
        if (i4 > 0) {
            while (i4 >= 8) {
                int i17 = i11 << 8;
                int i18 = this.f28610a;
                int i19 = i17 | (bArr[i18] & 255);
                this.f28610a = i18 + 1;
                i4 -= 8;
                i11 = i19;
            }
            if (i4 > 0) {
                int i20 = 8 - i4;
                int i21 = ((bArr[this.f28610a] & ((255 >> i20) << i20)) >> i20) | (i11 << i4);
                this.f28612c += i4;
                return i21;
            }
        }
        return i11;
    }

    public c(byte[] bArr, int i4, int i10) {
        this.f28611b = bArr;
        this.f28610a = i4;
        this.f28612c = i10;
    }

    public c(byte[] bArr) {
        this.f28611b = bArr;
    }

    public c() {
        this.f28611b = new byte[32768];
    }
}
