package z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k9.e f36820c;

    public f(int i4, int i10, k9.e eVar) {
        this.f36818a = i4;
        this.f36819b = i10;
        this.f36820c = eVar;
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "startIndex should be >= 0, but was ").toString());
        }
        if (i10 <= 0) {
            throw new IllegalArgumentException(l.c.e(i10, "size should be >0, but was ").toString());
        }
    }
}
