package r1;

import cf.rc;
import com.google.android.gms.internal.ads.c10;
import s1.i1;
import s1.m;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface e extends g, m {
    default rc R() {
        return b.f31226e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [r1.e, s1.m] */
    @Override // r1.g
    default Object d(h hVar) {
        c10 c10Var;
        n nVar = ((n) this).f35301a;
        boolean z2 = nVar.I;
        if (!z2) {
            throw new IllegalArgumentException("ModifierLocal accessed from an unattached node");
        }
        if (!z2) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar2 = nVar.f35305e;
        androidx.compose.ui.node.a aVarA = s1.f.A(this);
        while (aVarA != null) {
            if ((((n) aVarA.S.f6750f).f35304d & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f35303c & 32) != 0) {
                        ?? F = nVar2;
                        ?? fVar = 0;
                        while (F != 0) {
                            if (F instanceof e) {
                                e eVar = (e) F;
                                if (eVar.R().f(hVar)) {
                                    return eVar.R().l(hVar);
                                }
                            } else if ((F.f35303c & 32) != 0 && (F instanceof s1.n)) {
                                n nVar3 = ((s1.n) F).K;
                                int i4 = 0;
                                F = F;
                                fVar = fVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f35303c & 32) != 0) {
                                        i4++;
                                        fVar = fVar;
                                        if (i4 == 1) {
                                            F = nVar3;
                                        } else {
                                            if (fVar == 0) {
                                                fVar = new n0.f(new n[16]);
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
                                if (i4 == 1) {
                                }
                            }
                            F = s1.f.f(fVar);
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
        }
        return hVar.f31233a.invoke();
    }
}
