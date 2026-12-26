package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ float C;
    public final /* synthetic */ x.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x4 f24105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0.a f24108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f24109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.e f24110f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(x4 x4Var, boolean z2, boolean z8, t0.a aVar, a2.b0 b0Var, kg.e eVar, float f10, x.t0 t0Var) {
        super(2);
        this.f24105a = x4Var;
        this.f24106b = z2;
        this.f24107c = z8;
        this.f24108d = aVar;
        this.f24109e = b0Var;
        this.f24110f = eVar;
        this.C = f10;
        this.D = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        long j;
        long j10;
        long j11;
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x4 x4Var = this.f24105a;
            boolean z2 = this.f24106b;
            boolean z8 = this.f24107c;
            if (z2) {
                j = !z8 ? x4Var.f24718b : x4Var.f24726k;
            } else {
                j = x4Var.f24722f;
            }
            long j12 = j;
            if (z2) {
                j10 = !z8 ? x4Var.f24719c : x4Var.f24727l;
            } else {
                j10 = x4Var.f24723g;
            }
            long j13 = j10;
            if (z2) {
                j11 = !z8 ? x4Var.f24720d : x4Var.f24728m;
            } else {
                j11 = x4Var.f24724h;
            }
            h1.c(this.f24108d, this.f24109e, j12, this.f24110f, j13, j11, this.C, this.D, oVar, 0);
        }
        return vf.r.f34459a;
    }
}
