package t;

import gf.h2;
import l0.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.f f32357a = new n0.f(new b0[16]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f32358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f32360d;

    public d0() {
        Boolean bool = Boolean.FALSE;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f32358b = l0.p.M(bool, o0Var);
        this.f32359c = Long.MIN_VALUE;
        this.f32360d = l0.p.M(Boolean.TRUE, o0Var);
    }

    public final void a(int i4, l0.o oVar) {
        oVar.X(-318043801);
        oVar.W(-492369756);
        Object objM = oVar.M();
        ag.c cVar = null;
        if (objM == l0.k.f26310a) {
            objM = l0.p.M(null, l0.o0.f26392e);
            oVar.i0(objM);
        }
        oVar.s(false);
        l0.t0 t0Var = (l0.t0) objM;
        if (((Boolean) this.f32360d.getValue()).booleanValue() || ((Boolean) this.f32358b.getValue()).booleanValue()) {
            l0.p.h(this, new h2(t0Var, this, cVar, 11), oVar);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.s(this, i4, 13);
        }
    }
}
