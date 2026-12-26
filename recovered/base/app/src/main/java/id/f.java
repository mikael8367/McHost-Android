package id;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f23850c;

    public f(g gVar) {
        super(gVar.f23851a, gVar.f23852b);
        this.f23850c = gVar;
    }

    @Override // id.g
    public final byte[] a() {
        byte[] bArrA = this.f23850c.a();
        int i4 = this.f23851a * this.f23852b;
        byte[] bArr = new byte[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            bArr[i10] = (byte) (255 - (bArrA[i10] & 255));
        }
        return bArr;
    }

    @Override // id.g
    public final byte[] b(int i4, byte[] bArr) {
        byte[] bArrB = this.f23850c.b(i4, bArr);
        for (int i10 = 0; i10 < this.f23851a; i10++) {
            bArrB[i10] = (byte) (255 - (bArrB[i10] & 255));
        }
        return bArrB;
    }

    @Override // id.g
    public final boolean c() {
        return this.f23850c.c();
    }

    @Override // id.g
    public final g d() {
        return new f(this.f23850c.d());
    }
}
