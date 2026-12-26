package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ g2.o C;
    public final /* synthetic */ f0.k1 D;
    public final /* synthetic */ b1.k E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2.b0 f19120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g2.u f19121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2.m f19124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f19125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(g2.b0 b0Var, g2.u uVar, boolean z2, boolean z8, g2.m mVar, z1 z1Var, g2.o oVar, f0.k1 k1Var, b1.k kVar) {
        super(1);
        this.f19120a = b0Var;
        this.f19121b = uVar;
        this.f19122c = z2;
        this.f19123d = z8;
        this.f19124e = mVar;
        this.f19125f = z1Var;
        this.C = oVar;
        this.D = k1Var;
        this.E = kVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y1.j jVar = (y1.j) obj;
        a2.g gVar = this.f19120a.f21824a;
        qg.p[] pVarArr = y1.s.f36466a;
        y1.t tVar = y1.q.f36462x;
        qg.p[] pVarArr2 = y1.s.f36466a;
        qg.p pVar = pVarArr2[14];
        tVar.a(jVar, gVar);
        g2.u uVar = this.f19121b;
        long j = uVar.f21873b;
        y1.t tVar2 = y1.q.f36463y;
        qg.p pVar2 = pVarArr2[15];
        tVar2.a(jVar, new a2.a0(j));
        vf.r rVar = vf.r.f34459a;
        boolean z2 = this.f19122c;
        if (!z2) {
            jVar.d(y1.q.f36448i, rVar);
        }
        boolean z8 = this.f19123d;
        if (z8) {
            jVar.d(y1.q.C, rVar);
        }
        z1 z1Var = this.f19125f;
        y1.s.c(jVar, new e0(z1Var, 2));
        jVar.d(y1.i.f36405h, new y1.a(null, new i0(z2, z1Var, jVar)));
        jVar.d(y1.i.f36408l, new y1.a(null, new j0(z2, z1Var, jVar, uVar)));
        g2.o oVar = this.C;
        boolean z10 = this.f19122c;
        f0.k1 k1Var = this.D;
        jVar.d(y1.i.f36404g, new y1.a(null, new k0(oVar, z10, uVar, k1Var, z1Var)));
        a0 a0Var = new a0(z1Var, this.f19124e);
        jVar.d(y1.q.f36464z, new g2.l(1));
        jVar.d(y1.i.f36409m, new y1.a(null, a0Var));
        jVar.d(y1.i.f36399b, new y1.a(null, new a0.g(7, z1Var, this.E)));
        jVar.d(y1.i.f36400c, new y1.a(null, new h0(k1Var, 1)));
        if (!a2.a0.b(j) && !z8) {
            jVar.d(y1.i.f36410n, new y1.a(null, new h0(k1Var, 2)));
            if (z2) {
                jVar.d(y1.i.f36411o, new y1.a(null, new h0(k1Var, 3)));
            }
        }
        if (z2) {
            jVar.d(y1.i.f36412p, new y1.a(null, new h0(k1Var, 0)));
        }
        return rVar;
    }
}
