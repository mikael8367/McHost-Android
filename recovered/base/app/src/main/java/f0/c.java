package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f21259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f21261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f21262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(x0.o oVar, boolean z2, p pVar, boolean z8) {
        super(2);
        this.f21259a = oVar;
        this.f21260b = z2;
        this.f21261c = pVar;
        this.f21262d = z8;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            boolean z2 = this.f21262d;
            p pVar = this.f21261c;
            boolean z8 = this.f21260b;
            y0.e(y1.l.a(this.f21259a, false, new b(pVar, z2, z8)), new a2.a(pVar, 10), z8, oVar, 0);
        }
        return vf.r.f34459a;
    }
}
