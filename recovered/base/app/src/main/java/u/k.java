package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f33099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f33100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f33101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f33102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f33103f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33104a;

    static {
        int i4 = 1;
        f33099b = new k(i4, 0);
        f33100c = new k(i4, 1);
        f33101d = new k(i4, 2);
        f33102e = new k(i4, 3);
        f33103f = new k(i4, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i4, int i10) {
        super(i4);
        this.f33104a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f33104a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                ((s1.h0) obj).a();
                return rVar;
            case 1:
                return rVar;
            case 2:
                ((Number) obj).longValue();
                return rVar;
            case 3:
                y1.f fVar = y1.f.f36391c;
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36442c;
                qg.p pVar = y1.s.f36466a[1];
                tVar.a((y1.j) obj, fVar);
                return rVar;
            default:
                return new n1(((Number) obj).intValue());
        }
    }
}
