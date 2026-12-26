package id;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23852b;

    public g(int i4, int i10) {
        this.f23851a = i4;
        this.f23852b = i10;
    }

    public abstract byte[] a();

    public abstract byte[] b(int i4, byte[] bArr);

    public boolean c() {
        return false;
    }

    public g d() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c10;
        int i4 = this.f23851a;
        byte[] bArrB = new byte[i4];
        int i10 = this.f23852b;
        StringBuilder sb2 = new StringBuilder((i4 + 1) * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            bArrB = b(i11, bArrB);
            for (int i12 = 0; i12 < i4; i12++) {
                int i13 = bArrB[i12] & 255;
                if (i13 < 64) {
                    c10 = '#';
                } else if (i13 < 128) {
                    c10 = '+';
                } else {
                    c10 = i13 < 192 ? '.' : ' ';
                }
                sb2.append(c10);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
