package t1;

import af.x2;
import android.graphics.Outline;
import android.os.Build;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m2.b f32644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32645b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Outline f32646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d1.m0 f32648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d1.i f32649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d1.g0 f32650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f32652i;
    public d1.g0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c1.e f32653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f32654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f32655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f32656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f32657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m2.l f32658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d1.h0 f32659q;

    public q1(m2.b bVar) {
        this.f32644a = bVar;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.f32646c = outline;
        long j = c1.f.f2954b;
        this.f32647d = j;
        this.f32648e = d1.h0.f19312a;
        this.f32655m = c1.c.f2936b;
        this.f32656n = j;
        this.f32658p = m2.l.f28118a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    public final void a(d1.s sVar) {
        e();
        d1.g0 g0Var = this.f32650g;
        if (g0Var != null) {
            sVar.m(g0Var);
            return;
        }
        float f10 = this.f32654l;
        if (f10 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            sVar.n(c1.c.d(this.f32655m), c1.c.e(this.f32655m), c1.c.d(this.f32655m) + c1.f.d(this.f32656n), c1.c.e(this.f32655m) + c1.f.b(this.f32656n), 1);
            return;
        }
        d1.g0 g0VarH = this.j;
        c1.e eVar = this.f32653k;
        if (g0VarH != null) {
            long j = this.f32655m;
            long j10 = this.f32656n;
            if (eVar != null && f9.f.m(eVar) && eVar.f2946a == c1.c.d(j) && eVar.f2947b == c1.c.e(j)) {
                if (eVar.f2948c == c1.f.d(j10) + c1.c.d(j)) {
                    if (eVar.f2949d != c1.f.b(j10) + c1.c.e(j) || c1.a.b(eVar.f2950e) != f10) {
                        float fD = c1.c.d(this.f32655m);
                        float fE = c1.c.e(this.f32655m);
                        float fD2 = c1.f.d(this.f32656n) + c1.c.d(this.f32655m);
                        float fB = c1.f.b(this.f32656n) + c1.c.e(this.f32655m);
                        float f11 = this.f32654l;
                        long jD = pj.d(f11, f11);
                        long jD2 = pj.d(c1.a.b(jD), c1.a.c(jD));
                        c1.e eVar2 = new c1.e(fD, fE, fD2, fB, jD2, jD2, jD2, jD2);
                        if (g0VarH == null) {
                            g0VarH = d1.h0.h();
                        } else {
                            ((d1.i) g0VarH).e();
                        }
                        ((d1.i) g0VarH).b(eVar2);
                        this.f32653k = eVar2;
                        this.j = g0VarH;
                    }
                } else {
                    float fD3 = c1.c.d(this.f32655m);
                    float fE2 = c1.c.e(this.f32655m);
                    float fD4 = c1.f.d(this.f32656n) + c1.c.d(this.f32655m);
                    float fB2 = c1.f.b(this.f32656n) + c1.c.e(this.f32655m);
                    float f12 = this.f32654l;
                    long jD3 = pj.d(f12, f12);
                    long jD4 = pj.d(c1.a.b(jD3), c1.a.c(jD3));
                    c1.e eVar3 = new c1.e(fD3, fE2, fD4, fB2, jD4, jD4, jD4, jD4);
                    if (g0VarH == null) {
                        g0VarH = d1.h0.h();
                    } else {
                        ((d1.i) g0VarH).e();
                    }
                    ((d1.i) g0VarH).b(eVar3);
                    this.f32653k = eVar3;
                    this.j = g0VarH;
                }
            } else {
                float fD5 = c1.c.d(this.f32655m);
                float fE3 = c1.c.e(this.f32655m);
                float fD6 = c1.f.d(this.f32656n) + c1.c.d(this.f32655m);
                float fB3 = c1.f.b(this.f32656n) + c1.c.e(this.f32655m);
                float f13 = this.f32654l;
                long jD5 = pj.d(f13, f13);
                long jD6 = pj.d(c1.a.b(jD5), c1.a.c(jD5));
                c1.e eVar4 = new c1.e(fD5, fE3, fD6, fB3, jD6, jD6, jD6, jD6);
                if (g0VarH == null) {
                    g0VarH = d1.h0.h();
                } else {
                    ((d1.i) g0VarH).e();
                }
                ((d1.i) g0VarH).b(eVar4);
                this.f32653k = eVar4;
                this.j = g0VarH;
            }
        } else {
            float fD7 = c1.c.d(this.f32655m);
            float fE4 = c1.c.e(this.f32655m);
            float fD8 = c1.f.d(this.f32656n) + c1.c.d(this.f32655m);
            float fB4 = c1.f.b(this.f32656n) + c1.c.e(this.f32655m);
            float f14 = this.f32654l;
            long jD7 = pj.d(f14, f14);
            long jD8 = pj.d(c1.a.b(jD7), c1.a.c(jD7));
            c1.e eVar5 = new c1.e(fD7, fE4, fD8, fB4, jD8, jD8, jD8, jD8);
            if (g0VarH == null) {
                g0VarH = d1.h0.h();
            } else {
                ((d1.i) g0VarH).e();
            }
            ((d1.i) g0VarH).b(eVar5);
            this.f32653k = eVar5;
            this.j = g0VarH;
        }
        sVar.m(g0VarH);
    }

    public final Outline b() {
        e();
        if (this.f32657o && this.f32645b) {
            return this.f32646c;
        }
        return null;
    }

    public final boolean c(long j) {
        d1.h0 h0Var;
        if (!this.f32657o || (h0Var = this.f32659q) == null) {
            return true;
        }
        float fD = c1.c.d(j);
        float fE = c1.c.e(j);
        if (h0Var instanceof d1.e0) {
            c1.d dVar = ((d1.e0) h0Var).f19300e;
            return dVar.f2942a <= fD && fD < dVar.f2944c && dVar.f2943b <= fE && fE < dVar.f2945d;
        }
        if (!(h0Var instanceof d1.f0)) {
            if (h0Var instanceof d1.d0) {
                return f0.v(((d1.d0) h0Var).f19298e, fD, fE);
            }
            throw new bb.m(false);
        }
        c1.e eVar = ((d1.f0) h0Var).f19302e;
        float f10 = eVar.f2946a;
        long j10 = eVar.f2951f;
        long j11 = eVar.f2953h;
        long j12 = eVar.f2952g;
        float f11 = eVar.f2949d;
        float f12 = eVar.f2947b;
        float f13 = eVar.f2948c;
        long j13 = eVar.f2950e;
        if (fD < f10 || fD >= f13 || fE < f12 || fE >= f11) {
            return false;
        }
        if (c1.a.b(j10) + c1.a.b(j13) <= eVar.b()) {
            if (c1.a.b(j12) + c1.a.b(j11) <= eVar.b()) {
                if (c1.a.c(j11) + c1.a.c(j13) <= eVar.a()) {
                    if (c1.a.c(j12) + c1.a.c(j10) <= eVar.a()) {
                        float fB = c1.a.b(j13) + f10;
                        float fC = c1.a.c(j13) + f12;
                        float fB2 = f13 - c1.a.b(j10);
                        float fC2 = c1.a.c(j10) + f12;
                        float fB3 = f13 - c1.a.b(j12);
                        float fC3 = f11 - c1.a.c(j12);
                        float fC4 = f11 - c1.a.c(j11);
                        float fB4 = c1.a.b(j11) + f10;
                        if (fD < fB && fE < fC) {
                            return f0.w(fD, fE, eVar.f2950e, fB, fC);
                        }
                        if (fD < fB4 && fE > fC4) {
                            return f0.w(fD, fE, eVar.f2953h, fB4, fC4);
                        }
                        if (fD > fB2 && fE < fC2) {
                            return f0.w(fD, fE, eVar.f2951f, fB2, fC2);
                        }
                        if (fD <= fB3 || fE <= fC3) {
                            return true;
                        }
                        return f0.w(fD, fE, eVar.f2952g, fB3, fC3);
                    }
                }
            }
        }
        d1.i iVarH = d1.h0.h();
        iVarH.b(eVar);
        return f0.v(iVarH, fD, fE);
    }

    public final boolean d(d1.m0 m0Var, float f10, boolean z2, float f11, m2.l lVar, m2.b bVar) {
        this.f32646c.setAlpha(f10);
        boolean zA = kotlin.jvm.internal.m.a(this.f32648e, m0Var);
        boolean z8 = !zA;
        if (!zA) {
            this.f32648e = m0Var;
            this.f32651h = true;
        }
        boolean z10 = z2 || f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (this.f32657o != z10) {
            this.f32657o = z10;
            this.f32651h = true;
        }
        if (this.f32658p != lVar) {
            this.f32658p = lVar;
            this.f32651h = true;
        }
        if (!kotlin.jvm.internal.m.a(this.f32644a, bVar)) {
            this.f32644a = bVar;
            this.f32651h = true;
        }
        return z8;
    }

    public final void e() {
        if (this.f32651h) {
            this.f32655m = c1.c.f2936b;
            long j = this.f32647d;
            this.f32656n = j;
            this.f32654l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.f32650g = null;
            this.f32651h = false;
            this.f32652i = false;
            boolean z2 = this.f32657o;
            Outline outline = this.f32646c;
            if (!z2 || c1.f.d(j) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c1.f.b(this.f32647d) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                outline.setEmpty();
                return;
            }
            this.f32645b = true;
            d1.h0 h0VarE = this.f32648e.e(this.f32647d, this.f32658p, this.f32644a);
            this.f32659q = h0VarE;
            if (h0VarE instanceof d1.e0) {
                c1.d dVar = ((d1.e0) h0VarE).f19300e;
                float f10 = dVar.f2942a;
                float f11 = dVar.f2943b;
                this.f32655m = d9.a.a(f10, f11);
                this.f32656n = kb.a2.a(dVar.d(), dVar.c());
                outline.setRect(x2.q(f10), x2.q(f11), x2.q(dVar.f2944c), x2.q(dVar.f2945d));
                return;
            }
            if (!(h0VarE instanceof d1.f0)) {
                if (h0VarE instanceof d1.d0) {
                    f(((d1.d0) h0VarE).f19298e);
                    return;
                }
                return;
            }
            c1.e eVar = ((d1.f0) h0VarE).f19302e;
            float fB = c1.a.b(eVar.f2950e);
            float f12 = eVar.f2946a;
            float f13 = eVar.f2947b;
            this.f32655m = d9.a.a(f12, f13);
            this.f32656n = kb.a2.a(eVar.b(), eVar.a());
            if (f9.f.m(eVar)) {
                this.f32646c.setRoundRect(x2.q(f12), x2.q(f13), x2.q(eVar.f2948c), x2.q(eVar.f2949d), fB);
                this.f32654l = fB;
                return;
            }
            d1.i iVarH = this.f32649f;
            if (iVarH == null) {
                iVarH = d1.h0.h();
                this.f32649f = iVarH;
            }
            iVarH.e();
            iVarH.b(eVar);
            f(iVarH);
        }
    }

    public final void f(d1.g0 g0Var) {
        int i4 = Build.VERSION.SDK_INT;
        Outline outline = this.f32646c;
        if (i4 <= 28 && !((d1.i) g0Var).f19316a.isConvex()) {
            this.f32645b = false;
            outline.setEmpty();
            this.f32652i = true;
        } else {
            if (!(g0Var instanceof d1.i)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outline.setConvexPath(((d1.i) g0Var).f19316a);
            this.f32652i = !outline.canClip();
        }
        this.f32650g = g0Var;
    }
}
