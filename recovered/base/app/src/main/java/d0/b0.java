package d0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ g2.d0 C;
    public final /* synthetic */ x0.o D;
    public final /* synthetic */ x0.o E;
    public final /* synthetic */ x0.o F;
    public final /* synthetic */ x0.o G;
    public final /* synthetic */ a0.f H;
    public final /* synthetic */ f0.k1 I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ kg.c K;
    public final /* synthetic */ g2.o L;
    public final /* synthetic */ m2.b M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f18972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f18973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f18976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2.u f18977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(z1 z1Var, a2.b0 b0Var, int i4, int i10, w1 w1Var, g2.u uVar, g2.d0 d0Var, x0.o oVar, x0.o oVar2, x0.o oVar3, x0.o oVar4, a0.f fVar, f0.k1 k1Var, boolean z2, kg.c cVar, g2.o oVar5, m2.b bVar) {
        super(2);
        this.f18972a = z1Var;
        this.f18973b = b0Var;
        this.f18974c = i4;
        this.f18975d = i10;
        this.f18976e = w1Var;
        this.f18977f = uVar;
        this.C = d0Var;
        this.D = oVar;
        this.E = oVar2;
        this.F = oVar3;
        this.G = oVar4;
        this.H = fVar;
        this.I = k1Var;
        this.J = z2;
        this.K = cVar;
        this.L = oVar5;
        this.M = bVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        x0.o e2Var;
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            z1 z1Var = this.f18972a;
            x0.o oVarI = androidx.compose.foundation.layout.c.i(x0.l.f35300a, ((m2.e) z1Var.f19274g.getValue()).f28101a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            int i4 = this.f18974c;
            int i10 = this.f18975d;
            a2.b0 b0Var = this.f18973b;
            x0.o oVarB = x0.a.b(oVarI, new t0(i4, i10, b0Var));
            g2.u uVar = this.f18977f;
            long j = uVar.f21873b;
            a0 a0Var = new a0(z1Var);
            w1 w1Var = this.f18976e;
            v.r0 r0Var = (v.r0) w1Var.f19238e.getValue();
            int i11 = a2.a0.f51c;
            int iE = (int) (j >> 32);
            long j10 = w1Var.f19237d;
            if (iE == ((int) (j10 >> 32)) && (iE = (int) (j & 4294967295L)) == ((int) (j10 & 4294967295L))) {
                iE = a2.a0.e(j);
            }
            w1Var.f19237d = j;
            g2.b0 b0VarA = d2.a(this.C, uVar.f21872a);
            int iOrdinal = r0Var.ordinal();
            int i12 = 1;
            if (iOrdinal == 0) {
                e2Var = new e2(w1Var, iE, b0VarA, a0Var);
            } else {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                e2Var = new v0(w1Var, iE, b0VarA, a0Var);
            }
            f0.y0.f(androidx.compose.foundation.relocation.a.a(x0.a.b(androidx.room.p0.e(oVarB).j(e2Var).j(this.D).j(this.E), new y1(b0Var, i12)).j(this.F).j(this.G), this.H), t0.f.b(oVar, -363167407, new z(this.I, z1Var, this.J, this.K, uVar, this.L, this.M, this.f18975d, 0)), oVar, 48);
        }
        return vf.r.f34459a;
    }
}
