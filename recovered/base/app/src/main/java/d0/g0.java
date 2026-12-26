package d0;

import t1.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19058a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19063f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(z1 z1Var, boolean z2, l2 l2Var, f0.k1 k1Var, g2.u uVar, g2.o oVar) {
        super(1);
        this.f19060c = z1Var;
        this.f19059b = z2;
        this.f19061d = k1Var;
        this.f19062e = uVar;
        this.f19063f = oVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        q1.r rVar;
        q1.r rVar2;
        switch (this.f19058a) {
            case 0:
                q1.r rVar3 = (q1.r) obj;
                z1 z1Var = (z1) this.f19060c;
                z1Var.f19275h = rVar3;
                a2 a2VarD = z1Var.d();
                if (a2VarD != null) {
                    a2VarD.f18968b = rVar3;
                }
                if (this.f19059b) {
                    if (((z1) this.f19060c).a() == s0.f19199b) {
                        if (((Boolean) ((z1) this.f19060c).f19278l.getValue()).booleanValue()) {
                            ((f0.k1) this.f19061d).m();
                        } else {
                            ((f0.k1) this.f19061d).j();
                        }
                        ((z1) this.f19060c).f19279m.setValue(Boolean.valueOf(f0.y0.w((f0.k1) this.f19061d, true)));
                        ((z1) this.f19060c).f19280n.setValue(Boolean.valueOf(f0.y0.w((f0.k1) this.f19061d, false)));
                        ((z1) this.f19060c).f19281o.setValue(Boolean.valueOf(a2.a0.b(((g2.u) this.f19062e).f21873b)));
                    } else if (((z1) this.f19060c).a() == s0.f19200c) {
                        ((z1) this.f19060c).f19281o.setValue(Boolean.valueOf(f0.y0.w((f0.k1) this.f19061d, true)));
                    }
                    z0.s((z1) this.f19060c, (g2.u) this.f19062e, (g2.o) this.f19063f);
                    a2 a2VarD2 = ((z1) this.f19060c).d();
                    if (a2VarD2 != null) {
                        z1 z1Var2 = (z1) this.f19060c;
                        g2.u uVar = (g2.u) this.f19062e;
                        g2.o oVar = (g2.o) this.f19063f;
                        g2.a0 a0Var = z1Var2.f19272e;
                        if (a0Var != null && z1Var2.b() && (rVar = a2VarD2.f18968b) != null && rVar.i() && (rVar2 = a2VarD2.f18969c) != null) {
                            a2.y yVar = a2VarD2.f18967a;
                            b0.d dVar = new b0.d(rVar, 2);
                            c1.d dVarY = f0.y0.y(rVar);
                            c1.d dVarY2 = rVar.y(rVar2, false);
                            if (kotlin.jvm.internal.m.a((g2.a0) a0Var.f21822a.f21876b.get(), a0Var)) {
                                g2.f fVar = a0Var.f21823b.f21892l;
                                synchronized (fVar.f21835c) {
                                    try {
                                        fVar.j = uVar;
                                        fVar.f21843l = oVar;
                                        fVar.f21842k = yVar;
                                        fVar.f21844m = dVar;
                                        fVar.f21845n = dVarY;
                                        fVar.f21846o = dVarY2;
                                        if (fVar.f21837e || fVar.f21836d) {
                                            fVar.a();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return vf.r.f34459a;
            default:
                r4.k entry = (r4.k) obj;
                kotlin.jvm.internal.m.f(entry, "entry");
                ((kotlin.jvm.internal.x) this.f19060c).f26132a = true;
                ((kotlin.jvm.internal.x) this.f19061d).f26132a = true;
                ((r4.a0) this.f19062e).n(entry, this.f19059b, (wf.k) this.f19063f);
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(kotlin.jvm.internal.x xVar, kotlin.jvm.internal.x xVar2, r4.a0 a0Var, boolean z2, wf.k kVar) {
        super(1);
        this.f19060c = xVar;
        this.f19061d = xVar2;
        this.f19062e = a0Var;
        this.f19059b = z2;
        this.f19063f = kVar;
    }
}
