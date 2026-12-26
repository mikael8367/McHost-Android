package a2;

import cf.g1;
import cf.nj;
import d1.k0;
import d1.l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f141a = g1.j(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f142b = g1.j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f145e = 0;

    static {
        int i4 = d1.u.f19350h;
        f143c = d1.u.f19348f;
        f144d = d1.u.f19344b;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0166  */
    /* JADX WARN: Code duplicated, block: B:105:0x0173  */
    /* JADX WARN: Code duplicated, block: B:107:0x017b  */
    /* JADX WARN: Code duplicated, block: B:108:0x017e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0186  */
    /* JADX WARN: Code duplicated, block: B:114:0x018b  */
    /* JADX WARN: Code duplicated, block: B:115:0x018e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0192  */
    /* JADX WARN: Code duplicated, block: B:118:0x0195  */
    /* JADX WARN: Code duplicated, block: B:120:0x0199  */
    /* JADX WARN: Code duplicated, block: B:121:0x019c  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01af  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:132:0x01be  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r10
      0x0027: PHI (r10v8 long) = 
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v1 long)
      (r10v9 long)
     binds: [B:36:0x0088, B:48:0x00b2, B:45:0x00a8, B:42:0x009e, B:39:0x0094, B:34:0x007c, B:29:0x006f, B:25:0x005f, B:22:0x0059, B:19:0x004f, B:16:0x0045, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0112  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:84:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0160  */
    public static final v a(v vVar, long j, d1.q qVar, float f10, long j10, f2.s sVar, f2.o oVar, f2.p pVar, f2.i iVar, String str, long j11, l2.a aVar, l2.p pVar2, h2.b bVar, long j12, l2.j jVar, l0 l0Var, t tVar, f1.e eVar) {
        long j13;
        l2.p pVar3;
        long j14;
        l2.m mVar;
        l2.o cVar;
        l2.o oVar2;
        boolean z2;
        l2.n nVar;
        f2.i iVar2;
        f2.s sVar2;
        f2.o oVar3;
        f2.p pVar4;
        long j15;
        l2.p pVar5;
        h2.b bVar2;
        t tVar2;
        f1.e eVar2;
        String str2 = str;
        l2.a aVar2 = aVar;
        l2.j jVar2 = jVar;
        l0 l0Var2 = l0Var;
        if (!g1.l(j10)) {
            j13 = j10;
            if (!m2.n.a(j13, vVar.f127b)) {
                pVar3 = pVar2;
                j14 = j12;
            }
            mVar = l2.m.f26521a;
            if (qVar != null) {
                cVar = l2.l.a(qVar, f10);
            } else if (j != d1.u.f19349g) {
                cVar = new l2.c(j);
            } else {
                cVar = mVar;
            }
            oVar2 = vVar.f126a;
            oVar2.getClass();
            z2 = cVar instanceof l2.b;
            if (!z2 && (oVar2 instanceof l2.b)) {
                l2.b bVar3 = (l2.b) cVar;
                k0 k0Var = bVar3.f26500a;
                float f11 = bVar3.f26501b;
                cVar = new l2.b(k0Var, Float.isNaN(f11) ? ((Number) new l2.n(oVar2, 0).invoke()).floatValue() : f11);
            } else if (z2 || (oVar2 instanceof l2.b)) {
                if (z2 && (oVar2 instanceof l2.b)) {
                    cVar = oVar2;
                } else {
                    nVar = new l2.n(oVar2, 1);
                    if (cVar.equals(mVar)) {
                        cVar = (l2.o) nVar.invoke();
                    }
                }
            }
            if (iVar == null) {
                iVar2 = vVar.f131f;
            } else {
                iVar2 = iVar;
            }
            if (g1.l(j13)) {
                j13 = vVar.f127b;
            }
            if (sVar == null) {
                sVar2 = vVar.f128c;
            } else {
                sVar2 = sVar;
            }
            if (oVar == null) {
                oVar3 = vVar.f129d;
            } else {
                oVar3 = oVar;
            }
            if (pVar == null) {
                pVar4 = vVar.f130e;
            } else {
                pVar4 = pVar;
            }
            if (str2 == null) {
                str2 = vVar.f132g;
            }
            if (g1.l(j11)) {
                j15 = vVar.f133h;
            } else {
                j15 = j11;
            }
            if (aVar2 == null) {
                aVar2 = vVar.f134i;
            }
            if (pVar3 == null) {
                pVar5 = vVar.j;
            } else {
                pVar5 = pVar3;
            }
            if (bVar == null) {
                bVar2 = vVar.f135k;
            } else {
                bVar2 = bVar;
            }
            if (j14 == d1.u.f19349g) {
                j14 = vVar.f136l;
            }
            if (jVar2 == null) {
                jVar2 = vVar.f137m;
            }
            if (l0Var2 == null) {
                l0Var2 = vVar.f138n;
            }
            long j16 = j15;
            tVar2 = vVar.f139o;
            if (tVar2 == null) {
                tVar2 = tVar;
            }
            if (eVar == null) {
                eVar2 = vVar.f140p;
            } else {
                eVar2 = eVar;
            }
            return new v(cVar, j13, sVar2, oVar3, pVar4, iVar2, str2, j16, aVar2, pVar5, bVar2, j14, jVar2, l0Var2, tVar2, eVar2);
        }
        j13 = j10;
        if ((qVar != null || j == d1.u.f19349g || d1.u.d(j, vVar.f126a.b())) && ((oVar == null || oVar.equals(vVar.f129d)) && ((sVar == null || sVar.equals(vVar.f128c)) && ((iVar == null || iVar == vVar.f131f) && (g1.l(j11) || m2.n.a(j11, vVar.f133h)))))) {
            if ((jVar2 == null || jVar2.equals(vVar.f137m)) && kotlin.jvm.internal.m.a(qVar, vVar.f126a.c()) && ((qVar == null || f10 == vVar.f126a.a()) && ((pVar == null || pVar.equals(vVar.f130e)) && ((str2 == null || str2.equals(vVar.f132g)) && (aVar2 == null || aVar2.equals(vVar.f134i)))))) {
                if (pVar2 != null) {
                    pVar3 = pVar2;
                    if (pVar3.equals(vVar.j)) {
                    }
                } else {
                    pVar3 = pVar2;
                }
                if (bVar == null || bVar.equals(vVar.f135k)) {
                    if (j12 != d1.u.f19349g) {
                        j14 = j12;
                        if (d1.u.d(j14, vVar.f136l)) {
                        }
                    } else {
                        j14 = j12;
                    }
                    if (l0Var2 == null || l0Var2.equals(vVar.f138n)) {
                        if (tVar == null || tVar.equals(vVar.f139o)) {
                            if (eVar == null || eVar.equals(vVar.f140p)) {
                                return vVar;
                            }
                        }
                    }
                }
            } else {
                pVar3 = pVar2;
            }
            j14 = j12;
        } else {
            pVar3 = pVar2;
            j14 = j12;
        }
        mVar = l2.m.f26521a;
        if (qVar != null) {
            cVar = l2.l.a(qVar, f10);
        } else if (j != d1.u.f19349g) {
            cVar = new l2.c(j);
        } else {
            cVar = mVar;
        }
        oVar2 = vVar.f126a;
        oVar2.getClass();
        z2 = cVar instanceof l2.b;
        if (!z2) {
            if (z2) {
                if (z2) {
                    nVar = new l2.n(oVar2, 1);
                    if (cVar.equals(mVar)) {
                        cVar = (l2.o) nVar.invoke();
                    }
                } else {
                    nVar = new l2.n(oVar2, 1);
                    if (cVar.equals(mVar)) {
                        cVar = (l2.o) nVar.invoke();
                    }
                }
            } else if (z2) {
                nVar = new l2.n(oVar2, 1);
                if (cVar.equals(mVar)) {
                    cVar = (l2.o) nVar.invoke();
                }
            } else {
                nVar = new l2.n(oVar2, 1);
                if (cVar.equals(mVar)) {
                    cVar = (l2.o) nVar.invoke();
                }
            }
        } else if (z2) {
            if (z2) {
                nVar = new l2.n(oVar2, 1);
                if (cVar.equals(mVar)) {
                    cVar = (l2.o) nVar.invoke();
                }
            } else {
                nVar = new l2.n(oVar2, 1);
                if (cVar.equals(mVar)) {
                    cVar = (l2.o) nVar.invoke();
                }
            }
        } else if (z2) {
            nVar = new l2.n(oVar2, 1);
            if (cVar.equals(mVar)) {
                cVar = (l2.o) nVar.invoke();
            }
        } else {
            nVar = new l2.n(oVar2, 1);
            if (cVar.equals(mVar)) {
                cVar = (l2.o) nVar.invoke();
            }
        }
        if (iVar == null) {
            iVar2 = vVar.f131f;
        } else {
            iVar2 = iVar;
        }
        if (g1.l(j13)) {
            j13 = vVar.f127b;
        }
        if (sVar == null) {
            sVar2 = vVar.f128c;
        } else {
            sVar2 = sVar;
        }
        if (oVar == null) {
            oVar3 = vVar.f129d;
        } else {
            oVar3 = oVar;
        }
        if (pVar == null) {
            pVar4 = vVar.f130e;
        } else {
            pVar4 = pVar;
        }
        if (str2 == null) {
            str2 = vVar.f132g;
        }
        if (g1.l(j11)) {
            j15 = j11;
        } else {
            j15 = vVar.f133h;
        }
        if (aVar2 == null) {
            aVar2 = vVar.f134i;
        }
        if (pVar3 == null) {
            pVar5 = vVar.j;
        } else {
            pVar5 = pVar3;
        }
        if (bVar == null) {
            bVar2 = vVar.f135k;
        } else {
            bVar2 = bVar;
        }
        if (j14 == d1.u.f19349g) {
            j14 = vVar.f136l;
        }
        if (jVar2 == null) {
            jVar2 = vVar.f137m;
        }
        if (l0Var2 == null) {
            l0Var2 = vVar.f138n;
        }
        long j17 = j15;
        tVar2 = vVar.f139o;
        if (tVar2 == null) {
            tVar2 = tVar;
        }
        if (eVar == null) {
            eVar2 = vVar.f140p;
        } else {
            eVar2 = eVar;
        }
        return new v(cVar, j13, sVar2, oVar3, pVar4, iVar2, str2, j17, aVar2, pVar5, bVar2, j14, jVar2, l0Var2, tVar2, eVar2);
    }

    public static final Object b(Object obj, Object obj2, float f10) {
        return ((double) f10) < 0.5d ? obj : obj2;
    }

    public static final long c(float f10, long j, long j10) {
        if (g1.l(j) || g1.l(j10)) {
            return ((m2.n) b(new m2.n(j), new m2.n(j10), f10)).f28124a;
        }
        if (g1.l(j) || g1.l(j10)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (m2.o.a(m2.n.b(j), m2.n.b(j10))) {
            return g1.m(nj.p(m2.n.c(j), m2.n.c(j10), f10), 1095216660480L & j);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) m2.o.b(m2.n.b(j))) + " and " + ((Object) m2.o.b(m2.n.b(j10)))).toString());
    }
}
