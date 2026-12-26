package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends kotlin.jvm.internal.n implements kg.c {
    public static final r0 C;
    public static final r0 D;
    public static final r0 E;
    public static final r0 F;
    public static final r0 G;
    public static final r0 H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r0 f24502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r0 f24503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r0 f24504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r0 f24505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r0 f24506f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24507a;

    static {
        int i4 = 1;
        f24502b = new r0(i4, 0);
        f24503c = new r0(i4, 1);
        f24504d = new r0(i4, 2);
        f24505e = new r0(i4, 3);
        f24506f = new r0(i4, 4);
        C = new r0(i4, 5);
        D = new r0(i4, 6);
        E = new r0(i4, 7);
        F = new r0(i4, 8);
        G = new r0(i4, 9);
        H = new r0(i4, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(int i4, int i10) {
        super(i4);
        this.f24507a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f24507a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                y1.s.f((y1.j) obj, 0);
                return rVar;
            case 1:
                y1.s.f((y1.j) obj, 1);
                return rVar;
            case 2:
                y1.s.f((y1.j) obj, 0);
                return rVar;
            case 3:
                y1.s.f((y1.j) obj, 0);
                return rVar;
            case 4:
                return rVar;
            case 5:
                qg.p[] pVarArr = y1.s.f36466a;
                ((y1.j) obj).d(y1.q.f36455q, rVar);
                return rVar;
            case 6:
                return rVar;
            case 7:
                return Boolean.TRUE;
            case 8:
                return rVar;
            case 9:
                qg.p[] pVarArr2 = y1.s.f36466a;
                y1.t tVar = y1.q.f36450l;
                qg.p pVar = y1.s.f36466a[5];
                tVar.a((y1.j) obj, Boolean.TRUE);
                return rVar;
            default:
                return rVar;
        }
    }
}
