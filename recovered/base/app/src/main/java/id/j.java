package id;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f23857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23859e;

    public j(byte[] bArr, int i4, int i10, int i11, int i12) {
        super(i11, i12);
        if (i11 > i4 || i12 > i10) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f23857c = bArr;
        this.f23858d = i4;
        this.f23859e = i10;
    }

    @Override // id.g
    public final byte[] a() {
        byte[] bArr = this.f23857c;
        int i4 = this.f23851a;
        int i10 = this.f23852b;
        int i11 = this.f23858d;
        if (i4 == i11 && i10 == this.f23859e) {
            return bArr;
        }
        int i12 = i4 * i10;
        byte[] bArr2 = new byte[i12];
        if (i4 == i11) {
            System.arraycopy(bArr, 0, bArr2, 0, i12);
            return bArr2;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            System.arraycopy(bArr, i13, bArr2, i14 * i4, i4);
            i13 += i11;
        }
        return bArr2;
    }

    @Override // id.g
    public final byte[] b(int i4, byte[] bArr) {
        if (i4 < 0 || i4 >= this.f23852b) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i4)));
        }
        int i10 = this.f23851a;
        if (bArr == null || bArr.length < i10) {
            bArr = new byte[i10];
        }
        System.arraycopy(this.f23857c, i4 * this.f23858d, bArr, 0, i10);
        return bArr;
    }
}
