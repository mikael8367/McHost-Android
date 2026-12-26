package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements fd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fd.c f19703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fd.c f19704c;

    public /* synthetic */ w0(fd.c cVar, fd.c cVar2, int i4) {
        this.f19702a = i4;
        this.f19703b = cVar;
        this.f19704c = cVar2;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f19702a) {
            case 0:
                return new v0((k1) this.f19703b.get(), (l1) this.f19704c.get());
            default:
                return new gd.j((gd.n) this.f19703b.get(), (gd.n) this.f19704c.get());
        }
    }
}
