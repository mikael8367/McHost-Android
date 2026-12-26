package e0;

import a2.b0;
import f0.b1;
import f0.d1;
import java.util.List;
import q1.g0;
import q1.i0;
import q1.j0;
import s1.h0;
import s1.o0;
import s1.w0;
import s1.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends s1.n implements y, s1.o, s1.p {
    public h L;
    public final m M;

    public f(a2.g gVar, b0 b0Var, f2.h hVar, kg.c cVar, int i4, boolean z2, int i10, int i11, List list, kg.c cVar2, h hVar2) {
        this.L = hVar2;
        m mVar = new m(gVar, b0Var, hVar, cVar, i4, z2, i10, i11, list, cVar2, hVar2);
        z0(mVar);
        this.M = mVar;
        if (this.L == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // s1.p
    public final void D(w0 w0Var) {
        h hVar = this.L;
        if (hVar != null) {
            hVar.f20408d = j.a(hVar.f20408d, w0Var, null, 2);
            b1 b1Var = hVar.f20406b;
            long j = hVar.f20405a;
            d1 d1Var = (d1) b1Var;
            d1Var.f21281a = false;
            f0.b0 b0Var = d1Var.f21285e;
            if (b0Var != null) {
                b0Var.invoke(Long.valueOf(j));
            }
        }
    }

    @Override // s1.y
    public final int a(o0 o0Var, g0 g0Var, int i4) {
        return this.M.a(o0Var, g0Var, i4);
    }

    @Override // s1.y
    public final int c(o0 o0Var, g0 g0Var, int i4) {
        return this.M.c(o0Var, g0Var, i4);
    }

    @Override // s1.y
    public final i0 e(j0 j0Var, g0 g0Var, long j) {
        return this.M.e(j0Var, g0Var, j);
    }

    @Override // s1.y
    public final int g(o0 o0Var, g0 g0Var, int i4) {
        return this.M.g(o0Var, g0Var, i4);
    }

    @Override // s1.y
    public final int h(o0 o0Var, g0 g0Var, int i4) {
        return this.M.h(o0Var, g0Var, i4);
    }

    @Override // s1.o
    public final void i(h0 h0Var) {
        this.M.i(h0Var);
    }
}
