package i0;

import android.view.View;
import android.view.ViewGroup;
import d1.u;
import gf.m1;
import l0.t0;
import s.f0;
import t1.n0;
import u.q0;
import u.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f23542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f23543c;

    public d(boolean z2, float f10, t0 t0Var) {
        this.f23541a = z2;
        this.f23542b = f10;
        this.f23543c = t0Var;
    }

    @Override // u.q0
    public final r0 a(w.k kVar, l0.o oVar) throws Throwable {
        r0 r0Var;
        oVar.W(988743187);
        n nVar = (n) oVar.l(p.f23583a);
        oVar.W(-1524341038);
        t0 t0Var = this.f23543c;
        long jB = ((u) t0Var.getValue()).f19351a != u.f19349g ? ((u) t0Var.getValue()).f19351a : nVar.b(oVar);
        oVar.s(false);
        t0 t0VarR = l0.p.R(new u(jB), oVar);
        t0 t0VarR2 = l0.p.R(nVar.a(oVar), oVar);
        oVar.W(331259447);
        oVar.W(-1737891121);
        Object objL = oVar.l(n0.f32621f);
        while (!(objL instanceof ViewGroup)) {
            Object parent = ((View) objL).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + objL + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            objL = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objL;
        oVar.s(false);
        oVar.W(1643267293);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        boolean z2 = this.f23541a;
        float f10 = this.f23542b;
        Object obj = l0.k.f26310a;
        if (zIsInEditMode) {
            oVar.W(511388516);
            boolean zG = oVar.g(kVar) | oVar.g(this);
            Object objM = oVar.M();
            if (zG || objM == obj) {
                objM = new b(z2, f10, t0VarR, t0VarR2);
                oVar.i0(objM);
            }
            oVar.s(false);
            r0Var = (b) objM;
            oVar.s(false);
            oVar.s(false);
        } else {
            oVar.s(false);
            oVar.W(1618982084);
            boolean zG2 = oVar.g(kVar) | oVar.g(this) | oVar.g(viewGroup);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == obj) {
                Object aVar = new a(z2, f10, t0VarR, t0VarR2, viewGroup);
                oVar.i0(aVar);
                objM2 = aVar;
            }
            oVar.s(false);
            r0Var = (a) objM2;
            oVar.s(false);
        }
        l0.p.g(r0Var, kVar, new m1(kVar, r0Var, null, 8), oVar);
        oVar.s(false);
        return r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23541a == dVar.f23541a && m2.e.a(this.f23542b, dVar.f23542b) && this.f23543c.equals(dVar.f23543c);
    }

    public final int hashCode() {
        return this.f23543c.hashCode() + f0.d(this.f23542b, Boolean.hashCode(this.f23541a) * 31, 31);
    }
}
