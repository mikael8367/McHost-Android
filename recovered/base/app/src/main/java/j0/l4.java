package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l4 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24318e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(long j, a2.b0 b0Var, kg.e eVar, int i4, int i10) {
        super(2);
        this.f24314a = 1;
        this.f24315b = j;
        this.f24316c = b0Var;
        this.f24317d = eVar;
        this.f24318e = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24314a) {
            case 0:
                ((Number) obj2).intValue();
                a2.b0 b0Var = (a2.b0) this.f24316c;
                t1.o(this.f24315b, b0Var, this.f24317d, (l0.o) obj, l0.p.X(this.f24318e | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                a2.b0 b0Var2 = (a2.b0) this.f24316c;
                u6.b(this.f24315b, b0Var2, this.f24317d, (l0.o) obj, l0.p.X(1), this.f24318e);
                break;
            default:
                ((Number) obj2).intValue();
                k0.d0 d0Var = (k0.d0) this.f24316c;
                x2.c(this.f24315b, d0Var, this.f24317d, (l0.o) obj, l0.p.X(this.f24318e | 1));
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l4(long j, Object obj, kg.e eVar, int i4, int i10) {
        super(2);
        this.f24314a = i10;
        this.f24315b = j;
        this.f24316c = obj;
        this.f24317d = eVar;
        this.f24318e = i4;
    }
}
