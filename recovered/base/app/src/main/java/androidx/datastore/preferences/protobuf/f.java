package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1290f;

    public f(byte[] bArr, int i4, int i10) {
        super(bArr);
        g.b(i4, i4 + i10, bArr.length);
        this.f1289e = i4;
        this.f1290f = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public final byte a(int i4) {
        int i10 = this.f1290f;
        if (((i10 - (i4 + 1)) | i4) >= 0) {
            return this.f1295b[this.f1289e + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(l.c.e(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Index > length: ", i4, i10, ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public final void e(int i4, byte[] bArr) {
        System.arraycopy(this.f1295b, this.f1289e, bArr, 0, i4);
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public final int f() {
        return this.f1289e;
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public final byte g(int i4) {
        return this.f1295b[this.f1289e + i4];
    }

    @Override // androidx.datastore.preferences.protobuf.g
    public final int size() {
        return this.f1290f;
    }
}
