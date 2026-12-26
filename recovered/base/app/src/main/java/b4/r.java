package b4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1980b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1981c = -1;

    public r(int i4) {
        this.f1979a = i4;
    }

    @Override // b4.q
    public final boolean c(CharSequence charSequence, int i4, int i10, z zVar) {
        int i11 = this.f1979a;
        if (i4 > i11 || i11 >= i10) {
            return i10 <= i11;
        }
        this.f1980b = i4;
        this.f1981c = i10;
        return false;
    }

    @Override // b4.q
    public final Object b() {
        return this;
    }
}
