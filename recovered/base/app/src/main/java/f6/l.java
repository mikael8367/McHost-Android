package f6;

import af.t3;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import cf.pc;
import cf.sj;
import l0.a1;
import l0.n1;
import l0.o0;
import l0.w0;
import s1.h0;
import ug.c2;
import ug.e0;
import ug.p0;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends g1.b implements n1 {
    public final h1 C = xg.k.c(new c1.f(c1.f.f2954b));
    public final a1 D;
    public final w0 E;
    public final a1 F;
    public i G;
    public g1.b H;
    public kg.c I;
    public q1.j J;
    public int K;
    public boolean L;
    public final a1 M;
    public final a1 N;
    public final a1 O;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zg.d f21635f;

    public l(p6.i iVar, e6.g gVar) {
        o0 o0Var = o0.f26392e;
        this.D = l0.p.M(null, o0Var);
        this.E = l0.p.J(1.0f);
        this.F = l0.p.M(null, o0Var);
        e eVar = e.f21624a;
        this.G = eVar;
        this.I = b.f21615c;
        this.J = q1.i.f30187b;
        this.K = 1;
        this.M = l0.p.M(eVar, o0Var);
        this.N = l0.p.M(iVar, o0Var);
        this.O = l0.p.M(gVar, o0Var);
    }

    @Override // l0.n1
    public final void a() {
        zg.d dVar = this.f21635f;
        if (dVar != null) {
            e0.j(dVar, null);
        }
        this.f21635f = null;
        Object obj = this.H;
        n1 n1Var = obj instanceof n1 ? (n1) obj : null;
        if (n1Var != null) {
            n1Var.a();
        }
    }

    @Override // g1.b
    public final boolean b(float f10) {
        this.E.i(f10);
        return true;
    }

    @Override // g1.b
    public final void c(d1.m mVar) {
        this.F.setValue(mVar);
    }

    @Override // l0.n1
    public final void e() {
        zg.d dVar = this.f21635f;
        if (dVar != null) {
            e0.j(dVar, null);
        }
        this.f21635f = null;
        Object obj = this.H;
        n1 n1Var = obj instanceof n1 ? (n1) obj : null;
        if (n1Var != null) {
            n1Var.e();
        }
    }

    @Override // l0.n1
    public final void g() {
        if (this.f21635f != null) {
            return;
        }
        c2 c2VarE = e0.e();
        bh.e eVar = p0.f33590a;
        zg.d dVarB = e0.b(sj.q(c2VarE, zg.n.f37547a.f34468e));
        this.f21635f = dVarB;
        Object obj = this.H;
        ag.c cVar = null;
        n1 n1Var = obj instanceof n1 ? (n1) obj : null;
        if (n1Var != null) {
            n1Var.g();
        }
        if (!this.L) {
            e0.D(dVarB, null, null, new t3(this, cVar, 11), 3);
            return;
        }
        p6.h hVarA = p6.i.a((p6.i) this.N.getValue());
        hVarA.f29662b = ((e6.i) ((e6.g) this.O.getValue())).f20741b;
        hVarA.f29676q = null;
        hVarA.a().f29701z.getClass();
        p6.c cVar2 = t6.d.f32837a;
        k(new g(null));
    }

    @Override // g1.b
    public final long h() {
        g1.b bVar = (g1.b) this.D.getValue();
        return bVar != null ? bVar.h() : c1.f.f2955c;
    }

    @Override // g1.b
    public final void i(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        c1.f fVar = new c1.f(bVar.f());
        h1 h1Var = this.C;
        h1Var.getClass();
        h1Var.k(null, fVar);
        g1.b bVar2 = (g1.b) this.D.getValue();
        if (bVar2 != null) {
            bVar2.f(h0Var, bVar.f(), this.E.h(), (d1.m) this.F.getValue());
        }
    }

    public final g1.b j(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? pc.a(new d1.f(((BitmapDrawable) drawable).getBitmap()), this.K) : new y6.b(drawable.mutate());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    public final void k(i iVar) {
        p6.j jVar;
        g1.b bVarA;
        i iVar2 = this.G;
        i iVar3 = (i) this.I.invoke(iVar);
        this.G = iVar3;
        this.M.setValue(iVar3);
        if (!(iVar3 instanceof h)) {
            if (iVar3 instanceof f) {
                jVar = ((f) iVar3).f21626b;
            } else {
                bVarA = null;
            }
            if (bVarA == null) {
                bVarA = iVar3.a();
            }
            this.H = bVarA;
            this.D.setValue(bVarA);
            if (this.f21635f != null || iVar2.a() == iVar3.a()) {
            }
            Object objA = iVar2.a();
            n1 n1Var = objA instanceof n1 ? (n1) objA : null;
            if (n1Var != null) {
                n1Var.e();
            }
            Object objA2 = iVar3.a();
            n1 n1Var2 = objA2 instanceof n1 ? (n1) objA2 : null;
            if (n1Var2 != null) {
                n1Var2.g();
                return;
            }
            return;
        }
        jVar = ((h) iVar3).f21629b;
        s6.f fVarA = jVar.b().f29683g.a(n.f21636a, jVar);
        if (fVarA instanceof s6.b) {
            bVarA = new s(iVar2 instanceof g ? iVar2.a() : null, iVar3.a(), this.J, ((s6.b) fVarA).f32059c, ((jVar instanceof p6.o) && ((p6.o) jVar).f29725g) ? false : true);
        } else {
            bVarA = null;
        }
        if (bVarA == null) {
            bVarA = iVar3.a();
        }
        this.H = bVarA;
        this.D.setValue(bVarA);
        if (this.f21635f != null) {
        }
    }
}
