package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g1 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20964a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f20966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20969f;

    public /* synthetic */ g1(q1 q1Var, String str, boolean z2, x0.o oVar, of.a aVar, kg.a aVar2, int i4, int i10) {
        this.C = q1Var;
        this.f20965b = str;
        this.f20967d = z2;
        this.D = oVar;
        this.E = aVar;
        this.f20966c = aVar2;
        this.f20968e = i4;
        this.f20969f = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f20964a) {
            case 0:
                ((Integer) obj2).getClass();
                p1.u((q1) this.C, this.f20965b, this.f20967d, (x0.o) this.D, (of.a) this.E, this.f20966c, (l0.o) obj, l0.p.X(this.f20968e | 1), this.f20969f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                lf.x.q0(this.f20965b, this.f20966c, this.f20967d, (Integer) this.C, (kg.c) this.D, (df.b) this.E, (l0.o) obj, l0.p.X(this.f20968e | 1), this.f20969f);
                break;
            default:
                ((Integer) obj2).getClass();
                of.l.i(this.f20965b, (x0.o) this.D, (String) this.C, this.f20966c, this.f20967d, (kg.f) this.E, (l0.o) obj, l0.p.X(this.f20968e | 1), this.f20969f);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ g1(String str, kg.a aVar, boolean z2, Integer num, kg.c cVar, df.b bVar, int i4, int i10) {
        this.f20965b = str;
        this.f20966c = aVar;
        this.f20967d = z2;
        this.C = num;
        this.D = cVar;
        this.E = bVar;
        this.f20968e = i4;
        this.f20969f = i10;
    }

    public /* synthetic */ g1(String str, x0.o oVar, String str2, kg.a aVar, boolean z2, kg.f fVar, int i4, int i10) {
        this.f20965b = str;
        this.D = oVar;
        this.C = str2;
        this.f20966c = aVar;
        this.f20967d = z2;
        this.E = fVar;
        this.f20968e = i4;
        this.f20969f = i10;
    }
}
