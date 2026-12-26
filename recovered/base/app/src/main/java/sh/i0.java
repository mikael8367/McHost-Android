package sh;

import java.security.AccessController;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f32254k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ni.k f32255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final th.a[] f32256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.room.g0 f32257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.gms.common.api.internal.m f32258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public rh.m f32260i;
    public th.a j;

    static {
        String str;
        try {
            str = (String) AccessController.doPrivileged(new h0());
        } catch (SecurityException unused) {
            str = null;
        }
        f32254k = Boolean.parseBoolean(str);
    }

    public i0(ni.k kVar, a aVar, th.a[] aVarArr, oj.a aVar2) {
        super(aVar, aVar2);
        this.f32255d = kVar;
        this.f32256e = aVarArr;
    }

    public static int l(e eVar) {
        uh.d dVar = new uh.d(new int[0]);
        ArrayList arrayList = eVar.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            b bVar = (b) obj;
            if ((bVar.f32216d & (-1073741825)) > 0 || ((bVar.f32213a instanceof r0) && bVar.f32215c.e())) {
                dVar.a(bVar.f32214b);
            }
        }
        if (dVar.g() == 0) {
            return 0;
        }
        if (dVar.e()) {
            throw new RuntimeException("set is empty");
        }
        return ((uh.c) dVar.f33637a.get(0)).f33635a;
    }

    public static int n(e eVar) {
        ArrayList arrayList = eVar.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar = (b) obj;
            if (i4 == 0) {
                i4 = bVar.f32214b;
            } else if (bVar.f32214b != i4) {
                return 0;
            }
        }
        return i4;
    }

    public final int b(int i4, com.google.android.gms.common.api.internal.m mVar, rh.m mVar2) throws Throwable {
        i0 i0Var;
        com.google.android.gms.common.api.internal.m mVar3;
        Throwable th2;
        int i10;
        th.c cVarD;
        this.f32258g = mVar;
        int i11 = mVar.f6020c;
        this.f32259h = i11;
        this.f32260i = mVar2;
        th.a aVar = this.f32256e[i4];
        this.j = aVar;
        try {
            boolean z2 = aVar.f33023e;
            int i12 = -1;
            if (z2) {
                try {
                    uh.b bVar = this.f32255d.f31661f;
                    int i13 = bVar.f33633b;
                    if (i13 == 0) {
                        i10 = -1;
                    } else {
                        int i14 = i13 - 1;
                        if (i14 < 0 || i14 >= i13) {
                            throw new IndexOutOfBoundsException();
                        }
                        i10 = bVar.f33632a[i14];
                    }
                    if (!z2) {
                        throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
                    }
                    cVarD = (i10 < 0 || i10 >= aVar.f33020b.f33028c.length) ? null : aVar.f33020b.f33028c[i10];
                } catch (Throwable th3) {
                    th2 = th3;
                    i0Var = this;
                    mVar3 = mVar;
                    i0Var.f32257f = null;
                    i0Var.j = null;
                    mVar3.g(i11);
                    throw th2;
                }
            } else {
                cVarD = aVar.f33020b;
            }
            if (cVarD == null) {
                if (mVar2 == null) {
                    mVar2 = rh.m.f31665e;
                }
                e eVarI = i(aVar.f33022d, rh.m.f31665e, false);
                if (aVar.f33023e) {
                    aVar.f33020b.f33027b = eVarI;
                    cVarD = d(aVar, new th.c(e(eVarI)));
                    uh.b bVar2 = this.f32255d.f31661f;
                    int i15 = bVar2.f33633b;
                    if (i15 != 0) {
                        int i16 = i15 - 1;
                        if (i16 < 0 || i16 >= i15) {
                            throw new IndexOutOfBoundsException();
                        }
                        i12 = bVar2.f33632a[i16];
                    }
                    aVar.a(i12, cVarD);
                } else {
                    cVarD = d(aVar, new th.c(eVarI));
                    aVar.f33020b = cVarD;
                }
            }
            i0Var = this;
            mVar3 = mVar;
            try {
                int iK = i0Var.k(aVar, cVarD, mVar3, i11, mVar2);
                i0Var.f32257f = null;
                i0Var.j = null;
                mVar3.g(i11);
                return iK;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                i0Var.f32257f = null;
                i0Var.j = null;
                mVar3.g(i11);
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            i0Var = this;
            mVar3 = mVar;
        }
    }

    public final th.c c(th.a aVar, th.c cVar, int i4, th.c cVar2) {
        if (cVar2 == null) {
            return null;
        }
        th.c cVarD = d(aVar, cVar2);
        if (i4 < -1 || i4 > this.f32243a.f32203b) {
            return cVarD;
        }
        synchronized (cVar) {
            try {
                if (cVar.f33028c == null) {
                    cVar.f33028c = new th.c[this.f32243a.f32203b + 2];
                }
                cVar.f33028c[i4 + 1] = cVarD;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVarD;
    }

    public final th.c d(th.a aVar, th.c cVar) {
        if (cVar == g.f32242c) {
            return cVar;
        }
        synchronized (aVar.f33019a) {
            try {
                th.c cVar2 = (th.c) aVar.f33019a.get(cVar);
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar.f33026a = aVar.f33019a.size();
                e eVar = cVar.f33027b;
                if (!eVar.f32234a) {
                    eVar.b(this);
                    e eVar2 = cVar.f33027b;
                    eVar2.f32234a = true;
                    eVar2.f32235b = null;
                }
                aVar.f33019a.put(cVar, cVar);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final e e(e eVar) {
        n0 n0Var;
        z0 z0VarD;
        HashMap map = new HashMap();
        e eVar2 = new e(eVar.D);
        ArrayList arrayList = eVar.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b bVar = (b) obj;
            int i11 = bVar.f32214b;
            h hVar = bVar.f32213a;
            z0 z0Var = bVar.f32217e;
            if (i11 == 1 && (z0VarD = z0Var.d(this.f32255d, this.f32260i)) != null) {
                map.put(Integer.valueOf(hVar.f32249b), bVar.f32215c);
                if (z0VarD != z0Var) {
                    eVar2.a(new b(bVar, hVar, bVar.f32215c, z0VarD), this.f32257f);
                } else {
                    eVar2.a(bVar, this.f32257f);
                }
            }
        }
        int size2 = arrayList.size();
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            b bVar2 = (b) obj2;
            if (bVar2.f32214b != 1 && ((bVar2.f32216d & 1073741824) != 0 || (n0Var = (n0) map.get(Integer.valueOf(bVar2.f32213a.f32249b))) == null || !n0Var.equals(bVar2.f32215c))) {
                eVar2.a(bVar2, this.f32257f);
            }
        }
        return eVar2;
    }

    public final void f(b bVar, e eVar, HashSet hashSet, boolean z2, boolean z8, int i4, boolean z10) {
        h hVar = bVar.f32213a;
        z0 z0Var = bVar.f32217e;
        if (hVar instanceof r0) {
            if (!bVar.f32215c.f()) {
                for (int i10 = 0; i10 < bVar.f32215c.h(); i10++) {
                    if (bVar.f32215c.d(i10) != Integer.MAX_VALUE) {
                        b bVar2 = new b((h) ((ArrayList) this.f32243a.f32204c).get(bVar.f32215c.d(i10)), bVar.f32214b, bVar.f32215c.c(i10), z0Var);
                        bVar2.f32216d = bVar.f32216d;
                        f(bVar2, eVar, hashSet, z2, z8, i4 - 1, z10);
                    } else if (z8) {
                        eVar.a(new b(bVar, bVar.f32213a, r.f32284e, z0Var), this.f32257f);
                    } else {
                        g(bVar, eVar, hashSet, z2, z8, i4, z10);
                    }
                }
                return;
            }
            if (z8) {
                eVar.a(bVar, this.f32257f);
                return;
            }
        }
        g(bVar, eVar, hashSet, z2, z8, i4, z10);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0207  */
    /* JADX WARN: Code duplicated, block: B:109:0x0213  */
    /* JADX WARN: Code duplicated, block: B:125:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x0178  */
    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0195  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(b bVar, e eVar, HashSet hashSet, boolean z2, boolean z8, int i4, boolean z10) {
        g1 g1VarC;
        int i10;
        int i11;
        int iA;
        b bVar2;
        l0 l0Var;
        int i12;
        int i13;
        th.a aVar;
        m0 m0Var;
        b bVar3;
        boolean z11;
        i0 i0Var = this;
        e eVar2 = eVar;
        h hVar = bVar.f32213a;
        z0 z0Var = bVar.f32217e;
        if (!hVar.f32251d) {
            eVar2.a(bVar, i0Var.f32257f);
        }
        int i14 = 0;
        int i15 = 0;
        i0 i0Var2 = i0Var;
        while (i15 < hVar.f32252e.size()) {
            if (i15 != 0 || f32254k || hVar.b() != 10 || !((d1) hVar).f32233k || bVar.f32215c.f() || bVar.f32215c.e()) {
                g1VarC = hVar.c(i15);
                if ((g1VarC instanceof j) && z2) {
                    i10 = 1;
                } else {
                    i10 = i14;
                }
                if (i4 == 0) {
                    i11 = 1;
                } else {
                    i11 = i14;
                }
                iA = g1VarC.a();
                bVar2 = null;
                if (iA != 10) {
                    switch (iA) {
                        case 1:
                            bVar2 = new b(bVar, g1VarC.f32246a, bVar.f32215c, z0Var);
                            break;
                        case 2:
                        case 5:
                        case 7:
                            if (z10 && g1VarC.d(-1, 1)) {
                                bVar2 = new b(bVar, g1VarC.f32246a, bVar.f32215c, z0Var);
                            }
                            break;
                        case 3:
                            s0 s0Var = (s0) g1VarC;
                            bVar2 = new b(bVar, s0Var.f32246a, b1.i(bVar.f32215c, s0Var.f32287d.f32249b), z0Var);
                            break;
                        case 4:
                            m0Var = (m0) g1VarC;
                            if (i10 == 0 || ((z11 = m0Var.f32270e) && (!z11 || i11 == 0))) {
                                bVar3 = new b(bVar, m0Var.f32246a, bVar.f32215c, z0Var);
                            } else if (!z8) {
                                bVar2 = new b(bVar, m0Var.f32246a, bVar.f32215c, z0.b(z0Var, new y0(m0Var.f32268c, m0Var.f32269d, z11)));
                            } else {
                                com.google.android.gms.common.api.internal.m mVar = i0Var2.f32258g;
                                int i16 = mVar.f6020c;
                                mVar.g(i0Var2.f32259h);
                                i0Var2.f32258g.g(i16);
                                bVar3 = new b(bVar, m0Var.f32246a, bVar.f32215c, z0Var);
                            }
                            bVar2 = bVar3;
                            break;
                        case 6:
                            bVar2 = new b(bVar, ((j) g1VarC).f32246a, bVar.f32215c, z0Var);
                            break;
                    }
                } else {
                    l0Var = (l0) g1VarC;
                    int i17 = l0Var.f32267c;
                    if (i10 != 0 || i11 == 0) {
                        bVar2 = new b(bVar, l0Var.f32246a, bVar.f32215c, z0Var);
                    } else if (z8) {
                        com.google.android.gms.common.api.internal.m mVar2 = i0Var2.f32258g;
                        int i18 = mVar2.f6020c;
                        mVar2.g(i0Var2.f32259h);
                        boolean zJ = i0Var2.f32255d.j(i17);
                        i0Var2.f32258g.g(i18);
                        if (zJ) {
                            bVar2 = new b(bVar, l0Var.f32246a, bVar.f32215c, z0Var);
                        }
                    } else {
                        bVar2 = new b(bVar, l0Var.f32246a, bVar.f32215c, z0.b(z0Var, new x0(i17)));
                    }
                }
                if (bVar2 == null) {
                    if (hVar instanceof r0) {
                        aVar = i0Var2.j;
                        if (aVar != null && aVar.f33023e && ((s) g1VarC).f32285c == aVar.f33022d.f32250c) {
                            bVar2.f32216d |= 1073741824;
                        }
                        bVar2.f32216d++;
                        if (!hashSet.add(bVar2)) {
                            eVar2.C = true;
                            i13 = i4 - 1;
                            i12 = i13;
                            i0Var2.f(bVar2, eVar2, hashSet, i10, z8, i12, z10);
                        }
                    } else if (!g1VarC.b() || hashSet.add(bVar2)) {
                        if ((g1VarC instanceof s0) || i4 < 0) {
                            i12 = i4;
                        } else {
                            i13 = i4 + 1;
                            i12 = i13;
                        }
                        i0Var2.f(bVar2, eVar2, hashSet, i10, z8, i12, z10);
                    }
                }
            } else {
                int iH = bVar.f32215c.h();
                int i19 = i14;
                while (true) {
                    a aVar2 = i0Var2.f32243a;
                    if (i19 >= iH) {
                        o oVar = (o) ((ArrayList) aVar2.f32204c).get(((p) hVar.c(i14).f32246a).j.f32249b);
                        int i20 = i14;
                        while (true) {
                            if (i20 < iH) {
                                h hVar2 = (h) ((ArrayList) aVar2.f32204c).get(bVar.f32215c.d(i20));
                                if (hVar2.f32252e.size() == 1 && hVar2.c(i14).b()) {
                                    h hVar3 = hVar2.c(i14).f32246a;
                                    if ((hVar2.b() == 8 && hVar3 == hVar) || hVar2 == oVar || hVar3 == oVar) {
                                        i14 = 0;
                                    } else if (hVar3.b() == 8 && hVar3.f32252e.size() == 1) {
                                        i14 = 0;
                                        if (!hVar3.c(0).b() || hVar3.c(0).f32246a != hVar) {
                                        }
                                    } else {
                                        i14 = 0;
                                    }
                                    i20++;
                                }
                            }
                        }
                    } else if (((h) ((ArrayList) aVar2.f32204c).get(bVar.f32215c.d(i19))).f32250c == hVar.f32250c) {
                        i19++;
                    }
                    g1VarC = hVar.c(i15);
                    if (g1VarC instanceof j) {
                        i10 = i14;
                    } else {
                        i10 = i14;
                    }
                    if (i4 == 0) {
                        i11 = 1;
                    } else {
                        i11 = i14;
                    }
                    iA = g1VarC.a();
                    bVar2 = null;
                    if (iA != 10) {
                        switch (iA) {
                            case 1:
                                bVar2 = new b(bVar, g1VarC.f32246a, bVar.f32215c, z0Var);
                                break;
                            case 2:
                            case 5:
                            case 7:
                                if (z10) {
                                    bVar2 = new b(bVar, g1VarC.f32246a, bVar.f32215c, z0Var);
                                }
                                break;
                            case 3:
                                s0 s0Var2 = (s0) g1VarC;
                                bVar2 = new b(bVar, s0Var2.f32246a, b1.i(bVar.f32215c, s0Var2.f32287d.f32249b), z0Var);
                                break;
                            case 4:
                                m0Var = (m0) g1VarC;
                                if (i10 == 0) {
                                    bVar3 = new b(bVar, m0Var.f32246a, bVar.f32215c, z0Var);
                                    bVar2 = bVar3;
                                } else {
                                    bVar3 = new b(bVar, m0Var.f32246a, bVar.f32215c, z0Var);
                                    bVar2 = bVar3;
                                }
                                break;
                            case 6:
                                bVar2 = new b(bVar, ((j) g1VarC).f32246a, bVar.f32215c, z0Var);
                                break;
                        }
                    } else {
                        l0Var = (l0) g1VarC;
                        int i110 = l0Var.f32267c;
                        if (i10 != 0) {
                            bVar2 = new b(bVar, l0Var.f32246a, bVar.f32215c, z0Var);
                        } else {
                            bVar2 = new b(bVar, l0Var.f32246a, bVar.f32215c, z0Var);
                        }
                    }
                    if (bVar2 == null) {
                        if (hVar instanceof r0) {
                            aVar = i0Var2.j;
                            if (aVar != null) {
                                bVar2.f32216d |= 1073741824;
                            }
                            bVar2.f32216d++;
                            if (!hashSet.add(bVar2)) {
                                eVar2.C = true;
                                i13 = i4 - 1;
                                i12 = i13;
                                i0Var2.f(bVar2, eVar2, hashSet, i10, z8, i12, z10);
                            }
                        } else {
                            if (!g1VarC.b()) {
                            }
                            if (g1VarC instanceof s0) {
                            }
                            i12 = i4;
                            i0Var2.f(bVar2, eVar2, hashSet, i10, z8, i12, z10);
                        }
                    }
                }
            }
            i15++;
            i0Var2 = this;
            eVar2 = eVar;
            i14 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0154 A[LOOP:6: B:76:0x0152->B:77:0x0154, LOOP_END] */
    public final e h(e eVar, int i4, boolean z2) {
        a aVar;
        int size;
        int i10;
        boolean z8 = z2;
        if (this.f32257f == null) {
            androidx.room.g0 g0Var = new androidx.room.g0();
            g0Var.f1618a = new LinkedHashMap();
            this.f32257f = g0Var;
        }
        e eVar2 = new e(z8);
        ArrayList arrayList = eVar.f32236c;
        int size2 = arrayList.size();
        int i11 = 0;
        ArrayList arrayList2 = null;
        while (true) {
            aVar = this.f32243a;
            if (i11 >= size2) {
                break;
            }
            Object obj = arrayList.get(i11);
            i11++;
            b bVar = (b) obj;
            h hVar = bVar.f32213a;
            if (!(hVar instanceof r0)) {
                int size3 = hVar.f32252e.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    g1 g1VarC = bVar.f32213a.c(i12);
                    h hVar2 = g1VarC.d(i4, aVar.f32203b) ? g1VarC.f32246a : null;
                    if (hVar2 != null) {
                        eVar2.a(new b(bVar, hVar2, bVar.f32215c, bVar.f32217e), this.f32257f);
                    }
                }
            } else if (z8 || i4 == -1) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(bVar);
            }
        }
        ArrayList arrayList3 = eVar2.f32236c;
        e eVar3 = (arrayList2 != null || i4 == -1 || (arrayList3.size() != 1 && n(eVar2) == 0)) ? null : eVar2;
        if (eVar3 == null) {
            e eVar4 = new e(z8);
            HashSet hashSet = new HashSet();
            boolean z10 = i4 == -1;
            int size4 = arrayList3.size();
            for (int i13 = 0; i13 < size4; i13++) {
                f((b) arrayList3.get(i13), eVar4, hashSet, false, z8, 0, z10);
                z8 = z2;
            }
            eVar3 = eVar4;
        }
        ArrayList arrayList4 = eVar3.f32236c;
        if (i4 == -1) {
            boolean z11 = eVar3 == eVar2;
            int size5 = arrayList4.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj2 = arrayList4.get(i14);
                i14++;
                if (!(((b) obj2).f32213a instanceof r0)) {
                    e eVar5 = new e(eVar3.D);
                    int size6 = arrayList4.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        Object obj3 = arrayList4.get(i15);
                        i15++;
                        b bVar2 = (b) obj3;
                        h hVar3 = bVar2.f32213a;
                        if (hVar3 instanceof r0) {
                            eVar5.a(bVar2, this.f32257f);
                        } else if (z11 && hVar3.f32251d && aVar.c(hVar3).d(-2)) {
                            eVar5.a(new b(bVar2, ((r0[]) aVar.f32208g)[bVar2.f32213a.f32250c], bVar2.f32215c, bVar2.f32217e), this.f32257f);
                        }
                    }
                    eVar3 = eVar5;
                    break;
                }
            }
        }
        ArrayList arrayList5 = eVar3.f32236c;
        if (arrayList2 != null) {
            if (z2) {
                int size7 = arrayList5.size();
                int i16 = 0;
                while (true) {
                    if (i16 < size7) {
                        Object obj4 = arrayList5.get(i16);
                        i16++;
                        if (((b) obj4).f32213a instanceof r0) {
                        }
                    } else {
                        size = arrayList2.size();
                        i10 = 0;
                        while (i10 < size) {
                            Object obj5 = arrayList2.get(i10);
                            i10++;
                            eVar3.a((b) obj5, this.f32257f);
                        }
                    }
                }
            } else {
                size = arrayList2.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj6 = arrayList2.get(i10);
                    i10++;
                    eVar3.a((b) obj6, this.f32257f);
                }
            }
        }
        if (arrayList5.isEmpty()) {
            return null;
        }
        return eVar3;
    }

    public final e i(h hVar, rh.m mVar, boolean z2) {
        b1 b1VarA = n0.a(this.f32243a, mVar);
        e eVar = new e(z2);
        int i4 = 0;
        while (i4 < hVar.f32252e.size()) {
            int i10 = i4 + 1;
            f(new b(hVar.c(i4).f32246a, i10, b1VarA), eVar, new HashSet(), true, z2, 0, false);
            i4 = i10;
        }
        return eVar;
    }

    public final BitSet j(th.b[] bVarArr, rh.m mVar) {
        BitSet bitSet = new BitSet();
        for (th.b bVar : bVarArr) {
            z0 z0Var = bVar.f33024a;
            int i4 = bVar.f33025b;
            if (z0Var == u0.f32297a) {
                bitSet.set(i4);
            } else if (z0Var.c(this.f32255d, mVar)) {
                bitSet.set(i4);
            }
        }
        return bitSet;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:227:0x019c A[EDGE_INSN: B:227:0x019c->B:75:0x019c BREAK  A[LOOP:8: B:58:0x0155->B:74:0x0197], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x017d  */
    /* JADX WARN: Code duplicated, block: B:67:0x017f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01da  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    public final int k(th.a aVar, th.c cVar, com.google.android.gms.common.api.internal.m mVar, int i4, rh.m mVar2) {
        rh.o oVar;
        boolean z2;
        e eVarH;
        int iN;
        int iNextSetBit;
        boolean z8;
        e eVar;
        th.c cVarC;
        int size;
        e eVar2;
        BitSet bitSet;
        z0[] z0VarArr;
        ArrayList arrayList;
        int size2;
        int i10;
        u0 u0Var;
        int i11;
        int i12;
        z0[] z0VarArr2;
        int i13;
        ArrayList arrayList2;
        int i14;
        boolean z10;
        z0[] z0VarArr3;
        th.b[] bVarArr;
        z0 z0Var;
        z0 z0Var2;
        b bVar;
        z0 z0Var3;
        z0 z0Var4;
        z0[] z0VarArr4;
        z0 z0Var5;
        int i15;
        ni.k kVar = this.f32255d;
        rh.o oVar2 = kVar.f31673a;
        boolean z11 = true;
        int iA = mVar.a(1);
        th.c cVar2 = cVar;
        while (true) {
            th.c[] cVarArr = cVar2.f33028c;
            th.c cVar3 = (cVarArr == null || (i15 = iA + 1) < 0 || i15 >= cVarArr.length) ? null : cVarArr[i15];
            th.c cVar4 = g.f32242c;
            int i16 = 0;
            if (cVar3 == null) {
                e eVarH2 = h(cVar2.f33027b, iA, false);
                if (eVarH2 == null) {
                    c(aVar, cVar2, iA, cVar4);
                    oVar = oVar2;
                    cVarC = cVar4;
                } else {
                    ArrayList arrayList3 = eVarH2.f32236c;
                    th.c cVar5 = new th.c(eVarH2);
                    int iN2 = n(eVarH2);
                    if (iN2 != 0) {
                        cVar5.f33029d = z11;
                        cVar5.f33027b.f32237d = iN2;
                        cVar5.f33030e = iN2;
                    } else {
                        int size3 = arrayList3.size();
                        while (true) {
                            if (i16 < size3) {
                                Object obj = arrayList3.get(i16);
                                i16++;
                                if (!(((b) obj).f32213a instanceof r0)) {
                                    ArrayList arrayListA = s.f0.a(eVarH2);
                                    int size4 = arrayListA.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size4) {
                                            Object obj2 = arrayListA.get(i17);
                                            i17++;
                                            oVar = oVar2;
                                            int iCardinality = ((BitSet) obj2).cardinality();
                                            ArrayList arrayList4 = arrayListA;
                                            if (iCardinality > 1) {
                                                HashMap map = new HashMap();
                                                int size5 = arrayList3.size();
                                                int i18 = 0;
                                                while (i18 < size5) {
                                                    Object obj3 = arrayList3.get(i18);
                                                    i18++;
                                                    b bVar2 = (b) obj3;
                                                    int i19 = size5;
                                                    BitSet bitSet2 = (BitSet) map.get(bVar2.f32213a);
                                                    if (bitSet2 == null) {
                                                        bitSet2 = new BitSet();
                                                        map.put(bVar2.f32213a, bitSet2);
                                                    }
                                                    bitSet2.set(bVar2.f32214b);
                                                    size5 = i19;
                                                    eVarH2 = eVarH2;
                                                }
                                                eVar = eVarH2;
                                                Iterator it = map.values().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((BitSet) it.next()).cardinality() == 1) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                arrayListA = arrayList4;
                                                oVar2 = oVar;
                                            }
                                        }
                                        if (cVar5.f33029d && cVar5.f33027b.f32239f) {
                                            size = this.f32243a.a(aVar.f33021c).f32252e.size();
                                            eVar2 = cVar5.f33027b;
                                            if (eVar2.f32237d != 0) {
                                                bitSet = new BitSet();
                                                bitSet.set(eVar2.f32237d);
                                            } else {
                                                bitSet = eVar2.f32238e;
                                            }
                                            z0VarArr = new z0[size + 1];
                                            arrayList = cVar5.f33027b.f32236c;
                                            size2 = arrayList.size();
                                            i10 = 0;
                                            while (true) {
                                                u0Var = u0.f32297a;
                                                if (i10 >= size2) {
                                                    break;
                                                }
                                                Object obj4 = arrayList.get(i10);
                                                i10++;
                                                ArrayList arrayList5 = arrayList;
                                                bVar = (b) obj4;
                                                int i20 = size2;
                                                if (bitSet.get(bVar.f32214b)) {
                                                    int i21 = bVar.f32214b;
                                                    z0Var3 = z0VarArr[i21];
                                                    z0Var4 = bVar.f32217e;
                                                    z0Var5 = u0Var;
                                                    z0Var5 = u0Var;
                                                    if (z0Var3 == null) {
                                                        z0Var5 = z0Var4;
                                                    } else if (z0Var4 == null) {
                                                        z0Var5 = z0Var3;
                                                    } else if (z0Var3 != u0Var && z0Var4 != u0Var) {
                                                        v0 v0Var = new v0(z0Var3, z0Var4);
                                                        z0VarArr4 = v0Var.f32298a;
                                                        z0Var5 = v0Var;
                                                        if (z0VarArr4.length == 1) {
                                                            z0Var5 = z0VarArr4[0];
                                                        }
                                                    }
                                                    z0VarArr[i21] = z0Var5;
                                                }
                                                size2 = i20;
                                                arrayList = arrayList5;
                                            }
                                            i11 = 0;
                                            for (i12 = 1; i12 <= size; i12++) {
                                                z0Var2 = z0VarArr[i12];
                                                if (z0Var2 == null) {
                                                    z0VarArr[i12] = u0Var;
                                                } else if (z0Var2 != u0Var) {
                                                    i11++;
                                                }
                                            }
                                            if (i11 == 0) {
                                                z0VarArr2 = null;
                                            } else {
                                                z0VarArr2 = z0VarArr;
                                            }
                                            if (z0VarArr2 != null) {
                                                arrayList2 = new ArrayList();
                                                i14 = 1;
                                                z10 = false;
                                                for (z0VarArr3 = z0VarArr2; i14 < z0VarArr3.length; z0VarArr3 = z0VarArr3) {
                                                    z0Var = z0VarArr3[i14];
                                                    if (bitSet == null && bitSet.get(i14)) {
                                                        th.b bVar3 = new th.b();
                                                        bVar3.f33025b = i14;
                                                        bVar3.f33024a = z0Var;
                                                        arrayList2.add(bVar3);
                                                    }
                                                    if (z0Var != u0Var) {
                                                        z10 = true;
                                                    }
                                                    i14++;
                                                }
                                                if (z10) {
                                                    i13 = 0;
                                                    bVarArr = (th.b[]) arrayList2.toArray(new th.b[0]);
                                                } else {
                                                    i13 = 0;
                                                    bVarArr = null;
                                                }
                                                cVar5.f33033h = bVarArr;
                                                cVar5.f33030e = i13;
                                            } else {
                                                i13 = 0;
                                                cVar5.f33030e = bitSet.nextSetBit(0);
                                            }
                                            if (cVar5.f33033h != null) {
                                                cVar5.f33030e = i13;
                                            }
                                        }
                                        cVarC = c(aVar, cVar2, iA, cVar5);
                                    }
                                }
                            } else {
                                oVar = oVar2;
                                eVar = eVarH2;
                            }
                            e eVar3 = cVar5.f33027b;
                            ArrayList arrayListA2 = s.f0.a(eVar);
                            BitSet bitSet3 = new BitSet();
                            int size6 = arrayListA2.size();
                            int i22 = 0;
                            while (i22 < size6) {
                                Object obj5 = arrayListA2.get(i22);
                                i22++;
                                bitSet3.or((BitSet) obj5);
                            }
                            eVar3.f32238e = bitSet3;
                            cVar5.f33032g = true;
                            cVar5.f33029d = true;
                            cVar5.f33030e = cVar5.f33027b.f32238e.nextSetBit(0);
                            if (cVar5.f33029d) {
                                size = this.f32243a.a(aVar.f33021c).f32252e.size();
                                eVar2 = cVar5.f33027b;
                                if (eVar2.f32237d != 0) {
                                    bitSet = new BitSet();
                                    bitSet.set(eVar2.f32237d);
                                } else {
                                    bitSet = eVar2.f32238e;
                                }
                                z0VarArr = new z0[size + 1];
                                arrayList = cVar5.f33027b.f32236c;
                                size2 = arrayList.size();
                                i10 = 0;
                                while (true) {
                                    u0Var = u0.f32297a;
                                    if (i10 >= size2) {
                                        break;
                                        break;
                                    }
                                    Object obj6 = arrayList.get(i10);
                                    i10++;
                                    ArrayList arrayList6 = arrayList;
                                    bVar = (b) obj6;
                                    int i23 = size2;
                                    if (bitSet.get(bVar.f32214b)) {
                                        int i24 = bVar.f32214b;
                                        z0Var3 = z0VarArr[i24];
                                        z0Var4 = bVar.f32217e;
                                        z0Var5 = u0Var;
                                        z0Var5 = u0Var;
                                        if (z0Var3 == null) {
                                            z0Var5 = z0Var4;
                                        } else if (z0Var4 == null) {
                                            z0Var5 = z0Var3;
                                        } else if (z0Var3 != u0Var) {
                                            v0 v0Var2 = new v0(z0Var3, z0Var4);
                                            z0VarArr4 = v0Var2.f32298a;
                                            z0Var5 = v0Var2;
                                            if (z0VarArr4.length == 1) {
                                                z0Var5 = z0VarArr4[0];
                                            }
                                        }
                                        z0VarArr[i24] = z0Var5;
                                    }
                                    size2 = i23;
                                    arrayList = arrayList6;
                                }
                                i11 = 0;
                                while (i12 <= size) {
                                    z0Var2 = z0VarArr[i12];
                                    if (z0Var2 == null) {
                                        z0VarArr[i12] = u0Var;
                                    } else if (z0Var2 != u0Var) {
                                        i11++;
                                    }
                                }
                                if (i11 == 0) {
                                    z0VarArr2 = null;
                                } else {
                                    z0VarArr2 = z0VarArr;
                                }
                                if (z0VarArr2 != null) {
                                    arrayList2 = new ArrayList();
                                    i14 = 1;
                                    z10 = false;
                                    while (i14 < z0VarArr3.length) {
                                        z0Var = z0VarArr3[i14];
                                        if (bitSet == null) {
                                        }
                                        if (z0Var != u0Var) {
                                            z10 = true;
                                        }
                                        i14++;
                                    }
                                    if (z10) {
                                        i13 = 0;
                                        bVarArr = null;
                                    } else {
                                        i13 = 0;
                                        bVarArr = (th.b[]) arrayList2.toArray(new th.b[0]);
                                    }
                                    cVar5.f33033h = bVarArr;
                                    cVar5.f33030e = i13;
                                } else {
                                    i13 = 0;
                                    cVar5.f33030e = bitSet.nextSetBit(0);
                                }
                                if (cVar5.f33033h != null) {
                                    cVar5.f33030e = i13;
                                }
                            }
                            cVarC = c(aVar, cVar2, iA, cVar5);
                        }
                    }
                    oVar = oVar2;
                    if (cVar5.f33029d) {
                        size = this.f32243a.a(aVar.f33021c).f32252e.size();
                        eVar2 = cVar5.f33027b;
                        if (eVar2.f32237d != 0) {
                            bitSet = new BitSet();
                            bitSet.set(eVar2.f32237d);
                        } else {
                            bitSet = eVar2.f32238e;
                        }
                        z0VarArr = new z0[size + 1];
                        arrayList = cVar5.f33027b.f32236c;
                        size2 = arrayList.size();
                        i10 = 0;
                        while (true) {
                            u0Var = u0.f32297a;
                            if (i10 >= size2) {
                                break;
                                break;
                            }
                            Object obj7 = arrayList.get(i10);
                            i10++;
                            ArrayList arrayList7 = arrayList;
                            bVar = (b) obj7;
                            int i25 = size2;
                            if (bitSet.get(bVar.f32214b)) {
                                int i26 = bVar.f32214b;
                                z0Var3 = z0VarArr[i26];
                                z0Var4 = bVar.f32217e;
                                z0Var5 = u0Var;
                                z0Var5 = u0Var;
                                if (z0Var3 == null) {
                                    z0Var5 = z0Var4;
                                } else if (z0Var4 == null) {
                                    z0Var5 = z0Var3;
                                } else if (z0Var3 != u0Var) {
                                    v0 v0Var3 = new v0(z0Var3, z0Var4);
                                    z0VarArr4 = v0Var3.f32298a;
                                    z0Var5 = v0Var3;
                                    if (z0VarArr4.length == 1) {
                                        z0Var5 = z0VarArr4[0];
                                    }
                                }
                                z0VarArr[i26] = z0Var5;
                            }
                            size2 = i25;
                            arrayList = arrayList7;
                        }
                        i11 = 0;
                        while (i12 <= size) {
                            z0Var2 = z0VarArr[i12];
                            if (z0Var2 == null) {
                                z0VarArr[i12] = u0Var;
                            } else if (z0Var2 != u0Var) {
                                i11++;
                            }
                        }
                        if (i11 == 0) {
                            z0VarArr2 = null;
                        } else {
                            z0VarArr2 = z0VarArr;
                        }
                        if (z0VarArr2 != null) {
                            arrayList2 = new ArrayList();
                            i14 = 1;
                            z10 = false;
                            while (i14 < z0VarArr3.length) {
                                z0Var = z0VarArr3[i14];
                                if (bitSet == null) {
                                }
                                if (z0Var != u0Var) {
                                    z10 = true;
                                }
                                i14++;
                            }
                            if (z10) {
                                i13 = 0;
                                bVarArr = null;
                            } else {
                                i13 = 0;
                                bVarArr = (th.b[]) arrayList2.toArray(new th.b[0]);
                            }
                            cVar5.f33033h = bVarArr;
                            cVar5.f33030e = i13;
                        } else {
                            i13 = 0;
                            cVar5.f33030e = bitSet.nextSetBit(0);
                        }
                        if (cVar5.f33033h != null) {
                            cVar5.f33030e = i13;
                        }
                    }
                    cVarC = c(aVar, cVar2, iA, cVar5);
                }
                cVar3 = cVarC;
            } else {
                oVar = oVar2;
            }
            if (cVar3 == cVar4) {
                rh.j jVarO = o(i4, mVar, mVar2);
                mVar.g(i4);
                int iM = m(cVar2.f33027b, mVar2);
                if (iM != 0) {
                    return iM;
                }
                throw jVarO;
            }
            if (cVar3.f33032g) {
                BitSet bitSet4 = cVar3.f33027b.f32238e;
                if (cVar3.f33033h != null) {
                    int i27 = mVar.f6020c;
                    if (i27 != i4) {
                        mVar.g(i4);
                    }
                    BitSet bitSetJ = j(cVar3.f33033h, mVar2);
                    z2 = true;
                    if (bitSetJ.cardinality() == 1) {
                        return bitSetJ.nextSetBit(0);
                    }
                    if (i27 != i4) {
                        mVar.g(i27);
                    }
                } else {
                    z2 = true;
                }
                e eVarI = i(aVar.f33022d, mVar2, z2);
                e eVar4 = cVar3.f33027b;
                int i28 = mVar.f6020c;
                if (oVar == null) {
                    throw new NullPointerException("delegates");
                }
                Iterator<E> it2 = oVar.iterator();
                while (it2.hasNext()) {
                    ((rh.a) it2.next()).getClass();
                }
                mVar.g(i4);
                boolean z12 = true;
                int iA2 = mVar.a(1);
                while (true) {
                    eVarH = h(eVarI, iA2, z12);
                    if (eVarH == null) {
                        rh.j jVarO2 = o(i4, mVar, mVar2);
                        mVar.g(i4);
                        int iM2 = m(eVarI, mVar2);
                        if (iM2 != 0) {
                            return iM2;
                        }
                        throw jVarO2;
                    }
                    ArrayList arrayListA3 = s.f0.a(eVarH);
                    iN = n(eVarH);
                    eVarH.f32237d = iN;
                    if (iN != 0) {
                        break;
                    }
                    BitSet bitSet5 = new BitSet();
                    int size7 = arrayListA3.size();
                    int i29 = 0;
                    do {
                        if (i29 >= size7) {
                            iNextSetBit = bitSet5.nextSetBit(0);
                            break;
                        }
                        Object obj8 = arrayListA3.get(i29);
                        i29++;
                        iNextSetBit = 0;
                        bitSet5.set(((BitSet) obj8).nextSetBit(0));
                    } while (bitSet5.cardinality() <= 1);
                    if (iNextSetBit != 0) {
                        iN = iNextSetBit;
                        break;
                    }
                    if (iA2 != -1) {
                        mVar.e();
                        iA2 = mVar.a(1);
                    }
                    eVarI = eVarH;
                    z12 = true;
                }
                if (eVarH.f32237d != 0) {
                    int i30 = mVar.f6020c;
                    if (oVar == null) {
                        throw new NullPointerException("delegates");
                    }
                    Iterator<E> it3 = oVar.iterator();
                    while (it3.hasNext()) {
                        ((rh.a) it3.next()).getClass();
                    }
                    return iN;
                }
                int i31 = mVar.f6020c;
                BitSet bitSet6 = new BitSet();
                ArrayList arrayList8 = eVarH.f32236c;
                int size8 = arrayList8.size();
                int i32 = 0;
                while (i32 < size8) {
                    Object obj9 = arrayList8.get(i32);
                    i32++;
                    bitSet6.set(((b) obj9).f32214b);
                }
                rh.o oVar3 = kVar.f31673a;
                if (oVar3 == null) {
                    throw new NullPointerException("delegates");
                }
                Iterator it4 = oVar3.iterator();
                while (it4.hasNext()) {
                    ((rh.a) it4.next()).getClass();
                }
                return iN;
            }
            if (cVar3.f33029d) {
                if (cVar3.f33033h == null) {
                    return cVar3.f33030e;
                }
                int i33 = mVar.f6020c;
                mVar.g(i4);
                BitSet bitSetJ2 = j(cVar3.f33033h, mVar2);
                int iCardinality2 = bitSetJ2.cardinality();
                if (iCardinality2 == 0) {
                    throw o(i4, mVar, mVar2);
                }
                if (iCardinality2 == 1) {
                    return bitSetJ2.nextSetBit(0);
                }
                e eVar5 = cVar3.f33027b;
                rh.o oVar4 = kVar.f31673a;
                if (oVar4 == null) {
                    throw new NullPointerException("delegates");
                }
                Iterator it5 = oVar4.iterator();
                while (it5.hasNext()) {
                    ((rh.a) it5.next()).getClass();
                }
                return bitSetJ2.nextSetBit(0);
            }
            if (iA != -1) {
                mVar.e();
                z8 = true;
                iA = mVar.a(1);
            } else {
                z8 = true;
            }
            cVar2 = cVar3;
            z11 = z8;
            oVar2 = oVar;
        }
    }

    public final int m(e eVar, rh.m mVar) {
        int iL;
        e eVar2 = new e(eVar.D);
        e eVar3 = new e(eVar.D);
        ArrayList arrayList = eVar.f32236c;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            b bVar = (b) obj;
            z0 z0Var = bVar.f32217e;
            if (z0Var == u0.f32297a) {
                eVar2.a(bVar, null);
            } else if (z0Var.c(this.f32255d, mVar)) {
                eVar2.a(bVar, null);
            } else {
                eVar3.a(bVar, null);
            }
        }
        int iL2 = l(eVar2);
        if (iL2 != 0) {
            return iL2;
        }
        if (eVar3.f32236c.size() <= 0 || (iL = l(eVar3)) == 0) {
            return 0;
        }
        return iL;
    }

    public final rh.j o(int i4, com.google.android.gms.common.api.internal.m mVar, rh.m mVar2) {
        ArrayList arrayList = (ArrayList) mVar.f6018a;
        if (i4 < 0 || i4 >= arrayList.size()) {
            StringBuilder sbD = x8.b.d("token index ", i4, " out of range 0..");
            sbD.append(arrayList.size() - 1);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        return new rh.j(this.f32255d, mVar, (rh.c) arrayList.get(i4), mVar.b(1), mVar2);
    }

    @Override // sh.g
    public final void a() {
    }
}
