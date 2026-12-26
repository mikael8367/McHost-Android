package s1;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 extends o0 implements q1.g0 {
    public final w0 E;
    public LinkedHashMap G;
    public q1.i0 I;
    public long F = m2.i.f28110b;
    public final q1.f0 H = new q1.f0(this);
    public final LinkedHashMap J = new LinkedHashMap();

    public p0(w0 w0Var) {
        this.E = w0Var;
    }

    public static final void s0(p0 p0Var, q1.i0 i0Var) {
        vf.r rVar;
        LinkedHashMap linkedHashMap;
        if (i0Var != null) {
            p0Var.f0(cf.e1.a(i0Var.getWidth(), i0Var.getHeight()));
            rVar = vf.r.f34459a;
        } else {
            rVar = null;
        }
        if (rVar == null) {
            p0Var.f0(0L);
        }
        if (!kotlin.jvm.internal.m.a(p0Var.I, i0Var) && i0Var != null && ((((linkedHashMap = p0Var.G) != null && !linkedHashMap.isEmpty()) || !i0Var.a().isEmpty()) && !kotlin.jvm.internal.m.a(i0Var.a(), p0Var.G))) {
            j0 j0Var = p0Var.E.E.T.f31873p;
            kotlin.jvm.internal.m.c(j0Var);
            j0Var.L.f();
            LinkedHashMap linkedHashMap2 = p0Var.G;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                p0Var.G = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i0Var.a());
        }
        p0Var.I = i0Var;
    }

    @Override // q1.q0, q1.g0
    public final Object F() {
        return this.E.F();
    }

    @Override // s1.o0, q1.o
    public final boolean V() {
        return true;
    }

    @Override // m2.b
    public final float b() {
        return this.E.b();
    }

    @Override // q1.q0
    public final void c0(long j, float f10, kg.c cVar) {
        if (!m2.i.a(this.F, j)) {
            this.F = j;
            w0 w0Var = this.E;
            j0 j0Var = w0Var.E.T.f31873p;
            if (j0Var != null) {
                j0Var.l0();
            }
            o0.q0(w0Var);
        }
        if (this.f31881f) {
            return;
        }
        t0();
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.E.getFontScale();
    }

    @Override // q1.o
    public final m2.l getLayoutDirection() {
        return this.E.E.O;
    }

    @Override // s1.o0
    public final o0 j0() {
        w0 w0Var = this.E.F;
        if (w0Var != null) {
            return w0Var.C0();
        }
        return null;
    }

    @Override // s1.o0
    public final boolean l0() {
        return this.I != null;
    }

    @Override // s1.o0
    public final androidx.compose.ui.node.a n0() {
        return this.E.E;
    }

    @Override // s1.o0
    public final q1.i0 o0() {
        q1.i0 i0Var = this.I;
        if (i0Var != null) {
            return i0Var;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // s1.o0
    public final long p0() {
        return this.F;
    }

    @Override // s1.o0
    public final void r0() {
        c0(this.F, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
    }

    public void t0() {
        o0().b();
    }

    public final long u0(p0 p0Var) {
        long jA = m2.i.f28110b;
        p0 p0VarC0 = this;
        while (!p0VarC0.equals(p0Var)) {
            long j = p0VarC0.F;
            jA = cf.c1.a(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L)));
            w0 w0Var = p0VarC0.E.G;
            kotlin.jvm.internal.m.c(w0Var);
            p0VarC0 = w0Var.C0();
            kotlin.jvm.internal.m.c(p0VarC0);
        }
        return jA;
    }
}
