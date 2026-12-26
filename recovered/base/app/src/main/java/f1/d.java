package f1;

import cf.e1;
import d1.g0;
import d1.m;
import d1.q;
import kb.a2;
import m2.i;
import m2.l;
import s1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface d extends m2.b {
    static void I(d dVar, d1.f fVar, long j, long j10, long j11, long j12, float f10, m mVar, int i4, int i10) {
        long j13 = (i10 & 2) != 0 ? i.f28110b : j;
        long jA = (i10 & 4) != 0 ? e1.a(fVar.f19301a.getWidth(), fVar.f19301a.getHeight()) : j10;
        dVar.v(fVar, j13, jA, (i10 & 8) != 0 ? i.f28110b : j11, (i10 & 16) != 0 ? jA : j12, (i10 & 32) != 0 ? 1.0f : f10, (i10 & 128) != 0 ? null : mVar, (i10 & 512) != 0 ? 1 : i4);
    }

    static void J(h0 h0Var, d1.f fVar, m mVar) {
        long j = c1.c.f2936b;
        b bVar = h0Var.f31833a;
        bVar.f21507a.f21505c.c(fVar, j, bVar.c(null, g.f21512a, 1.0f, mVar, 3, 1));
    }

    static long P(long j, long j10) {
        return a2.a(c1.f.d(j) - c1.c.d(j10), c1.f.b(j) - c1.c.e(j10));
    }

    static void Y(h0 h0Var, q qVar, long j, long j10, long j11, e eVar, int i4) {
        if ((i4 & 2) != 0) {
            j = c1.c.f2936b;
        }
        long j12 = j;
        h0Var.g(qVar, j12, (i4 & 4) != 0 ? P(h0Var.f31833a.f(), j12) : j10, j11, 1.0f, (i4 & 32) != 0 ? g.f21512a : eVar);
    }

    static void j(h0 h0Var, q qVar, long j, long j10, float f10, e eVar, int i4) {
        if ((i4 & 2) != 0) {
            j = c1.c.f2936b;
        }
        long j11 = j;
        if ((i4 & 4) != 0) {
            j10 = P(h0Var.f31833a.f(), j11);
        }
        h0Var.e(qVar, j11, j10, (i4 & 8) != 0 ? 1.0f : f10, (i4 & 16) != 0 ? g.f21512a : eVar);
    }

    static /* synthetic */ void m0(d dVar, g0 g0Var, q qVar, float f10, h hVar, int i4) {
        if ((i4 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        e eVar = hVar;
        if ((i4 & 8) != 0) {
            eVar = g.f21512a;
        }
        dVar.A(g0Var, qVar, f11, eVar, (i4 & 32) != 0 ? 3 : 0);
    }

    static void s(d dVar, long j, long j10, long j11, float f10, h hVar, int i4) {
        long j12 = (i4 & 2) != 0 ? c1.c.f2936b : j10;
        dVar.u(j, j12, (i4 & 4) != 0 ? P(dVar.f(), j12) : j11, (i4 & 8) != 0 ? 1.0f : f10, (i4 & 16) != 0 ? g.f21512a : hVar, (i4 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void z(d dVar, long j, float f10, long j10, int i4) {
        if ((i4 & 4) != 0) {
            j10 = dVar.e0();
        }
        dVar.U(f10, j, j10);
    }

    void A(g0 g0Var, q qVar, float f10, e eVar, int i4);

    void C(long j, long j10, long j11, float f10, int i4);

    void U(float f10, long j, long j10);

    com.google.android.gms.internal.p000firebaseauthapi.f Z();

    default long e0() {
        long jI = Z().i();
        return d9.a.a(c1.f.d(jI) / 2.0f, c1.f.b(jI) / 2.0f);
    }

    default long f() {
        return Z().i();
    }

    l getLayoutDirection();

    void u(long j, long j10, long j11, float f10, e eVar, int i4);

    void v(d1.f fVar, long j, long j10, long j11, long j12, float f10, m mVar, int i4);
}
