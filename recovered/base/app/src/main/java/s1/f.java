package s1;

import com.google.android.gms.internal.ads.c10;
import com.google.protobuf.CodedOutputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31813a = new d(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m2.c f31814b = new m2.c(1.0f, 1.0f);

    public static final androidx.compose.ui.node.a A(m mVar) {
        w0 w0Var = ((x0.n) mVar).f35301a.D;
        if (w0Var != null) {
            return w0Var.E;
        }
        throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final b1 B(androidx.compose.ui.node.a aVar) {
        b1 b1Var = aVar.E;
        if (b1Var != null) {
            return b1Var;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner");
    }

    public static final b1 C(m mVar) {
        b1 b1Var = A(mVar).E;
        if (b1Var != null) {
            return b1Var;
        }
        throw new IllegalStateException("This node does not have an owner.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void D(n1.k kVar, kg.c cVar) {
        c10 c10Var;
        x0.n nVar = kVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        x0.n nVar2 = nVar.f35305e;
        androidx.compose.ui.node.a aVarA = A(kVar);
        while (aVarA != null) {
            if ((((x0.n) aVarA.S.f6750f).f35304d & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f35303c & 262144) != 0) {
                        x0.n F = nVar2;
                        n0.f fVar = null;
                        while (F != null) {
                            boolean zBooleanValue = true;
                            if (F instanceof k1) {
                                k1 k1Var = (k1) F;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(k1Var.l()) && x0.a.a(kVar, k1Var)) {
                                    zBooleanValue = ((Boolean) cVar.invoke(k1Var)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((F.f35303c & 262144) != 0) && (F instanceof n)) {
                                    x0.n nVar3 = ((n) F).K;
                                    int i4 = 0;
                                    F = F;
                                    fVar = fVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f35303c & 262144) != 0) {
                                            i4++;
                                            fVar = fVar;
                                            if (i4 == 1) {
                                                F = nVar3;
                                            } else {
                                                if (fVar == null) {
                                                    fVar = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar.b(F);
                                                    F = null;
                                                }
                                                fVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f35306f;
                                        F = F;
                                        fVar = fVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                            }
                            F = f(fVar);
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v5, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v6, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r0v7, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r12v0, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void E(z0.d dVar, kg.c cVar) {
        x0.n nVar = dVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        n0.f fVar = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            b(fVar, nVar);
        } else {
            fVar.b(nVar2);
        }
        while (fVar.k()) {
            x0.n F = (x0.n) fVar.m(fVar.f28283c - 1);
            if ((F.f35304d & 262144) == 0) {
                b(fVar, F);
            } else {
                while (F != null) {
                    if ((F.f35303c & 262144) != 0) {
                        n0.f fVar2 = null;
                        while (F != null) {
                            if (F instanceof k1) {
                                k1 k1Var = (k1) F;
                                if (!((z0.c.f36888a.equals(k1Var.l()) && x0.a.a(dVar, k1Var)) ? ((Boolean) cVar.invoke(k1Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((F.f35303c & 262144) != 0) && (F instanceof n)) {
                                    x0.n nVar3 = ((n) F).K;
                                    int i4 = 0;
                                    F = F;
                                    fVar2 = fVar2;
                                    while (nVar3 != null) {
                                        if ((nVar3.f35303c & 262144) != 0) {
                                            i4++;
                                            fVar2 = fVar2;
                                            if (i4 == 1) {
                                                F = nVar3;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar2.b(F);
                                                    F = null;
                                                }
                                                fVar2.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f35306f;
                                        F = F;
                                        fVar2 = fVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                            }
                            F = f(fVar2);
                        }
                        break;
                    }
                    F = F.f35306f;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void F(n1.k kVar, kg.c cVar) {
        x0.n nVar = kVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node");
        }
        n0.f fVar = new n0.f(new x0.n[16]);
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 == null) {
            b(fVar, nVar);
        } else {
            fVar.b(nVar2);
        }
        while (fVar.k()) {
            x0.n nVar3 = (x0.n) fVar.m(fVar.f28283c - 1);
            if ((nVar3.f35304d & 262144) != 0) {
                x0.n nVar4 = nVar3;
                while (true) {
                    if (nVar4 != null) {
                        if ((nVar4.f35303c & 262144) != 0) {
                            x0.n F = nVar4;
                            n0.f fVar2 = null;
                            while (F != null) {
                                if (F instanceof k1) {
                                    k1 k1Var = (k1) F;
                                    kVar.getClass();
                                    j1 j1Var = ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(k1Var.l()) && x0.a.a(kVar, k1Var)) ? (j1) cVar.invoke(k1Var) : j1.f31850a;
                                    if (j1Var != j1.f31852c) {
                                        if (j1Var == j1.f31851b) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((F.f35303c & 262144) != 0 && (F instanceof n)) {
                                    x0.n nVar5 = ((n) F).K;
                                    int i4 = 0;
                                    F = F;
                                    fVar2 = fVar2;
                                    while (nVar5 != null) {
                                        if ((nVar5.f35303c & 262144) != 0) {
                                            i4++;
                                            fVar2 = fVar2;
                                            if (i4 == 1) {
                                                F = nVar5;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (F != null) {
                                                    fVar2.b(F);
                                                    F = null;
                                                }
                                                fVar2.b(nVar5);
                                            }
                                        }
                                        nVar5 = nVar5.f35306f;
                                        F = F;
                                        fVar2 = fVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F = f(fVar2);
                            }
                        }
                        nVar4 = nVar4.f35306f;
                    }
                }
            }
            b(fVar, nVar3);
        }
    }

    public static final long a(float f10, boolean z2) {
        return ((z2 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f10)) << 32);
    }

    public static final void b(n0.f fVar, x0.n nVar) {
        n0.f fVarU = A(nVar).u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            int i10 = i4 - 1;
            Object[] objArr = fVarU.f28281a;
            do {
                fVar.b((x0.n) ((androidx.compose.ui.node.a) objArr[i10]).S.f6750f);
                i10--;
            } while (i10 >= 0);
        }
    }

    public static final int c(o0 o0Var, q1.n nVar) {
        long j;
        o0 o0VarJ0 = o0Var.j0();
        if (o0VarJ0 == null) {
            throw new IllegalStateException(("Child of " + o0Var + " cannot be null when calculating alignment line").toString());
        }
        if (o0Var.o0().a().containsKey(nVar)) {
            Integer num = (Integer) o0Var.o0().a().get(nVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iT = o0VarJ0.T(nVar);
            if (iT != Integer.MIN_VALUE) {
                o0VarJ0.f31881f = true;
                o0Var.C = true;
                o0Var.r0();
                o0VarJ0.f31881f = false;
                o0Var.C = false;
                if (nVar instanceof q1.n) {
                    long jP0 = o0VarJ0.p0();
                    int i4 = m2.i.f28111c;
                    j = jP0 & 4294967295L;
                } else {
                    long jP1 = o0VarJ0.p0();
                    int i10 = m2.i.f28111c;
                    j = jP1 >> 32;
                }
                return iT + ((int) j);
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final boolean d(c cVar) {
        i1 i1Var = (i1) A(cVar).S.f6749e;
        kotlin.jvm.internal.m.d(i1Var, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return i1Var.J;
    }

    public static final x0.n e(m mVar, int i4) {
        x0.n nVar = ((x0.n) mVar).f35301a.f35306f;
        if (nVar == null || (nVar.f35304d & i4) == 0) {
            return null;
        }
        while (nVar != null) {
            int i10 = nVar.f35303c;
            if ((i10 & 2) != 0) {
                return null;
            }
            if ((i10 & i4) != 0) {
                return nVar;
            }
            nVar = nVar.f35306f;
        }
        return null;
    }

    public static final x0.n f(n0.f fVar) {
        if (fVar == null || fVar.j()) {
            return null;
        }
        return (x0.n) fVar.m(fVar.f28283c - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final y g(x0.n nVar) {
        if ((nVar.f35303c & 2) != 0) {
            if (nVar instanceof y) {
                return (y) nVar;
            }
            if (nVar instanceof n) {
                x0.n nVar2 = ((n) nVar).K;
                while (nVar2 != 0) {
                    if (nVar2 instanceof y) {
                        return (y) nVar2;
                    }
                    nVar2 = (!(nVar2 instanceof n) || (nVar2.f35303c & 2) == 0) ? nVar2.f35306f : ((n) nVar2).K;
                }
            }
        }
        return null;
    }

    public static final void h(x0.n nVar) {
        if (!nVar.I) {
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        i(nVar, -1, 1);
    }

    public static final void i(x0.n nVar, int i4, int i10) {
        if (!(nVar instanceof n)) {
            j(nVar, i4 & nVar.f35303c, i10);
            return;
        }
        n nVar2 = (n) nVar;
        int i11 = nVar2.J;
        j(nVar, i11 & i4, i10);
        int i12 = (~i11) & i4;
        for (x0.n nVar3 = nVar2.K; nVar3 != null; nVar3 = nVar3.f35306f) {
            i(nVar3, i12, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void j(x0.n nVar, int i4, int i10) {
        if (i10 != 0 || nVar.p0()) {
            if ((i4 & 2) != 0 && (nVar instanceof y)) {
                u((y) nVar);
                if (i10 == 2) {
                    w0 w0VarZ = z(nVar, 2);
                    w0VarZ.H = true;
                    w0VarZ.U.invoke();
                    if (w0VarZ.W != null) {
                        w0VarZ.W0(null, false);
                    }
                }
            }
            if ((i4 & 256) != 0 && (nVar instanceof p)) {
                A(nVar).z();
            }
            if ((i4 & 4) != 0 && (nVar instanceof o)) {
                t((o) nVar);
            }
            if ((i4 & 8) != 0 && (nVar instanceof h1)) {
                v((h1) nVar);
            }
            if ((i4 & 64) != 0 && (nVar instanceof e1)) {
                m0 m0Var = A((e1) nVar).T;
                m0Var.f31872o.L = true;
                j0 j0Var = m0Var.f31873p;
                if (j0Var != null) {
                    j0Var.P = true;
                }
            }
            if ((i4 & 1024) != 0 && (nVar instanceof b1.o)) {
                if (i10 == 2) {
                    nVar.u0();
                } else {
                    we.d dVar = ((b1.f) ((t1.s) C(nVar)).getFocusOwner()).f1819b;
                    dVar.s((LinkedHashSet) dVar.f34991c, (b1.o) nVar);
                }
            }
            if ((i4 & 2048) != 0 && (nVar instanceof b1.j)) {
                b1.j jVar = (b1.j) nVar;
                g.f31818b = null;
                jVar.T(g.f31817a);
                if (g.f31818b != null) {
                    if (i10 == 2) {
                        x0.n nVar2 = ((x0.n) jVar).f35301a;
                        if (!nVar2.I) {
                            throw new IllegalStateException("visitChildren called on an unattached node");
                        }
                        n0.f fVar = new n0.f(new x0.n[16]);
                        x0.n nVar3 = nVar2.f35306f;
                        if (nVar3 == null) {
                            b(fVar, nVar2);
                        } else {
                            fVar.b(nVar3);
                        }
                        while (fVar.k()) {
                            x0.n nVarF = (x0.n) fVar.m(fVar.f28283c - 1);
                            if ((nVarF.f35304d & 1024) == 0) {
                                b(fVar, nVarF);
                            } else {
                                while (nVarF != null) {
                                    if ((nVarF.f35303c & 1024) != 0) {
                                        n0.f fVar2 = null;
                                        while (nVarF != null) {
                                            if (nVarF instanceof b1.o) {
                                                b1.o oVar = (b1.o) nVarF;
                                                we.d dVar2 = ((b1.f) ((t1.s) C(oVar)).getFocusOwner()).f1819b;
                                                dVar2.s((LinkedHashSet) dVar2.f34991c, oVar);
                                            } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof n)) {
                                                int i11 = 0;
                                                for (x0.n nVar4 = ((n) nVarF).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                                    if ((nVar4.f35303c & 1024) != 0) {
                                                        i11++;
                                                        if (i11 == 1) {
                                                            nVarF = nVar4;
                                                        } else {
                                                            if (fVar2 == null) {
                                                                fVar2 = new n0.f(new x0.n[16]);
                                                            }
                                                            if (nVarF != null) {
                                                                fVar2.b(nVarF);
                                                                nVarF = null;
                                                            }
                                                            fVar2.b(nVar4);
                                                        }
                                                    }
                                                }
                                                if (i11 == 1) {
                                                }
                                            }
                                            nVarF = f(fVar2);
                                        }
                                        break;
                                    }
                                    nVarF = nVarF.f35306f;
                                }
                            }
                        }
                    } else {
                        we.d dVar3 = ((b1.f) ((t1.s) C(jVar)).getFocusOwner()).f1819b;
                        dVar3.s((LinkedHashSet) dVar3.f34993e, jVar);
                    }
                }
            }
            if ((i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) == 0 || !(nVar instanceof b1.c)) {
                return;
            }
            cf.e1.x((b1.c) nVar);
        }
    }

    public static final void k(x0.n nVar) {
        if (!nVar.I) {
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        i(nVar, -1, 0);
    }

    public static final int l(x0.m mVar) {
        int i4 = mVar instanceof q1.t ? 3 : 1;
        if (mVar instanceof a1.e) {
            i4 |= 4;
        }
        if (mVar instanceof y1.k) {
            i4 |= 8;
        }
        if (mVar instanceof n1.u) {
            i4 |= 16;
        }
        if ((mVar instanceof r1.c) || (mVar instanceof r1.f)) {
            i4 |= 32;
        }
        if (mVar instanceof z.b) {
            i4 |= 256;
        }
        if (mVar instanceof s.j) {
            i4 |= 64;
        }
        return mVar instanceof q1.n0 ? i4 | 128 : i4;
    }

    public static final int m(x0.n nVar) {
        int i4 = nVar.f35303c;
        if (i4 != 0) {
            return i4;
        }
        int i10 = nVar instanceof y ? 3 : 1;
        if (nVar instanceof o) {
            i10 |= 4;
        }
        if (nVar instanceof h1) {
            i10 |= 8;
        }
        if (nVar instanceof f1) {
            i10 |= 16;
        }
        if (nVar instanceof r1.e) {
            i10 |= 32;
        }
        if (nVar instanceof e1) {
            i10 |= 64;
        }
        if (nVar instanceof x) {
            i10 |= 128;
        }
        if (nVar instanceof p) {
            i10 |= 256;
        }
        if (nVar instanceof b1.o) {
            i10 |= 1024;
        }
        if (nVar instanceof b1.j) {
            i10 |= 2048;
        }
        if (nVar instanceof b1.c) {
            i10 |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        }
        if (nVar instanceof l1.c) {
            i10 |= 8192;
        }
        if (nVar instanceof p1.a) {
            i10 |= 16384;
        }
        if (nVar instanceof l) {
            i10 |= 32768;
        }
        return nVar instanceof k1 ? 262144 | i10 : i10;
    }

    public static final int n(x0.n nVar) {
        if (!(nVar instanceof n)) {
            return m(nVar);
        }
        n nVar2 = (n) nVar;
        int iN = nVar2.J;
        for (x0.n nVar3 = nVar2.K; nVar3 != null; nVar3 = nVar3.f35306f) {
            iN |= n(nVar3);
        }
        return iN;
    }

    public static final int o(long j, long j10) {
        boolean z2 = ((int) (j & 4294967295L)) != 0;
        if (z2 != (((int) (4294967295L & j10)) != 0)) {
            return z2 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j10 >> 32)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object p(l lVar, l0.g1 g1Var) {
        if (!((x0.n) lVar).f35301a.I) {
            throw new IllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        t0.d dVar = (t0.d) A(lVar).Q;
        dVar.getClass();
        return l0.p.P(dVar, g1Var);
    }

    public static final ArrayList q(q1.o oVar) {
        kotlin.jvm.internal.m.d(oVar, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        androidx.compose.ui.node.a aVarN0 = ((o0) oVar).n0();
        boolean zW = w(aVarN0);
        n0.c cVar = (n0.c) aVarN0.o();
        n0.f fVar = cVar.f28275a;
        ArrayList arrayList = new ArrayList(fVar.f28283c);
        int i4 = fVar.f28283c;
        for (int i10 = 0; i10 < i4; i10++) {
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) cVar.get(i10);
            arrayList.add(zW ? aVar.k() : aVar.l());
        }
        return arrayList;
    }

    public static final int r(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final boolean s(int i4) {
        return (i4 & 128) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(o oVar) {
        if (((x0.n) oVar).f35301a.I) {
            z(oVar, 1).J0();
        }
    }

    public static final void u(y yVar) {
        A(yVar).z();
    }

    public static final void v(h1 h1Var) {
        A(h1Var).A();
    }

    public static final boolean w(androidx.compose.ui.node.a aVar) {
        int iD = t.f.d(aVar.T.f31861c);
        if (iD == 0) {
            return false;
        }
        if (iD != 1) {
            if (iD == 2) {
                return false;
            }
            if (iD != 3) {
                if (iD != 4) {
                    throw new bb.m(false);
                }
                androidx.compose.ui.node.a aVarR = aVar.r();
                if (aVarR != null) {
                    return w(aVarR);
                }
                throw new IllegalArgumentException("no parent for idle node");
            }
        }
        return true;
    }

    public static final boolean x(androidx.compose.ui.node.a aVar) {
        if (aVar.f1214c == null) {
            return false;
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        return (aVarR != null ? aVarR.f1214c : null) == null || aVar.T.f31860b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y(x0.n nVar, kg.a aVar) {
        y0 y0Var = nVar.C;
        if (y0Var == null) {
            y0Var = new y0((x0) nVar);
            nVar.C = y0Var;
        }
        ((t1.s) C(nVar)).getSnapshotObserver().a(y0Var, e.f31809e, aVar);
    }

    public static final w0 z(m mVar, int i4) {
        w0 w0Var = ((x0.n) mVar).f35301a.D;
        kotlin.jvm.internal.m.c(w0Var);
        if (w0Var.E0() != mVar || !s(i4)) {
            return w0Var;
        }
        w0 w0Var2 = w0Var.F;
        kotlin.jvm.internal.m.c(w0Var2);
        return w0Var2;
    }
}
