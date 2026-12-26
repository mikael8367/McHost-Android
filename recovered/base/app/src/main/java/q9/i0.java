package q9;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30409e;

    public i0(byte[] bArr, int i4, int i10) {
        super(bArr);
        j0.h(i4, i4 + i10, bArr.length);
        this.f30408d = i4;
        this.f30409e = i10;
    }

    @Override // q9.j0
    public final byte a(int i4) {
        int i10 = this.f30409e;
        if (((i10 - (i4 + 1)) | i4) >= 0) {
            return this.f30414b[this.f30408d + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(l.c.e(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index > length: ", i4, i10, ", "));
    }

    @Override // q9.j0
    public final byte b(int i4) {
        return this.f30414b[this.f30408d + i4];
    }

    @Override // q9.j0
    public final int d() {
        return this.f30408d;
    }

    @Override // q9.j0
    public final int e() {
        return this.f30409e;
    }

    @Override // q9.j0
    public final void f(int i4, byte[] bArr) {
        System.arraycopy(this.f30414b, this.f30408d, bArr, 0, i4);
    }
}
