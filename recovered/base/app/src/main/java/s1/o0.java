package s1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends q1.q0 implements q1.j0 {
    public boolean C;
    public final q1.e0 D = new q1.e0(this, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31881f;

    public static void q0(w0 w0Var) {
        g0 g0Var;
        w0 w0Var2 = w0Var.F;
        androidx.compose.ui.node.a aVar = w0Var.E;
        if (!kotlin.jvm.internal.m.a(w0Var2 != null ? w0Var2.E : null, aVar)) {
            aVar.T.f31872o.P.f();
            return;
        }
        a aVarH = aVar.T.f31872o.h();
        if (aVarH == null || (g0Var = ((k0) aVarH).P) == null) {
            return;
        }
        g0Var.f();
    }

    @Override // q1.j0
    public final q1.i0 E(int i4, int i10, Map map, kg.c cVar) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i10) == 0) {
            return new n0(i4, i10, map, cVar, this);
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.i(i4, i10, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    @Override // q1.q0
    public final int T(q1.n nVar) {
        int iH0;
        if (!l0() || (iH0 = h0(nVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long j = this.f30212e;
        int i4 = m2.i.f28111c;
        return iH0 + ((int) (j & 4294967295L));
    }

    @Override // q1.o
    public boolean V() {
        return false;
    }

    public abstract int h0(q1.n nVar);

    public abstract o0 j0();

    public abstract boolean l0();

    public abstract androidx.compose.ui.node.a n0();

    public abstract q1.i0 o0();

    public abstract long p0();

    public abstract void r0();
}
