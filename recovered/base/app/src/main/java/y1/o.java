package y1;

import s1.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.a f36433a;

    public o(androidx.compose.ui.node.a aVar) {
        this.f36433a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0066 A[LOOP:0: B:4:0x0010->B:35:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0069 A[EDGE_INSN: B:40:0x0069->B:36:0x0069 BREAK  A[LOOP:0: B:4:0x0010->B:35:0x0066], SYNTHETIC] */
    public final n a() {
        androidx.compose.ui.node.a aVar = this.f36433a;
        x0.n nVar = (x0.n) aVar.S.f6750f;
        s1.m mVar = null;
        if ((nVar.f35304d & 8) != 0) {
            loop0: while (nVar != null) {
                if ((nVar.f35303c & 8) == 0) {
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                        break;
                    }
                    nVar = nVar.f35306f;
                } else {
                    x0.n nVarF = nVar;
                    n0.f fVar = null;
                    while (nVarF != null) {
                        if (nVarF instanceof h1) {
                            mVar = nVarF;
                            break loop0;
                        }
                        if ((nVarF.f35303c & 8) != 0 && (nVarF instanceof s1.n)) {
                            int i4 = 0;
                            for (x0.n nVar2 = ((s1.n) nVarF).K; nVar2 != null; nVar2 = nVar2.f35306f) {
                                if ((nVar2.f35303c & 8) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        nVarF = nVar2;
                                    } else {
                                        if (fVar == null) {
                                            fVar = new n0.f(new x0.n[16]);
                                        }
                                        if (nVarF != null) {
                                            fVar.b(nVarF);
                                            nVarF = null;
                                        }
                                        fVar.b(nVar2);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        nVarF = s1.f.f(fVar);
                    }
                    if ((nVar.f35304d & 8) != 0) {
                        break;
                    }
                    nVar = nVar.f35306f;
                }
            }
        }
        kotlin.jvm.internal.m.c(mVar);
        return new n(((x0.n) ((h1) mVar)).f35301a, false, aVar, new j());
    }
}
