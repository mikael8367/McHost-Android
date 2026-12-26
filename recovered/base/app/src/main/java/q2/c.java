package q2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.c {
    public static final c C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f30259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f30260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f30261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f30262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f30263f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30264a;

    static {
        int i4 = 1;
        f30259b = new c(i4, 0);
        f30260c = new c(i4, 1);
        f30261d = new c(i4, 2);
        f30262e = new c(i4, 3);
        f30263f = new c(i4, 4);
        C = new c(i4, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, int i10) {
        super(i4);
        this.f30264a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f30264a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                qg.p[] pVarArr = y1.s.f36466a;
                ((y1.j) obj).d(y1.q.f36456r, rVar);
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            case 2:
                break;
            case 3:
                qg.p[] pVarArr2 = y1.s.f36466a;
                ((y1.j) obj).d(y1.q.f36455q, rVar);
                break;
            case 4:
                break;
            default:
                u uVar = (u) obj;
                if (uVar.isAttachedToWindow()) {
                    uVar.m();
                }
                break;
        }
        return rVar;
    }
}
