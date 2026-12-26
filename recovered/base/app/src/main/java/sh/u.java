package sh;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ni.a f32291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final th.a[] f32295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32296i;
    public final androidx.datastore.preferences.protobuf.k j;

    public u(ni.a aVar, a aVar2, th.a[] aVarArr, oj.a aVar3) {
        super(aVar2, aVar3);
        this.f32292e = -1;
        this.f32293f = 1;
        this.f32294g = 0;
        this.f32296i = 0;
        androidx.datastore.preferences.protobuf.k kVar = new androidx.datastore.preferences.protobuf.k(8, false);
        kVar.f1323b = -1;
        kVar.f1324c = 0;
        kVar.f1325d = -1;
        this.j = kVar;
        this.f32295h = aVarArr;
        this.f32291d = aVar;
    }

    public static void b(th.c cVar, int i4, th.c cVar2) {
        if (i4 < 0 || i4 > 127) {
            return;
        }
        synchronized (cVar) {
            try {
                if (cVar.f33028c == null) {
                    cVar.f33028c = new th.c[128];
                }
                cVar.f33028c[i4] = cVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // sh.g
    public final void a() {
        androidx.datastore.preferences.protobuf.k kVar = this.j;
        kVar.f1323b = -1;
        kVar.f1324c = 0;
        kVar.f1325d = -1;
        kVar.f1326e = null;
        this.f32292e = -1;
        this.f32293f = 1;
        this.f32294g = 0;
        this.f32296i = 0;
    }

    public final th.c c(g0 g0Var) {
        b bVar;
        th.c cVar = new th.c(g0Var);
        ArrayList arrayList = g0Var.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                bVar = null;
                break;
            }
            Object obj = arrayList.get(i4);
            i4++;
            bVar = (b) obj;
        } while (!(bVar.f32213a instanceof r0));
        if (bVar != null) {
            cVar.f33029d = true;
            cVar.f33031f = ((t) bVar).f32288f;
            cVar.f33030e = ((int[]) this.f32243a.f32209h)[bVar.f32213a.f32250c];
        }
        th.a aVar = this.f32295h[this.f32296i];
        synchronized (aVar.f33019a) {
            try {
                th.c cVar2 = (th.c) aVar.f33019a.get(cVar);
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar.f33026a = aVar.f33019a.size();
                g0Var.f32234a = true;
                g0Var.f32235b = null;
                cVar.f33027b = g0Var;
                aVar.f33019a.put(cVar, cVar);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:74:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0169  */
    /* JADX WARN: Code duplicated, block: B:90:0x0172 A[SYNTHETIC] */
    public final boolean d(rh.b bVar, t tVar, g0 g0Var, boolean z2, boolean z8, boolean z10) {
        t tVar2;
        t tVar3;
        t tVar4;
        boolean zC;
        w wVar;
        u uVar = this;
        g0 g0Var2 = g0Var;
        h hVar = tVar.f32213a;
        boolean z11 = hVar instanceof r0;
        a aVar = uVar.f32243a;
        int i4 = 0;
        boolean z12 = true;
        if (z11) {
            n0 n0Var = tVar.f32215c;
            if (n0Var == null || n0Var.e()) {
                n0 n0Var2 = tVar.f32215c;
                if (n0Var2 == null || n0Var2.f()) {
                    g0Var2.a(tVar, null);
                    return true;
                }
                g0Var2.a(new t(tVar, hVar, r.f32284e), null);
            } else {
                z12 = z2;
            }
            n0 n0Var3 = tVar.f32215c;
            if (n0Var3 == null || n0Var3.f()) {
                return z12;
            }
            boolean zD = z12;
            while (i4 < tVar.f32215c.h()) {
                if (tVar.f32215c.d(i4) != Integer.MAX_VALUE) {
                    zD = uVar.d(bVar, new t(tVar, (h) ((ArrayList) aVar.f32204c).get(tVar.f32215c.d(i4)), tVar.f32215c.c(i4)), g0Var2, zD, z8, z10);
                }
                i4++;
            }
            return zD;
        }
        if (!hVar.f32251d && (!z2 || !tVar.f32289g)) {
            g0Var2.a(tVar, null);
        }
        boolean zD2 = z2;
        int i10 = 0;
        while (i10 < hVar.f32252e.size()) {
            g1 g1VarC = hVar.c(i10);
            int iA = g1VarC.a();
            if (iA == 10) {
                throw new UnsupportedOperationException("Precedence predicates are not supported in lexers.");
            }
            switch (iA) {
                case 1:
                    tVar3 = new t(tVar, g1VarC.f32246a);
                    tVar2 = tVar3;
                    if (tVar2 != null) {
                        zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                    }
                    i10++;
                    uVar = this;
                    g0Var2 = g0Var;
                    i4 = 0;
                    break;
                case 2:
                case 5:
                case 7:
                    if (z10 && g1VarC.d(-1, 1114111)) {
                        tVar3 = new t(tVar, g1VarC.f32246a);
                        tVar2 = tVar3;
                    } else {
                        tVar2 = null;
                    }
                    if (tVar2 != null) {
                        zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                    }
                    i10++;
                    uVar = this;
                    g0Var2 = g0Var;
                    i4 = 0;
                    break;
                case 3:
                    tVar4 = new t(tVar, g1VarC.f32246a, b1.i(tVar.f32215c, ((s0) g1VarC).f32287d.f32249b));
                    tVar2 = tVar4;
                    if (tVar2 != null) {
                        zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                    }
                    i10++;
                    uVar = this;
                    g0Var2 = g0Var;
                    i4 = 0;
                    break;
                case 4:
                    m0 m0Var = (m0) g1VarC;
                    g0Var2.f32239f = true;
                    int i11 = m0Var.f32268c;
                    int i12 = m0Var.f32269d;
                    ni.a aVar2 = uVar.f32291d;
                    if (z8) {
                        int i13 = uVar.f32294g;
                        int i14 = uVar.f32293f;
                        int i15 = bVar.f31634b;
                        try {
                            e(bVar);
                            zC = aVar2.c(i11, i12);
                            uVar.f32294g = i13;
                            uVar.f32293f = i14;
                            bVar.f31634b = i15;
                        } catch (Throwable th2) {
                            uVar.f32294g = i13;
                            uVar.f32293f = i14;
                            bVar.f31634b = i15;
                            throw th2;
                        }
                    } else {
                        zC = aVar2.c(i11, i12);
                    }
                    if (zC) {
                        tVar3 = new t(tVar, g1VarC.f32246a);
                        tVar2 = tVar3;
                    } else {
                        tVar2 = null;
                    }
                    if (tVar2 != null) {
                        zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                    }
                    i10++;
                    uVar = this;
                    g0Var2 = g0Var;
                    i4 = 0;
                    break;
                case 6:
                    n0 n0Var4 = tVar.f32215c;
                    if (n0Var4 == null || n0Var4.e()) {
                        w wVar2 = tVar.f32288f;
                        v vVar = ((v[]) aVar.f32210i)[((j) g1VarC).f32262d];
                        if (wVar2 == null) {
                            v[] vVarArr = new v[1];
                            vVarArr[i4] = vVar;
                            wVar = new w(vVarArr);
                        } else {
                            v[] vVarArr2 = wVar2.f32299a;
                            v[] vVarArr3 = (v[]) Arrays.copyOf(vVarArr2, vVarArr2.length + 1);
                            vVarArr3[vVarArr3.length - 1] = vVar;
                            wVar = new w(vVarArr3);
                        }
                        tVar4 = new t(tVar, g1VarC.f32246a, wVar);
                        tVar2 = tVar4;
                        if (tVar2 != null) {
                            zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                        }
                        i10++;
                        uVar = this;
                        g0Var2 = g0Var;
                        i4 = 0;
                    } else {
                        tVar3 = new t(tVar, g1VarC.f32246a);
                        tVar2 = tVar3;
                        if (tVar2 != null) {
                            zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                        }
                        i10++;
                        uVar = this;
                        g0Var2 = g0Var;
                        i4 = 0;
                    }
                    break;
                default:
                    tVar2 = null;
                    if (tVar2 != null) {
                        zD2 = uVar.d(bVar, tVar2, g0Var2, zD2, z8, z10);
                    }
                    i10++;
                    uVar = this;
                    g0Var2 = g0Var;
                    i4 = 0;
                    break;
            }
        }
        return zD2;
    }

    public final void e(rh.b bVar) {
        if (bVar.a(1) == 10) {
            this.f32293f++;
            this.f32294g = 0;
        } else {
            this.f32294g++;
        }
        int i4 = bVar.f31633a;
        int i10 = bVar.f31634b;
        if (i4 - i10 == 0) {
            throw new IllegalStateException("cannot consume EOF");
        }
        bVar.f31634b = i10 + 1;
    }

    public final int f(rh.b bVar, th.c cVar) throws Throwable {
        int i4;
        int i10;
        th.c cVarC;
        int i11;
        b bVar2;
        boolean z2;
        b bVar3;
        int i12;
        u uVar = this;
        rh.b bVar4 = bVar;
        th.c cVar2 = cVar;
        boolean z8 = cVar2.f33029d;
        androidx.datastore.preferences.protobuf.k kVar = uVar.j;
        if (z8) {
            kVar.f1323b = bVar4.f31634b;
            kVar.f1324c = uVar.f32293f;
            kVar.f1325d = uVar.f32294g;
            kVar.f1326e = cVar2;
        }
        boolean z10 = true;
        int iA = bVar4.a(1);
        while (true) {
            th.c[] cVarArr = cVar2.f33028c;
            th.c cVar3 = (cVarArr == null || iA < 0 || iA > 127) ? null : cVarArr[iA];
            th.c cVar4 = g.f32242c;
            if (cVar3 == null) {
                g0 g0Var = new g0();
                ArrayList arrayList = cVar2.f33027b.f32236c;
                int size = arrayList.size();
                int i13 = 0;
                int i14 = 0;
                while (i14 < size) {
                    i14++;
                    b bVar5 = (b) arrayList.get(i14);
                    int i15 = bVar5.f32214b;
                    h hVar = bVar5.f32213a;
                    boolean z11 = i15 == i13 ? z10 : false;
                    if (z11 && ((t) bVar5).f32289g) {
                        i13 = i13;
                    } else {
                        int size2 = hVar.f32252e.size();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= size2) {
                                i11 = size;
                                i13 = i13;
                                break;
                            }
                            g1 g1VarC = hVar.c(i16);
                            i11 = size;
                            h hVar2 = g1VarC.d(iA, 1114111) ? g1VarC.f32246a : null;
                            if (hVar2 != null) {
                                t tVar = (t) bVar5;
                                g0 g0Var2 = g0Var;
                                w wVar = tVar.f32288f;
                                if (wVar != null) {
                                    z2 = z11;
                                    int i17 = bVar4.f31634b - uVar.f32292e;
                                    v[] vVarArr = wVar.f32299a;
                                    bVar3 = bVar5;
                                    int i18 = 0;
                                    v[] vVarArr2 = null;
                                    while (i18 < vVarArr.length) {
                                        if (!vVarArr[i18].b() || (vVarArr[i18] instanceof z)) {
                                            i12 = i18;
                                        } else {
                                            if (vVarArr2 == null) {
                                                vVarArr2 = (v[]) vVarArr.clone();
                                            }
                                            i12 = i18;
                                            vVarArr2[i12] = new z(i17, vVarArr[i12]);
                                        }
                                        i18 = i12 + 1;
                                    }
                                    wVar = vVarArr2 == null ? wVar : new w(vVarArr2);
                                } else {
                                    z2 = z11;
                                    bVar3 = bVar5;
                                }
                                boolean z12 = iA == -1;
                                t tVar2 = new t(tVar, hVar2, wVar);
                                g0Var = g0Var2;
                                z11 = z2;
                                uVar = this;
                                bVar4 = bVar;
                                bVar2 = bVar3;
                                if (uVar.d(bVar4, tVar2, g0Var, z11, true, z12)) {
                                    i13 = bVar2.f32214b;
                                    break;
                                }
                            } else {
                                bVar2 = bVar5;
                            }
                            i16++;
                            bVar5 = bVar2;
                            i13 = i13;
                            size = i11;
                            size2 = size2;
                        }
                        size = i11;
                    }
                    z10 = true;
                }
                if (g0Var.f32236c.isEmpty()) {
                    if (!g0Var.f32239f) {
                        b(cVar2, iA, cVar4);
                    }
                    cVarC = cVar4;
                    i4 = 0;
                } else {
                    boolean z13 = g0Var.f32239f;
                    i4 = 0;
                    g0Var.f32239f = false;
                    cVarC = uVar.c(g0Var);
                    if (!z13) {
                        b(cVar2, iA, cVarC);
                    }
                }
                cVar2 = cVarC;
            } else {
                i4 = 0;
                cVar2 = cVar3;
            }
            if (cVar2 == cVar4) {
                break;
            }
            if (iA != -1) {
                e(bVar);
            }
            if (cVar2.f33029d) {
                kVar.f1323b = bVar4.f31634b;
                kVar.f1324c = uVar.f32293f;
                kVar.f1325d = uVar.f32294g;
                kVar.f1326e = cVar2;
                if (iA == -1) {
                    break;
                }
            }
            iA = bVar4.a(1);
            z10 = true;
        }
        th.c cVar5 = (th.c) kVar.f1326e;
        ni.a aVar = uVar.f32291d;
        if (cVar5 == null) {
            if (iA == -1 && bVar4.f31634b == uVar.f32292e) {
                return -1;
            }
            throw new rh.i(aVar, bVar4, uVar.f32292e);
        }
        w wVar2 = cVar5.f33031f;
        int i19 = uVar.f32292e;
        int i20 = kVar.f1323b;
        int i21 = kVar.f1324c;
        int i22 = kVar.f1325d;
        bVar4.f31634b = i20;
        uVar.f32293f = i21;
        uVar.f32294g = i22;
        if (wVar2 != null) {
            try {
                v[] vVarArr3 = wVar2.f32299a;
                int length = vVarArr3.length;
                int i23 = i4;
                int i24 = i23;
                while (i23 < length) {
                    try {
                        v vVar = vVarArr3[i23];
                        if (vVar instanceof z) {
                            int i25 = ((z) vVar).f32308a + i19;
                            bVar4.f31634b = i25;
                            vVar = ((z) vVar).f32309b;
                            i24 = i25 != i20 ? 1 : i4;
                        } else if (vVar.b()) {
                            bVar4.f31634b = i20;
                        }
                        vVar.a(aVar);
                        i23++;
                    } catch (Throwable th2) {
                        th = th2;
                        i10 = i24;
                        if (i10 != 0) {
                            bVar4.f31634b = i20;
                        }
                        throw th;
                    }
                }
                if (i24 != 0) {
                    bVar4.f31634b = i20;
                }
            } catch (Throwable th3) {
                th = th3;
                i10 = i4;
            }
        }
        return ((th.c) kVar.f1326e).f33030e;
    }

    public final int g(rh.b bVar, int i4) {
        this.f32296i = i4;
        bVar.getClass();
        this.f32292e = bVar.f31634b;
        androidx.datastore.preferences.protobuf.k kVar = this.j;
        kVar.f1323b = -1;
        kVar.f1324c = 0;
        kVar.f1325d = -1;
        kVar.f1326e = null;
        th.a aVar = this.f32295h[i4];
        if (aVar.f33020b != null) {
            return f(bVar, aVar.f33020b);
        }
        h hVar = (h) ((ArrayList) this.f32243a.f32206e).get(this.f32296i);
        r rVar = r.f32284e;
        g0 g0Var = new g0();
        int i10 = 0;
        while (i10 < hVar.f32252e.size()) {
            h hVar2 = hVar.c(i10).f32246a;
            i10++;
            d(bVar, new t(hVar2, i10, rVar), g0Var, false, false, false);
        }
        boolean z2 = g0Var.f32239f;
        g0Var.f32239f = false;
        th.c cVarC = c(g0Var);
        if (!z2) {
            this.f32295h[this.f32296i].f33020b = cVarC;
        }
        return f(bVar, cVarC);
    }
}
