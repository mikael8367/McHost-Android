package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20934a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f20935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f20938e;

    public /* synthetic */ d1(long j, x0.o oVar, int i4, int i10) {
        this.f20935b = j;
        this.f20938e = oVar;
        this.f20936c = i4;
        this.f20937d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f20934a) {
            case 0:
                ((Integer) obj2).getClass();
                p1.z((h1.f) this.f20938e, this.f20935b, (l0.o) obj, l0.p.X(this.f20936c | 1), this.f20937d);
                break;
            default:
                ((Integer) obj2).getClass();
                of.l.h(this.f20935b, (x0.o) this.f20938e, (l0.o) obj, l0.p.X(this.f20936c | 1), this.f20937d);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ d1(h1.f fVar, long j, int i4, int i10) {
        this.f20938e = fVar;
        this.f20935b = j;
        this.f20936c = i4;
        this.f20937d = i10;
    }
}
