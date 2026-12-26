package s1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends p0 {
    @Override // q1.g0
    public final q1.q0 B(long j) {
        g0(j);
        w0 w0Var = this.E;
        n0.f fVarU = w0Var.E.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                j0 j0Var = ((androidx.compose.ui.node.a) objArr[i10]).T.f31873p;
                kotlin.jvm.internal.m.c(j0Var);
                j0Var.E = 3;
                i10++;
            } while (i10 < i4);
        }
        androidx.compose.ui.node.a aVar = w0Var.E;
        p0.s0(this, aVar.L.c(this, aVar.k(), j));
        return this;
    }

    @Override // q1.g0
    public final int S(int i4) {
        v vVar = this.E.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.e((w0) aVar.S.f6748d, aVar.k(), i4);
    }

    @Override // q1.g0
    public final int c(int i4) {
        v vVar = this.E.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.a((w0) aVar.S.f6748d, aVar.k(), i4);
    }

    @Override // s1.o0
    public final int h0(q1.n nVar) {
        j0 j0Var = this.E.E.T.f31873p;
        kotlin.jvm.internal.m.c(j0Var);
        g0 g0Var = j0Var.L;
        if (!j0Var.F) {
            m0 m0Var = j0Var.S;
            if (m0Var.f31861c == 2) {
                g0Var.f31824f = true;
                if (g0Var.f31820b) {
                    m0Var.f31866h = true;
                    m0Var.f31867i = true;
                }
            } else {
                g0Var.f31825g = true;
            }
        }
        t tVar = j0Var.g().f31907d0;
        if (tVar != null) {
            tVar.C = true;
        }
        j0Var.L();
        t tVar2 = j0Var.g().f31907d0;
        if (tVar2 != null) {
            tVar2.C = false;
        }
        Integer num = (Integer) g0Var.f31827i.get(nVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.J.put(nVar, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // q1.g0
    public final int m(int i4) {
        v vVar = this.E.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.b((w0) aVar.S.f6748d, aVar.k(), i4);
    }

    @Override // q1.g0
    public final int r(int i4) {
        v vVar = this.E.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.d((w0) aVar.S.f6748d, aVar.k(), i4);
    }

    @Override // s1.p0
    public final void t0() {
        j0 j0Var = this.E.E.T.f31873p;
        kotlin.jvm.internal.m.c(j0Var);
        j0Var.o0();
    }
}
