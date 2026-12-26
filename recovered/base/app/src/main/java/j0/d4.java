package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends kotlin.jvm.internal.n implements kg.f {
    public final /* synthetic */ kg.e C;
    public final /* synthetic */ kg.e D;
    public final /* synthetic */ kg.e E;
    public final /* synthetic */ kg.e F;
    public final /* synthetic */ kg.e G;
    public final /* synthetic */ kg.e H;
    public final /* synthetic */ m6 I;
    public final /* synthetic */ d1.m0 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2.d0 f24047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w.k f24048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f24049f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(String str, boolean z2, boolean z8, g2.d0 d0Var, w.k kVar, boolean z10, kg.e eVar, kg.e eVar2, kg.e eVar3, kg.e eVar4, kg.e eVar5, kg.e eVar6, m6 m6Var, d1.m0 m0Var) {
        super(3);
        this.f24044a = str;
        this.f24045b = z2;
        this.f24046c = z8;
        this.f24047d = d0Var;
        this.f24048e = kVar;
        this.f24049f = z10;
        this.C = eVar;
        this.D = eVar2;
        this.E = eVar3;
        this.F = eVar4;
        this.G = eVar5;
        this.H = eVar6;
        this.I = m6Var;
        this.J = m0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        kg.e eVar = (kg.e) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.i(eVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            c4 c4Var = c4.f23995a;
            d1.m0 m0Var = this.J;
            boolean z2 = this.f24045b;
            boolean z8 = this.f24049f;
            w.k kVar = this.f24048e;
            m6 m6Var = this.I;
            c4Var.b(this.f24044a, eVar, z2, this.f24046c, this.f24047d, kVar, z8, this.C, this.D, this.E, this.F, this.G, this.H, m6Var, null, t0.f.b(oVar, 2108828640, new f0.d(z2, z8, kVar, m6Var, m0Var)), oVar, (iIntValue << 3) & 112);
        }
        return vf.r.f34459a;
    }
}
