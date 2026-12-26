package z0;

import android.view.DragEvent;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.x;
import s1.f;
import s1.j1;
import s1.k1;
import s1.m;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements k1, m {
    public d J;

    public final boolean A0(n6.a aVar) {
        d dVar = this.J;
        if (dVar == null) {
            return false;
        }
        return dVar.A0(aVar);
    }

    public final void B0(n6.a aVar) {
        if (this.f35301a.I) {
            f.E(this, new u.c(aVar, 17));
            this.J = null;
        }
    }

    public final void C0(n6.a aVar) {
        d dVar = this.J;
        if (dVar != null) {
            dVar.C0(aVar);
        }
    }

    public final void D0(n6.a aVar) {
        d dVar = this.J;
        if (dVar != null) {
            dVar.D0(aVar);
        }
        this.J = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:77:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5 A[EDGE_INSN: B:82:0x00d5->B:60:0x00d5 BREAK  A[LOOP:0: B:16:0x004d->B:83:0x004d, LOOP_LABEL: LOOP:0: B:16:0x004d->B:83:0x004d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x004d A[EDGE_INSN: B:84:0x004d->B:83:0x004d BREAK  A[LOOP:1: B:21:0x0064->B:58:0x00cd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public final void E0(n6.a aVar) {
        n nVar;
        boolean z2;
        c0 c0Var;
        b1.e eVar;
        n0.f fVar;
        n nVar2;
        d dVar;
        n nVar3;
        n nVar4;
        ?? F;
        ?? fVar2;
        k1 k1Var;
        j1 j1Var;
        d dVar2 = this.J;
        if (dVar2 != null) {
            DragEvent dragEvent = (DragEvent) aVar.f28395b;
            if (d9.a.b(dVar2, d9.a.a(dragEvent.getX(), dragEvent.getY()))) {
                dVar = dVar2;
            } else {
                nVar = this.f35301a;
                z2 = nVar.I;
                if (z2) {
                    c0Var = new c0();
                    eVar = new b1.e(24, c0Var, this, aVar);
                    if (z2) {
                        throw new IllegalStateException("visitSubtreeIf called on an unattached node");
                    }
                    fVar = new n0.f(new n[16]);
                    nVar2 = nVar.f35306f;
                    if (nVar2 == null) {
                        f.b(fVar, nVar);
                    } else {
                        fVar.b(nVar2);
                    }
                    loop0: while (fVar.k()) {
                        nVar3 = (n) fVar.m(fVar.f28283c - 1);
                        if ((nVar3.f35304d & 262144) != 0) {
                            nVar4 = nVar3;
                            while (true) {
                                if (nVar4 != null) {
                                    if ((nVar4.f35303c & 262144) != 0) {
                                        F = nVar4;
                                        fVar2 = 0;
                                        while (F != 0) {
                                            if (F instanceof k1) {
                                                k1Var = (k1) F;
                                                if (c.f36888a.equals(k1Var.l())) {
                                                    j1Var = (j1) eVar.invoke(k1Var);
                                                } else {
                                                    j1Var = j1.f31850a;
                                                }
                                                if (j1Var == j1.f31852c) {
                                                    if (j1Var == j1.f31851b) {
                                                        break;
                                                    }
                                                } else {
                                                    break loop0;
                                                }
                                            } else if ((F.f35303c & 262144) == 0 && (F instanceof s1.n)) {
                                                n nVar5 = ((s1.n) F).K;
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
                                                            if (fVar2 == 0) {
                                                                fVar2 = new n0.f(new n[16]);
                                                            }
                                                            if (F != 0) {
                                                                fVar2.b(F);
                                                                F = 0;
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
                                            F = f.f(fVar2);
                                        }
                                    }
                                    nVar4 = nVar4.f35306f;
                                }
                            }
                        }
                        f.b(fVar, nVar3);
                    }
                    dVar = (d) c0Var.f26126a;
                } else {
                    dVar = null;
                }
            }
        } else {
            nVar = this.f35301a;
            z2 = nVar.I;
            if (z2) {
                dVar = null;
            } else {
                c0Var = new c0();
                eVar = new b1.e(24, c0Var, this, aVar);
                if (z2) {
                    throw new IllegalStateException("visitSubtreeIf called on an unattached node");
                }
                fVar = new n0.f(new n[16]);
                nVar2 = nVar.f35306f;
                if (nVar2 == null) {
                    f.b(fVar, nVar);
                } else {
                    fVar.b(nVar2);
                }
                loop0: while (fVar.k()) {
                    nVar3 = (n) fVar.m(fVar.f28283c - 1);
                    if ((nVar3.f35304d & 262144) != 0) {
                        nVar4 = nVar3;
                        while (true) {
                            if (nVar4 != null) {
                                if ((nVar4.f35303c & 262144) != 0) {
                                    F = nVar4;
                                    fVar2 = 0;
                                    while (F != 0) {
                                        if (F instanceof k1) {
                                            k1Var = (k1) F;
                                            if (c.f36888a.equals(k1Var.l())) {
                                                j1Var = (j1) eVar.invoke(k1Var);
                                            } else {
                                                j1Var = j1.f31850a;
                                            }
                                            if (j1Var == j1.f31852c) {
                                                if (j1Var == j1.f31851b) {
                                                    break;
                                                    break;
                                                }
                                            } else {
                                                break loop0;
                                                break loop0;
                                            }
                                        } else if ((F.f35303c & 262144) == 0) {
                                        }
                                        F = f.f(fVar2);
                                    }
                                }
                                nVar4 = nVar4.f35306f;
                            }
                        }
                    }
                    f.b(fVar, nVar3);
                }
                dVar = (d) c0Var.f26126a;
            }
        }
        if (dVar != null && dVar2 == null) {
            dVar.C0(aVar);
            dVar.E0(aVar);
        } else if (dVar == null && dVar2 != null) {
            dVar2.D0(aVar);
        } else if (!kotlin.jvm.internal.m.a(dVar, dVar2)) {
            if (dVar2 != null) {
                dVar2.D0(aVar);
            }
            if (dVar != null) {
                dVar.C0(aVar);
                dVar.E0(aVar);
            }
        } else if (dVar != null) {
            dVar.E0(aVar);
        }
        this.J = dVar;
    }

    public final void F0(n6.a aVar) {
        d dVar = this.J;
        if (dVar != null) {
            dVar.F0(aVar);
        }
    }

    @Override // s1.k1
    public final Object l() {
        return c.f36888a;
    }

    @Override // x0.n
    public final void t0() {
        this.J = null;
    }

    public final boolean z0(n6.a aVar) {
        if (!this.I) {
            return false;
        }
        x xVar = new x();
        f.E(this, new b1.e(xVar, aVar, this));
        return xVar.f26132a;
    }
}
