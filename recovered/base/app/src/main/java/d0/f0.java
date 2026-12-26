package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ f0.k1 C;
    public final /* synthetic */ zg.d D;
    public final /* synthetic */ a0.f E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f19027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g2.v f19028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2.u f19030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2.m f19031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2.o f19032f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z1 z1Var, g2.v vVar, boolean z2, g2.u uVar, g2.m mVar, g2.o oVar, f0.k1 k1Var, zg.d dVar, a0.f fVar) {
        super(1);
        this.f19027a = z1Var;
        this.f19028b = vVar;
        this.f19029c = z2;
        this.f19030d = uVar;
        this.f19031e = mVar;
        this.f19032f = oVar;
        this.C = k1Var;
        this.D = dVar;
        this.E = fVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        a2 a2VarD;
        b1.n nVar = (b1.n) obj;
        z1 z1Var = this.f19027a;
        if (z1Var.b() != nVar.a()) {
            z1Var.f19273f.setValue(Boolean.valueOf(nVar.a()));
            g2.v vVar = this.f19028b;
            if (vVar != null) {
                boolean zB = z1Var.b();
                g2.o oVar = this.f19032f;
                g2.u uVar = this.f19030d;
                if (zB && this.f19029c) {
                    z0.l(vVar, z1Var, uVar, this.f19031e, oVar);
                } else {
                    z0.i(z1Var);
                }
                if (nVar.a() && (a2VarD = z1Var.d()) != null) {
                    ug.e0.D(this.D, null, null, new af.u1(this.E, uVar, z1Var, a2VarD, oVar, null, 6), 3);
                }
            }
            if (!nVar.a()) {
                this.C.e(null);
            }
        }
        return vf.r.f34459a;
    }
}
