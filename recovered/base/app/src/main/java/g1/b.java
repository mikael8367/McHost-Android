package g1;

import c1.c;
import c1.d;
import c1.f;
import com.unity3d.services.UnityAdsConstants;
import d1.g;
import d1.m;
import d1.s;
import ea.z;
import kb.a2;
import m2.l;
import r8.i;
import s1.h0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f21815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f21817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21818d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f21819e = l.f28118a;

    public boolean b(float f10) {
        return false;
    }

    public abstract void c(m mVar);

    public final void f(h0 h0Var, long j, float f10, m mVar) {
        f1.b bVar = h0Var.f31833a;
        if (this.f21818d != f10) {
            if (!b(f10)) {
                if (f10 == 1.0f) {
                    g gVar = this.f21815a;
                    if (gVar != null) {
                        gVar.q(f10);
                    }
                    this.f21816b = false;
                } else {
                    g gVarG = this.f21815a;
                    if (gVarG == null) {
                        gVarG = d1.h0.g();
                        this.f21815a = gVarG;
                    }
                    gVarG.q(f10);
                    this.f21816b = true;
                }
            }
            this.f21818d = f10;
        }
        if (!kotlin.jvm.internal.m.a(this.f21817c, mVar)) {
            c(mVar);
            this.f21817c = mVar;
        }
        l layoutDirection = h0Var.getLayoutDirection();
        if (this.f21819e != layoutDirection) {
            d(layoutDirection);
            this.f21819e = layoutDirection;
        }
        float fD = f.d(bVar.f()) - f.d(j);
        float fB = f.b(bVar.f()) - f.b(j);
        ((i) bVar.f21508b.f16406b).i(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fD, fB);
        if (f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f.d(j) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f.b(j) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (this.f21816b) {
                d dVarB = z.b(c.f2936b, a2.a(f.d(j), f.b(j)));
                s sVarH = bVar.f21508b.h();
                g gVarG2 = this.f21815a;
                if (gVarG2 == null) {
                    gVarG2 = d1.h0.g();
                    this.f21815a = gVarG2;
                }
                try {
                    sVarH.l(dVarB, gVarG2);
                    i(h0Var);
                    sVarH.q();
                } catch (Throwable th2) {
                    sVarH.q();
                    throw th2;
                }
            } else {
                i(h0Var);
            }
        }
        ((i) bVar.f21508b.f16406b).i(-0.0f, -0.0f, -fD, -fB);
    }

    public abstract long h();

    public abstract void i(h0 h0Var);

    public void d(l lVar) {
    }
}
