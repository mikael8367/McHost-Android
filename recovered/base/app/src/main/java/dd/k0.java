package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19644b;

    public /* synthetic */ k0(Object obj, int i4) {
        this.f19643a = i4;
        this.f19644b = obj;
    }

    public static k0 a(Object obj) {
        if (obj != null) {
            return new k0(obj, 2);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19643a) {
            case 0:
                return new j0((v0) ((fd.c) this.f19644b).get());
            case 1:
                return new y0((f1) ((fd.c) this.f19644b).get());
            default:
                return this.f19644b;
        }
    }
}
