package f6;

import android.os.SystemClock;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import kb.a2;
import l0.a1;
import l0.o0;
import l0.w0;
import l0.x0;
import q1.v0;
import s1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends g1.b {
    public final g1.b C;
    public final q1.j D;
    public final int E;
    public final boolean F;
    public boolean I;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g1.b f21645f;
    public final x0 G = l0.p.K(0);
    public long H = -1;
    public final w0 J = l0.p.J(1.0f);
    public final a1 K = l0.p.M(null, o0.f26392e);

    public s(g1.b bVar, g1.b bVar2, q1.j jVar, int i4, boolean z2) {
        this.f21645f = bVar;
        this.C = bVar2;
        this.D = jVar;
        this.E = i4;
        this.F = z2;
    }

    @Override // g1.b
    public final boolean b(float f10) {
        this.J.i(f10);
        return true;
    }

    @Override // g1.b
    public final void c(d1.m mVar) {
        this.K.setValue(mVar);
    }

    @Override // g1.b
    public final long h() {
        g1.b bVar = this.f21645f;
        long jH = bVar != null ? bVar.h() : c1.f.f2954b;
        g1.b bVar2 = this.C;
        long jH2 = bVar2 != null ? bVar2.h() : c1.f.f2954b;
        long j = c1.f.f2955c;
        return (((jH > j ? 1 : (jH == j ? 0 : -1)) != 0) && (jH2 != j)) ? a2.a(Math.max(c1.f.d(jH), c1.f.d(jH2)), Math.max(c1.f.b(jH), c1.f.b(jH2))) : j;
    }

    @Override // g1.b
    public final void i(h0 h0Var) {
        boolean z2 = this.I;
        w0 w0Var = this.J;
        g1.b bVar = this.C;
        if (z2) {
            j(h0Var, bVar, w0Var.h());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.H == -1) {
            this.H = jUptimeMillis;
        }
        float f10 = (jUptimeMillis - this.H) / this.E;
        float fH = w0Var.h() * l3.m(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        float fH2 = this.F ? w0Var.h() - fH : w0Var.h();
        this.I = f10 >= 1.0f;
        j(h0Var, this.f21645f, fH2);
        j(h0Var, bVar, fH);
        if (this.I) {
            this.f21645f = null;
        } else {
            x0 x0Var = this.G;
            x0Var.i(x0Var.h() + 1);
        }
    }

    public final void j(h0 h0Var, g1.b bVar, float f10) {
        f1.b bVar2 = h0Var.f31833a;
        if (bVar == null || f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        long jF = bVar2.f();
        long jH = bVar.h();
        long j = c1.f.f2955c;
        long jK = (jH == j || c1.f.e(jH) || jF == j || c1.f.e(jF)) ? jF : v0.k(jH, this.D.a(jH, jF));
        a1 a1Var = this.K;
        if (jF == j || c1.f.e(jF)) {
            bVar.f(h0Var, jK, f10, (d1.m) a1Var.getValue());
            return;
        }
        long j10 = jK;
        float f11 = 2;
        float fD = (c1.f.d(jF) - c1.f.d(j10)) / f11;
        float fB = (c1.f.b(jF) - c1.f.b(j10)) / f11;
        ((r8.i) bVar2.f21508b.f16406b).i(fD, fB, fD, fB);
        bVar.f(h0Var, j10, f10, (d1.m) a1Var.getValue());
        float f12 = -fD;
        float f13 = -fB;
        ((r8.i) bVar2.f21508b.f16406b).i(f12, f13, f12, f13);
    }
}
