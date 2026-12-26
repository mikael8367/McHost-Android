package v;

import android.view.KeyEvent;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends s1.n implements s1.x0, s1.l, b1.j, l1.c {
    public i1 L;
    public r0 M;
    public u.e1 N;
    public boolean O;
    public boolean P;
    public n Q;
    public w.k R;
    public final m1.d S;
    public final n T;
    public final o1 U;
    public final g1 V;
    public final l W;
    public final n0 X;
    public final z0 Y;

    public h1(i1 i1Var, r0 r0Var, u.e1 e1Var, boolean z2, boolean z8, n nVar, w.k kVar, j jVar) {
        this.L = i1Var;
        this.M = r0Var;
        this.N = e1Var;
        this.O = z2;
        this.P = z8;
        this.Q = nVar;
        this.R = kVar;
        m1.d dVar = new m1.d();
        this.S = dVar;
        n nVar2 = new n(new t.r(new n6.a(androidx.compose.foundation.gestures.a.f1125e)));
        this.T = nVar2;
        i1 i1Var2 = this.L;
        r0 r0Var2 = this.M;
        n nVar3 = nVar2;
        u.e1 e1Var2 = this.N;
        boolean z10 = this.P;
        n nVar4 = this.Q;
        o1 o1Var = new o1(i1Var2, r0Var2, e1Var2, z10, nVar4 != null ? nVar4 : nVar3, dVar);
        this.U = o1Var;
        g1 g1Var = new g1(o1Var, this.O);
        this.V = g1Var;
        l lVar = new l(this.M, this.L, this.P, jVar);
        z0(lVar);
        this.W = lVar;
        n0 n0Var = new n0(this.O);
        z0(n0Var);
        this.X = n0Var;
        r1.h hVar = m1.i.f28091a;
        z0(new m1.g(g1Var, dVar));
        z0(new b1.o());
        z0(new a0.n(lVar));
        z0(new u.i0(new u.c(this, 8)));
        z0 z0Var = new z0(o1Var, this.M, this.O, dVar, this.R);
        z0(z0Var);
        this.Y = z0Var;
    }

    @Override // l1.c
    public final boolean B(KeyEvent keyEvent) {
        long jA;
        if (!this.O) {
            return false;
        }
        if ((!l1.a.a(pj.e(keyEvent.getKeyCode()), l1.a.f26494l) && !l1.a.a(pj.e(keyEvent.getKeyCode()), l1.a.f26493k)) || androidx.datastore.preferences.protobuf.l1.m(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        r0 r0Var = this.M;
        r0 r0Var2 = r0.f33811a;
        l lVar = this.W;
        if (r0Var == r0Var2) {
            int i4 = (int) (lVar.S & 4294967295L);
            jA = d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, l1.a.a(pj.e(keyEvent.getKeyCode()), l1.a.f26493k) ? i4 : -i4);
        } else {
            int i10 = (int) (lVar.S >> 32);
            jA = d9.a.a(l1.a.a(pj.e(keyEvent.getKeyCode()), l1.a.f26493k) ? i10 : -i10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        ug.e0.D(o0(), null, null, new p0(this.U, jA, null, 1), 3);
        return true;
    }

    @Override // b1.j
    public final void T(b1.g gVar) {
        gVar.b(false);
    }

    @Override // s1.x0
    public final void b0() {
        this.T.f33775a = new t.r(new n6.a((m2.b) s1.f.p(this, t1.c1.f32534e)));
    }

    @Override // l1.c
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // x0.n
    public final void s0() {
        this.T.f33775a = new t.r(new n6.a((m2.b) s1.f.p(this, t1.c1.f32534e)));
        s1.f.y(this, new s1.f0(this, 15));
    }
}
