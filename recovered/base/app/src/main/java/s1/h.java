package s1;

import l0.i2;
import t1.e2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f31828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f31829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f31830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f31831e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31832a;

    static {
        int i4 = 2;
        f31828b = new h(i4, 0);
        f31829c = new h(i4, 1);
        f31830d = new h(i4, 2);
        f31831e = new h(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4, int i10) {
        super(i4);
        this.f31832a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f31832a) {
            case 0:
                ((Number) obj2).intValue();
                ((k) obj).getClass();
                break;
            case 1:
                ((androidx.compose.ui.node.a) ((k) obj)).V((q1.h0) obj2);
                break;
            case 2:
                ((androidx.compose.ui.node.a) ((k) obj)).W((x0.o) obj2);
                break;
            default:
                l0.v vVar = (l0.v) obj2;
                androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) ((k) obj);
                aVar.Q = vVar;
                i2 i2Var = t1.c1.f32534e;
                t0.d dVar = (t0.d) vVar;
                dVar.getClass();
                aVar.T((m2.b) l0.p.P(dVar, i2Var));
                m2.l lVar = (m2.l) l0.p.P(dVar, t1.c1.f32539k);
                if (aVar.O != lVar) {
                    aVar.O = lVar;
                    aVar.z();
                    androidx.compose.ui.node.a aVarR = aVar.r();
                    if (aVarR != null) {
                        aVarR.x();
                    }
                    aVar.y();
                }
                e2 e2Var = (e2) l0.p.P(dVar, t1.c1.f32544p);
                if (!kotlin.jvm.internal.m.a(aVar.P, e2Var)) {
                    aVar.P = e2Var;
                    x0.n nVar = (x0.n) aVar.S.f6750f;
                    if ((nVar.f35304d & 16) != 0) {
                        while (nVar != null) {
                            if ((nVar.f35303c & 16) != 0) {
                                x0.n F = nVar;
                                n0.f fVar = null;
                                while (F != null) {
                                    if (F instanceof f1) {
                                        ((f1) F).j0();
                                    } else if ((F.f35303c & 16) != 0 && (F instanceof n)) {
                                        x0.n nVar2 = ((n) F).K;
                                        int i4 = 0;
                                        F = F;
                                        fVar = fVar;
                                        while (nVar2 != null) {
                                            if ((nVar2.f35303c & 16) != 0) {
                                                i4++;
                                                fVar = fVar;
                                                if (i4 == 1) {
                                                    F = nVar2;
                                                } else {
                                                    if (fVar == null) {
                                                        fVar = new n0.f(new x0.n[16]);
                                                    }
                                                    if (F != null) {
                                                        fVar.b(F);
                                                        F = null;
                                                    }
                                                    fVar.b(nVar2);
                                                }
                                            }
                                            nVar2 = nVar2.f35306f;
                                            F = F;
                                            fVar = fVar;
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    F = f.f(fVar);
                                }
                            }
                            if ((nVar.f35304d & 16) != 0) {
                                nVar = nVar.f35306f;
                            }
                        }
                    }
                }
                x0.n nVar3 = (x0.n) aVar.S.f6750f;
                if ((nVar3.f35304d & 32768) != 0) {
                    while (nVar3 != null) {
                        if ((nVar3.f35303c & 32768) != 0) {
                            x0.n F2 = nVar3;
                            n0.f fVar2 = null;
                            while (F2 != null) {
                                if (F2 instanceof l) {
                                    x0.n nVar4 = ((x0.n) ((l) F2)).f35301a;
                                    if (nVar4.I) {
                                        f.k(nVar4);
                                    } else {
                                        nVar4.F = true;
                                    }
                                } else if ((F2.f35303c & 32768) != 0 && (F2 instanceof n)) {
                                    x0.n nVar5 = ((n) F2).K;
                                    int i10 = 0;
                                    F2 = F2;
                                    fVar2 = fVar2;
                                    while (nVar5 != null) {
                                        if ((nVar5.f35303c & 32768) != 0) {
                                            i10++;
                                            fVar2 = fVar2;
                                            if (i10 == 1) {
                                                F2 = nVar5;
                                            } else {
                                                if (fVar2 == null) {
                                                    fVar2 = new n0.f(new x0.n[16]);
                                                }
                                                if (F2 != null) {
                                                    fVar2.b(F2);
                                                    F2 = null;
                                                }
                                                fVar2.b(nVar5);
                                            }
                                        }
                                        nVar5 = nVar5.f35306f;
                                        F2 = F2;
                                        fVar2 = fVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                F2 = f.f(fVar2);
                            }
                        }
                        if ((nVar3.f35304d & 32768) != 0) {
                            nVar3 = nVar3.f35306f;
                        }
                    }
                }
                break;
        }
        return vf.r.f34459a;
    }
}
