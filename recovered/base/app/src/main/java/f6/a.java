package f6;

import d1.m0;
import j0.t1;
import j0.v0;
import j0.x0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21608a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f21609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21613f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(o oVar, String str, x0.o oVar2, kg.c cVar, x0.g gVar, q1.j jVar, int i4, int i10) {
        super(2);
        this.f21612e = oVar;
        this.f21613f = str;
        this.f21609b = oVar2;
        this.C = cVar;
        this.D = gVar;
        this.E = jVar;
        this.f21610c = i4;
        this.f21611d = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21608a) {
            case 0:
                ((Number) obj2).intValue();
                o oVar = (o) this.f21612e;
                String str = (String) this.f21613f;
                kg.c cVar = (kg.c) this.C;
                x0.g gVar = (x0.g) this.D;
                q1.j jVar = (q1.j) this.E;
                n.a(oVar, str, this.f21609b, cVar, gVar, jVar, (l0.o) obj, l0.p.X(this.f21610c | 1), l0.p.X(this.f21611d));
                break;
            default:
                ((Number) obj2).intValue();
                m0 m0Var = (m0) this.f21612e;
                v0 v0Var = (v0) this.f21613f;
                x0 x0Var = (x0) this.C;
                u.n nVar = (u.n) this.D;
                t0.a aVar = (t0.a) this.E;
                t1.c(this.f21609b, m0Var, v0Var, x0Var, nVar, aVar, (l0.o) obj, l0.p.X(this.f21610c | 1), this.f21611d);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(x0.o oVar, m0 m0Var, v0 v0Var, x0 x0Var, u.n nVar, t0.a aVar, int i4, int i10) {
        super(2);
        this.f21609b = oVar;
        this.f21612e = m0Var;
        this.f21613f = v0Var;
        this.C = x0Var;
        this.D = nVar;
        this.E = aVar;
        this.f21610c = i4;
        this.f21611d = i10;
    }
}
