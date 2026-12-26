package b1;

import androidx.compose.ui.focus.FocusOwnerImpl$modifier$1;
import cf.a5;
import cf.j3;
import cf.j5;
import cf.l3;
import com.google.android.gms.internal.ads.c10;
import kotlin.jvm.internal.x;
import s1.i1;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.d f1819b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m2.l f1822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.n f1823f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1818a = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f1820c = new p(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FocusOwnerImpl$modifier$1 f1821d = new s0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // s1.s0
        public final n f() {
            return this.f1187a.f1818a;
        }

        @Override // s1.s0
        public final int hashCode() {
            return this.f1187a.f1818a.hashCode();
        }

        @Override // s1.s0
        public final /* bridge */ /* synthetic */ void m(n nVar) {
        }
    };

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public f(t1.p pVar) {
        this.f1819b = new we.d(pVar);
    }

    public final void a(boolean z2, boolean z8) {
        n nVar;
        int iD;
        p pVar = this.f1820c;
        try {
            if (pVar.f1846a) {
                p.a(pVar);
            }
            pVar.f1846a = true;
            o oVar = this.f1818a;
            if (!z2 && ((iD = t.f.d(j3.q(oVar))) == 1 || iD == 2 || iD == 3)) {
                p.b(pVar);
                return;
            }
            n nVarA0 = oVar.A0();
            if (j3.f(oVar, z2, z8)) {
                int iOrdinal = nVarA0.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    nVar = n.f1842a;
                } else {
                    if (iOrdinal != 3) {
                        throw new bb.m(false);
                    }
                    nVar = n.f1844c;
                }
                oVar.D0(nVar);
            }
            p.b(pVar);
        } catch (Throwable th2) {
            p.b(pVar);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    public final boolean b(int i4) {
        k kVar;
        boolean zH;
        boolean zB;
        c10 c10Var;
        Boolean boolE;
        o oVar = this.f1818a;
        o oVarV = l3.v(oVar);
        if (oVarV == null) {
            return false;
        }
        m2.l lVar = this.f1822e;
        if (lVar == null) {
            kotlin.jvm.internal.m.l("layoutDirection");
            throw null;
        }
        i iVarZ0 = oVarV.z0();
        k kVar2 = iVarZ0.f1836h;
        k kVar3 = iVarZ0.f1837i;
        int i10 = 4;
        o oVar2 = null;
        if (i4 == 1) {
            kVar = iVarZ0.f1830b;
        } else if (i4 == 2) {
            kVar = iVarZ0.f1831c;
        } else if (i4 == 5) {
            kVar = iVarZ0.f1832d;
        } else if (i4 == 6) {
            kVar = iVarZ0.f1833e;
        } else if (i4 == 3) {
            int iOrdinal = lVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                kVar2 = kVar3;
            }
            kVar = kVar2 == k.f1839b ? null : kVar2;
            if (kVar == null) {
                kVar = iVarZ0.f1834f;
            }
        } else if (i4 == 4) {
            int iOrdinal2 = lVar.ordinal();
            if (iOrdinal2 == 0) {
                kVar2 = kVar3;
            } else if (iOrdinal2 != 1) {
                throw new bb.m(false);
            }
            kVar = kVar2 == k.f1839b ? null : kVar2;
            if (kVar == null) {
                kVar = iVarZ0.f1835g;
            }
        } else if (i4 == 7) {
            iVarZ0.j.getClass();
            kVar = k.f1839b;
        } else {
            if (i4 != 8) {
                throw new IllegalStateException("invalid FocusDirection");
            }
            iVarZ0.f1838k.getClass();
            kVar = k.f1839b;
        }
        if (kVar == k.f1839b) {
            x xVar = new x();
            m2.l lVar2 = this.f1822e;
            if (lVar2 == null) {
                kotlin.jvm.internal.m.l("layoutDirection");
                throw null;
            }
            e eVar = new e(oVarV, this, i4, xVar);
            if (i4 == 1 || i4 == 2) {
                if (i4 == 1) {
                    zH = a5.k(oVar, eVar);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("This function should only be used for 1-D focus search");
                    }
                    zH = a5.h(oVar, eVar);
                }
            } else if (i4 == 3 || i4 == 4 || i4 == 5 || i4 == 6) {
                Boolean boolE2 = j5.E(oVar, i4, eVar);
                if (boolE2 != null) {
                    zH = boolE2.booleanValue();
                } else {
                    zH = false;
                }
            } else if (i4 == 7) {
                int iOrdinal3 = lVar2.ordinal();
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 != 1) {
                        throw new bb.m(false);
                    }
                    i10 = 3;
                }
                o oVarV2 = l3.v(oVar);
                if (oVarV2 == null || (boolE = j5.E(oVarV2, i10, eVar)) == null) {
                    zH = false;
                } else {
                    zH = boolE.booleanValue();
                }
            } else {
                if (i4 != 8) {
                    throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) b.a(i4))).toString());
                }
                o oVarV3 = l3.v(oVar);
                if (oVarV3 != null) {
                    x0.n nVar = oVarV3.f35301a;
                    if (!nVar.I) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    x0.n nVar2 = nVar.f35305e;
                    androidx.compose.ui.node.a aVarA = s1.f.A(oVarV3);
                    loop0: while (aVarA != null) {
                        if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                            while (nVar2 != null) {
                                if ((nVar2.f35303c & 1024) != 0) {
                                    x0.n nVarF = nVar2;
                                    n0.f fVar = null;
                                    while (nVarF != null) {
                                        if (nVarF instanceof o) {
                                            o oVar3 = (o) nVarF;
                                            if (oVar3.z0().f1829a) {
                                                oVar2 = oVar3;
                                                break loop0;
                                            }
                                        } else if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                            int i11 = 0;
                                            for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                                if ((nVar3.f35303c & 1024) != 0) {
                                                    i11++;
                                                    if (i11 == 1) {
                                                        nVarF = nVar3;
                                                    } else {
                                                        if (fVar == null) {
                                                            fVar = new n0.f(new x0.n[16]);
                                                        }
                                                        if (nVarF != null) {
                                                            fVar.b(nVarF);
                                                            nVarF = null;
                                                        }
                                                        fVar.b(nVar3);
                                                    }
                                                }
                                            }
                                            if (i11 == 1) {
                                            }
                                        }
                                        nVarF = s1.f.f(fVar);
                                    }
                                }
                                nVar2 = nVar2.f35305e;
                            }
                        }
                        aVarA = aVarA.r();
                        nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (i1) c10Var.f6749e;
                    }
                }
                o oVar4 = oVar2;
                if (oVar4 == null || oVar4.equals(oVar)) {
                    zH = false;
                } else {
                    zH = ((Boolean) eVar.invoke(oVar4)).booleanValue();
                }
            }
            if (xVar.f26132a) {
                return false;
            }
            if (!zH) {
                int iOrdinal4 = oVar.A0().ordinal();
                if (iOrdinal4 == 0 || iOrdinal4 == 1 || iOrdinal4 == 2) {
                    if (!oVar.A0().a() && (i4 == 1 || i4 == 2)) {
                        a(false, true);
                        if (oVar.A0().a()) {
                            zB = b(i4);
                        }
                    }
                    if (zB) {
                        return false;
                    }
                } else if (iOrdinal4 != 3) {
                    throw new bb.m(false);
                }
                zB = false;
                if (zB) {
                    return false;
                }
            }
        } else if (kVar == k.f1840c || !kVar.a()) {
            return false;
        }
        return true;
    }
}
