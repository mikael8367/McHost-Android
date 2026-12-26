package b1;

import cf.j3;
import cf.j5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f1839b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f1840c = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0.f f1841a = new n0.f(new l[16]);

    public final boolean a() {
        if (this == f1839b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f1840c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        n0.f fVar = this.f1841a;
        if (!fVar.k()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i4 = fVar.f28283c;
        if (i4 <= 0) {
            return false;
        }
        Object[] objArr = fVar.f28281a;
        int i10 = 0;
        boolean z2 = false;
        do {
            x0.n nVar = ((x0.n) ((l) objArr[i10])).f35301a;
            if (!nVar.I) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            n0.f fVar2 = new n0.f(new x0.n[16]);
            x0.n nVar2 = nVar.f35306f;
            if (nVar2 == null) {
                s1.f.b(fVar2, nVar);
            } else {
                fVar2.b(nVar2);
            }
            while (fVar2.k()) {
                x0.n nVarF = (x0.n) fVar2.m(fVar2.f28283c - 1);
                if ((nVarF.f35304d & 1024) == 0) {
                    s1.f.b(fVar2, nVarF);
                } else {
                    while (nVarF != null) {
                        if ((nVarF.f35303c & 1024) != 0) {
                            n0.f fVar3 = null;
                            while (nVarF != null) {
                                if (nVarF instanceof o) {
                                    o oVar = (o) nVarF;
                                    if (oVar.z0().f1829a ? j3.u(oVar) : j5.n(oVar, 7, h.f1826d)) {
                                        z2 = true;
                                        break;
                                    }
                                } else if (((nVarF.f35303c & 1024) != 0) && (nVarF instanceof s1.n)) {
                                    int i11 = 0;
                                    for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                        if ((nVar3.f35303c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                nVarF = nVar3;
                                            } else {
                                                if (fVar3 == null) {
                                                    fVar3 = new n0.f(new x0.n[16]);
                                                }
                                                if (nVarF != null) {
                                                    fVar3.b(nVarF);
                                                    nVarF = null;
                                                }
                                                fVar3.b(nVar3);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                nVarF = s1.f.f(fVar3);
                            }
                            break;
                        }
                        nVarF = nVarF.f35306f;
                    }
                }
            }
            i10++;
        } while (i10 < i4);
        return z2;
    }
}
