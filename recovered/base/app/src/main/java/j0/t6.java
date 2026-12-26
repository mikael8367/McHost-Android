package j0;

import cf.pc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m6 f24594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w.k f24597d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(m6 m6Var, boolean z2, boolean z8, w.k kVar) {
        super(3);
        this.f24594a = m6Var;
        this.f24595b = z2;
        this.f24596c = z8;
        this.f24597d = kVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j;
        l0.o oVar = (l0.o) obj2;
        ((Number) obj3).intValue();
        oVar.W(-502832279);
        oVar.W(1167161306);
        l0.t0 t0VarE = pc.e(this.f24597d, oVar, 0);
        m6 m6Var = this.f24594a;
        if (!this.f24595b) {
            j = m6Var.f24393z;
        } else if (this.f24596c) {
            j = m6Var.A;
        } else {
            j = ((Boolean) t0VarE.getValue()).booleanValue() ? m6Var.f24391x : m6Var.f24392y;
        }
        l0.t0 t0VarR = l0.p.R(new d1.u(j), oVar);
        oVar.s(false);
        long j10 = ((d1.u) t0VarR.getValue()).f19351a;
        oVar.s(false);
        return new d1.u(j10);
    }
}
