package b1;

import cf.e1;
import cf.g1;
import com.google.android.gms.internal.ads.c10;
import com.google.protobuf.CodedOutputStream;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.c0;
import s1.b1;
import s1.i1;
import s1.w0;
import s1.x0;
import t1.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends x0.n implements s1.l, x0, r1.e {
    public boolean J;
    public boolean K;
    public n L = n.f1844c;

    public final n A0() {
        n nVar;
        androidx.compose.ui.node.a aVar;
        b1 b1Var;
        d focusOwner;
        w0 w0Var = this.f35301a.D;
        p pVar = (w0Var == null || (aVar = w0Var.E) == null || (b1Var = aVar.E) == null || (focusOwner = ((s) b1Var).getFocusOwner()) == null) ? null : ((f) focusOwner).f1820c;
        return (pVar == null || (nVar = (n) ((LinkedHashMap) pVar.f1847b).get(this)) == null) ? this.L : nVar;
    }

    public final void B0() {
        int iOrdinal = A0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            c0 c0Var = new c0();
            s1.f.y(this, new a0.g(2, c0Var, this));
            Object obj = c0Var.f26126a;
            if (obj == null) {
                kotlin.jvm.internal.m.l("focusProperties");
                throw null;
            }
            if (((g) obj).a()) {
                return;
            }
            ((f) ((s) s1.f.C(this)).getFocusOwner()).a(true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void C0() {
        c10 c10Var;
        ?? F = this.f35301a;
        ?? fVar = 0;
        while (true) {
            int i4 = 0;
            if (F == 0) {
                break;
            }
            if (F instanceof c) {
                e1.x((c) F);
            } else if ((F.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 && (F instanceof s1.n)) {
                x0.n nVar = ((s1.n) F).K;
                F = F;
                fVar = fVar;
                while (nVar != null) {
                    if ((nVar.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i4++;
                        fVar = fVar;
                        if (i4 == 1) {
                            F = nVar;
                        } else {
                            if (fVar == 0) {
                                fVar = new n0.f(new x0.n[16]);
                            }
                            if (F != 0) {
                                fVar.b(F);
                                F = 0;
                            }
                            fVar.b(nVar);
                        }
                    }
                    nVar = nVar.f35306f;
                    F = F;
                    fVar = fVar;
                }
                if (i4 == 1) {
                }
            }
            F = s1.f.f(fVar);
        }
        x0.n nVar2 = this.f35301a;
        if (!nVar2.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        x0.n nVar3 = nVar2.f35305e;
        androidx.compose.ui.node.a aVarA = s1.f.A(this);
        while (aVarA != null) {
            if ((((x0.n) aVarA.S.f6750f).f35304d & 5120) != 0) {
                while (nVar3 != null) {
                    int i10 = nVar3.f35303c;
                    if ((i10 & 5120) != 0 && (i10 & 1024) == 0 && nVar3.I) {
                        ?? F2 = nVar3;
                        ?? fVar2 = 0;
                        while (F2 != 0) {
                            if (F2 instanceof c) {
                                e1.x((c) F2);
                            } else if ((F2.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 && (F2 instanceof s1.n)) {
                                x0.n nVar4 = ((s1.n) F2).K;
                                int i11 = 0;
                                F2 = F2;
                                fVar2 = fVar2;
                                while (nVar4 != null) {
                                    if ((nVar4.f35303c & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                                        i11++;
                                        fVar2 = fVar2;
                                        if (i11 == 1) {
                                            F2 = nVar4;
                                        } else {
                                            if (fVar2 == 0) {
                                                fVar2 = new n0.f(new x0.n[16]);
                                            }
                                            if (F2 != 0) {
                                                fVar2.b(F2);
                                                F2 = 0;
                                            }
                                            fVar2.b(nVar4);
                                        }
                                    }
                                    nVar4 = nVar4.f35306f;
                                    F2 = F2;
                                    fVar2 = fVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            F2 = s1.f.f(fVar2);
                        }
                    }
                    nVar3 = nVar3.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar3 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
        }
    }

    public final void D0(n nVar) {
        ((LinkedHashMap) g1.o(this).f1847b).put(this, nVar);
    }

    @Override // s1.x0
    public final void b0() {
        n nVarA0 = A0();
        B0();
        if (nVarA0 != A0()) {
            e1.F(this);
        }
    }

    @Override // x0.n
    public final void u0() {
        int iOrdinal = A0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0();
                p pVarO = g1.o(this);
                try {
                    if (pVarO.f1846a) {
                        p.a(pVarO);
                    }
                    pVarO.f1846a = true;
                    D0(n.f1844c);
                    return;
                } finally {
                    p.b(pVarO);
                }
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                C0();
                return;
            }
        }
        ((f) ((s) s1.f.C(this)).getFocusOwner()).a(true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final i z0() {
        c10 c10Var;
        i iVar = new i();
        iVar.f1829a = true;
        k kVar = k.f1839b;
        iVar.f1830b = kVar;
        iVar.f1831c = kVar;
        iVar.f1832d = kVar;
        iVar.f1833e = kVar;
        iVar.f1834f = kVar;
        iVar.f1835g = kVar;
        iVar.f1836h = kVar;
        iVar.f1837i = kVar;
        iVar.j = h.f1824b;
        iVar.f1838k = h.f1825c;
        x0.n nVar = this.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.node.a aVarA = s1.f.A(this);
        x0.n nVar2 = nVar;
        loop0: while (aVarA != null) {
            if ((((x0.n) aVarA.S.f6750f).f35304d & 3072) != 0) {
                while (nVar2 != null) {
                    int i4 = nVar2.f35303c;
                    if ((i4 & 3072) != 0) {
                        if (nVar2 != nVar && (i4 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i4 & 2048) != 0) {
                            ?? F = nVar2;
                            ?? fVar = 0;
                            while (F != 0) {
                                if (F instanceof j) {
                                    ((j) F).T(iVar);
                                } else if ((F.f35303c & 2048) != 0 && (F instanceof s1.n)) {
                                    x0.n nVar3 = ((s1.n) F).K;
                                    int i10 = 0;
                                    F = F;
                                    fVar = fVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f35303c & 2048) != 0) {
                                            i10++;
                                            fVar = fVar;
                                            if (i10 == 1) {
                                                F = nVar3;
                                            } else {
                                                if (fVar == 0) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (F != 0) {
                                                    fVar.b(F);
                                                    F = 0;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f35306f;
                                        F = F;
                                        fVar = fVar;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                F = s1.f.f(fVar);
                            }
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
        }
        return iVar;
    }
}
