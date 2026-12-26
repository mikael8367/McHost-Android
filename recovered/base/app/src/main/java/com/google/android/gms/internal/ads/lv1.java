package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lv1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jw1 f10347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aq0 f10348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public jv1 f10352h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public jv1 f10354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public jv1 f10355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10356m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f10357n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10358o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ps0 f10360q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final og f10345a = new og();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zg f10346b = new zg();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f10359p = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jv1[] f10353i = new jv1[2];
    public final jv1[] j = new jv1[2];

    public lv1(jw1 jw1Var, aq0 aq0Var, ps0 ps0Var) {
        this.f10347c = jw1Var;
        this.f10348d = aq0Var;
        this.f10360q = ps0Var;
    }

    public static vz1 c(oh ohVar, Object obj, long j, zg zgVar, og ogVar) {
        ohVar.o(obj, ogVar);
        ohVar.b(ogVar.f11311c, zgVar, 0L);
        ohVar.e(obj);
        ogVar.f11314f.getClass();
        ohVar.o(obj, ogVar);
        ogVar.f11314f.a(-1);
        return new vz1(obj, -1, j);
    }

    public static final boolean m(jv1[] jv1VarArr, long[] jArr, jv1 jv1Var, long j) {
        for (int i4 = 0; i4 < 2; i4++) {
            jv1 jv1Var2 = jv1VarArr[i4];
            if (jv1Var2 != null) {
                for (jv1 jv1Var3 = jv1Var.f9510m; jv1Var3 != null; jv1Var3 = jv1Var3.f9510m) {
                    if (jv1Var3.equals(jv1Var2)) {
                        return true;
                    }
                }
                if (jv1Var2.equals(jv1Var)) {
                    long j10 = jArr[i4];
                    if (j10 == Long.MIN_VALUE || j10 >= j) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final jv1 A(uz1 uz1Var) {
        for (int i4 = 0; i4 < this.f10359p.size(); i4++) {
            jv1 jv1Var = (jv1) this.f10359p.get(i4);
            if (jv1Var.f9499a == uz1Var) {
                return jv1Var;
            }
        }
        return null;
    }

    public final void B() {
        if (this.f10356m == 0) {
            return;
        }
        jv1 jv1Var = this.f10352h;
        jv1Var.getClass();
        this.f10357n = jv1Var.f9500b;
        this.f10358o = jv1Var.f9505g.f9928a.f14021d;
        while (jv1Var != null) {
            jv1Var.h();
            jv1Var = jv1Var.f9510m;
        }
        this.f10352h = null;
        this.f10354k = null;
        Arrays.fill(this.f10353i, (Object) null);
        Arrays.fill(this.j, (Object) null);
        this.f10356m = 0;
        d();
    }

    public final int C(oh ohVar, long j, long[] jArr, long[] jArr2) {
        long j10;
        int i4;
        kv1 kv1VarA;
        jv1 jv1Var = null;
        for (jv1 jv1Var2 = this.f10352h; jv1Var2 != null; jv1Var2 = jv1Var2.f9510m) {
            kv1 kv1Var = jv1Var2.f9505g;
            vz1 vz1Var = kv1Var.f9928a;
            if (jv1Var != null) {
                kv1 kv1VarG = g(ohVar, jv1Var, j);
                if (kv1VarG != null) {
                    long j11 = kv1Var.f9930c;
                    if (vz1Var.equals(kv1VarG.f9928a)) {
                        long j12 = kv1Var.f9929b;
                        j10 = -9223372036854775807L;
                        long j13 = kv1VarG.f9929b;
                        if (j12 == j13) {
                            i4 = 0;
                        } else if (j11 != -9223372036854775807L) {
                            i4 = 0;
                            long j14 = kv1VarG.f9930c;
                            if (j14 != -9223372036854775807L) {
                                if (Math.abs((j13 - j14) - (j12 - j11)) >= 5000000) {
                                }
                            }
                        }
                        kv1VarA = j12 != j13 ? kv1VarG.a(j12, j11) : kv1VarG;
                    }
                }
                return y(jv1Var);
            }
            kv1VarA = a(ohVar, kv1Var);
            j10 = -9223372036854775807L;
            i4 = 0;
            long j15 = kv1Var.f9931d;
            jv1Var2.f9505g = j15 == kv1VarA.f9931d ? kv1VarA : new kv1(kv1VarA.f9928a, kv1VarA.f9929b, kv1VarA.f9930c, j15, kv1VarA.f9932e, kv1VarA.f9933f, kv1VarA.f9934g, kv1VarA.f9935h);
            long j16 = kv1Var.f9932e;
            long j17 = kv1VarA.f9932e;
            if (j16 != j17) {
                long j18 = j17 == j10 ? Long.MAX_VALUE : j17 + jv1Var2.f9513p;
                boolean zM = m(this.f10353i, jArr, jv1Var2, j18);
                boolean zM2 = m(this.j, jArr2, jv1Var2, j18);
                int iY = y(jv1Var2);
                if (iY != 0) {
                    return iY;
                }
                int i10 = (!zM || (j16 == j10 && vz1Var.f14022e == -1)) ? i4 : 1;
                return zM2 ? i10 | 2 : i10;
            }
            jv1Var = jv1Var2;
        }
        return 0;
    }

    public final kv1 a(oh ohVar, kv1 kv1Var) {
        vz1 vz1Var = kv1Var.f9928a;
        boolean zB = vz1Var.b();
        int i4 = vz1Var.f14022e;
        boolean z2 = !zB && i4 == -1;
        boolean zJ = j(ohVar, vz1Var);
        boolean zK = k(ohVar, vz1Var, z2);
        long jL = l(ohVar, vz1Var);
        Object obj = vz1Var.f14018a;
        og ogVar = this.f10345a;
        ohVar.o(obj, ogVar);
        if (vz1Var.b()) {
            ogVar.c(vz1Var.f14019b);
        } else if (i4 != -1) {
            ogVar.c(i4);
        }
        return new kv1(vz1Var, kv1Var.f9929b, kv1Var.f9930c, kv1Var.f9931d, jL, z2, zJ, zK);
    }

    public final vz1 b(tv1 tv1Var, oh ohVar, Object obj, boolean z2, boolean z8) {
        long jE;
        int iE;
        og ogVar = this.f10345a;
        int i4 = ohVar.o(obj, ogVar).f11311c;
        Object obj2 = this.f10357n;
        if (obj2 == null || (iE = ohVar.e(obj2)) == -1 || ohVar.d(iE, ogVar, false).f11311c != i4) {
            jv1 jv1Var = this.f10352h;
            while (true) {
                if (jv1Var == null) {
                    jv1 jv1Var2 = this.f10352h;
                    while (true) {
                        if (jv1Var2 == null) {
                            jE = e(obj);
                            if (jE != -1) {
                                break;
                            }
                            jE = this.f10349e;
                            this.f10349e = 1 + jE;
                            if (this.f10352h != null) {
                                break;
                            }
                            this.f10357n = obj;
                            this.f10358o = jE;
                            break;
                        }
                        int iE2 = ohVar.e(jv1Var2.f9500b);
                        if (iE2 != -1 && ohVar.d(iE2, ogVar, false).f11311c == i4) {
                            jE = jv1Var2.f9505g.f9928a.f14021d;
                            break;
                        }
                        jv1Var2 = jv1Var2.f9510m;
                    }
                } else {
                    if (jv1Var.f9500b.equals(obj)) {
                        jE = jv1Var.f9505g.f9928a.f14021d;
                        break;
                    }
                    jv1Var = jv1Var.f9510m;
                }
            }
        } else {
            jE = this.f10358o;
        }
        long j = jE;
        if (!z2 && !z8) {
            vz1 vz1Var = tv1Var.f13340b;
            vz1 vz1VarC = c(ohVar, obj, j, this.f10346b, ogVar);
            if (vz1Var.b() && vz1Var.equals(vz1VarC)) {
                return vz1Var;
            }
            ohVar.o(obj, ogVar);
            return new vz1(obj, -1, j);
        }
        ohVar.o(obj, ogVar);
        int i10 = ogVar.f11311c;
        zg zgVar = this.f10346b;
        ohVar.b(i10, zgVar, 0L);
        for (int iE3 = ohVar.e(obj); iE3 >= zgVar.f15665k; iE3--) {
            ohVar.d(iE3, ogVar, true);
            ogVar.f11314f.getClass();
            ogVar.f11314f.a(-1);
        }
        return c(ohVar, obj, j, zgVar, ogVar);
    }

    public final void d() {
        s61 s61Var = v61.f13811b;
        r61 r61Var = new r61(4);
        for (jv1 jv1Var = this.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
            r61Var.a(jv1Var.f9505g.f9928a);
        }
        jv1 jv1Var2 = this.f10353i[0];
        this.f10348d.g(new s1(14, this, r61Var, jv1Var2 == null ? null : jv1Var2.f9505g.f9928a));
    }

    public final long e(Object obj) {
        for (int i4 = 0; i4 < this.f10359p.size(); i4++) {
            jv1 jv1Var = (jv1) this.f10359p.get(i4);
            if (jv1Var.f9500b.equals(obj)) {
                return jv1Var.f9505g.f9928a.f14021d;
            }
        }
        return -1L;
    }

    public final int f(oh ohVar) {
        oh ohVar2;
        jv1 jv1Var;
        jv1 jv1Var2 = this.f10352h;
        if (jv1Var2 == null) {
            return 0;
        }
        int iE = ohVar.e(jv1Var2.f9500b);
        while (true) {
            ohVar2 = ohVar;
            iE = ohVar2.l(iE, this.f10345a, this.f10346b, this.f10350f, this.f10351g);
            while (true) {
                jv1Var = jv1Var2.f9510m;
                if (jv1Var == null || jv1Var2.f9505g.f9933f) {
                    break;
                }
                jv1Var2 = jv1Var;
            }
            if (iE == -1 || jv1Var == null || ohVar2.e(jv1Var.f9500b) != iE) {
                break;
            }
            jv1Var2 = jv1Var;
            ohVar = ohVar2;
        }
        int iY = y(jv1Var2);
        jv1Var2.f9505g = a(ohVar2, jv1Var2.f9505g);
        return iY;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:68:0x0177  */
    /* JADX WARN: Code duplicated, block: B:82:0x01da  */
    public final kv1 g(oh ohVar, jv1 jv1Var, long j) {
        int i4;
        int i10;
        oh ohVar2;
        int i11;
        og ogVar;
        long j10;
        long jLongValue;
        long jMax;
        int i12;
        zg zgVar;
        Object obj;
        long j11;
        long j12;
        long j13;
        long jMax2;
        long jE;
        kv1 kv1Var = jv1Var.f9505g;
        long j14 = jv1Var.f9513p;
        long j15 = kv1Var.f9932e;
        long j16 = kv1Var.f9931d;
        vz1 vz1Var = kv1Var.f9928a;
        boolean z2 = kv1Var.f9933f;
        long j17 = (j14 + j15) - j;
        og ogVar2 = this.f10345a;
        long j18 = -9223372036854775807L;
        if (z2) {
            Object obj2 = vz1Var.f14018a;
            int iE = ohVar.e(obj2);
            int i13 = this.f10350f;
            boolean z8 = this.f10351g;
            og ogVar3 = this.f10345a;
            zg zgVar2 = this.f10346b;
            long j19 = 0;
            int iL = ohVar.l(iE, ogVar3, zgVar2, i13, z8);
            if (iL != -1) {
                int i14 = ohVar.d(iL, ogVar3, true).f11311c;
                Object obj3 = ogVar3.f11310b;
                obj3.getClass();
                long j20 = vz1Var.f14021d;
                if (ohVar.b(i14, zgVar2, 0L).f15665k == iL) {
                    int i15 = ogVar3.f11311c;
                    if (ogVar3.f11312d == -9223372036854775807L) {
                        ohVar.b(i15, zgVar2, 0L);
                        if (!zgVar2.f15662g || zgVar2.f15664i) {
                            jMax2 = -9223372036854775807L;
                        } else {
                            jMax2 = Math.max(0L, j17);
                        }
                    } else {
                        jMax2 = -9223372036854775807L;
                    }
                    Pair pairN = ohVar.n(zgVar2, ogVar3, i14, -9223372036854775807L, jMax2);
                    if (pairN != null) {
                        Object obj4 = pairN.first;
                        long jLongValue2 = ((Long) pairN.second).longValue();
                        jv1 jv1Var2 = jv1Var.f9510m;
                        if (jv1Var2 == null || !jv1Var2.f9500b.equals(obj4)) {
                            jE = e(obj4);
                            if (jE == -1) {
                                jE = this.f10349e;
                                this.f10349e = 1 + jE;
                            }
                        } else {
                            jE = jv1Var2.f9505g.f9928a.f14021d;
                        }
                        zgVar = zgVar2;
                        obj = obj4;
                        j12 = jE;
                        j19 = jLongValue2;
                        j11 = jMax2;
                        j13 = -9223372036854775807L;
                    }
                } else {
                    zgVar = zgVar2;
                    obj = obj3;
                    j11 = -9223372036854775807L;
                    j12 = j20;
                    j13 = 0;
                }
                vz1 vz1VarC = c(ohVar, obj, j12, zgVar, ogVar3);
                if (j13 != -9223372036854775807L && j16 != -9223372036854775807L) {
                    ohVar.o(obj2, ogVar3).f11314f.getClass();
                    ogVar3.f11314f.getClass();
                }
                Object obj5 = vz1VarC.f14018a;
                ohVar.o(obj5, ogVar2);
                return vz1VarC.b() ? h(ohVar, obj5, -1, -1, j13, vz1VarC.f14021d) : i(ohVar, obj5, j19, j11, j13, vz1VarC.f14021d);
            }
            return null;
        }
        Object obj6 = vz1Var.f14018a;
        ohVar.o(obj6, ogVar2);
        if (!vz1Var.b()) {
            int i16 = vz1Var.f14022e;
            if (i16 != -1) {
                ogVar2.f11314f.getClass();
                if (i16 == -1) {
                    ogVar2.f11314f.a(-1);
                    i4 = -1;
                } else {
                    i4 = i16;
                }
            } else {
                i4 = i16;
            }
            a aVarA = ogVar2.f11314f.a(i4);
            int i17 = 0;
            while (true) {
                int[] iArr = aVarA.f6072d;
                if (i17 >= iArr.length || (i10 = iArr[i17]) == 0 || i10 == 1) {
                    break;
                }
                i17++;
            }
            ogVar2.c(i4);
            if (i17 != ogVar2.f11314f.a(i4).f6069a) {
                return h(ohVar, obj6, i4, i17, j15, vz1Var.f14021d);
            }
            ohVar.o(obj6, ogVar2);
            ogVar2.f11314f.a(i4).getClass();
            ogVar2.f11314f.a(i4).getClass();
            return i(ohVar, obj6, 0L, -9223372036854775807L, j15, vz1Var.f14021d);
        }
        int i18 = vz1Var.f14019b;
        if (ogVar2.f11314f.a(i18).f6069a == -1) {
            return null;
        }
        int i19 = vz1Var.f14020c;
        a aVarA2 = ogVar2.f11314f.a(i18);
        int i20 = 1;
        int i21 = i19 + 1;
        while (true) {
            int[] iArr2 = aVarA2.f6072d;
            if (i21 >= iArr2.length || (i12 = iArr2[i21]) == 0 || i12 == i20) {
                break;
            }
            i21++;
            i20 = 1;
        }
        if (i21 < 0) {
            return h(ohVar, obj6, i18, i21, kv1Var.f9931d, vz1Var.f14021d);
        }
        if (j16 == -9223372036854775807L) {
            int i22 = ogVar2.f11311c;
            long j21 = ogVar2.f11312d;
            zg zgVar3 = this.f10346b;
            if (j21 == -9223372036854775807L) {
                ohVar.b(i22, zgVar3, 0L);
                if (!zgVar3.f15662g || zgVar3.f15664i) {
                    jMax = -9223372036854775807L;
                } else {
                    jMax = Math.max(0L, j17);
                }
            } else {
                jMax = -9223372036854775807L;
            }
            i11 = i18;
            ogVar = ogVar2;
            ohVar2 = ohVar;
            Pair pairN2 = ohVar2.n(zgVar3, ogVar, ogVar2.f11311c, -9223372036854775807L, jMax);
            if (pairN2 == null) {
                return null;
            }
            jLongValue = ((Long) pairN2.second).longValue();
            j10 = jMax;
        } else {
            ohVar2 = ohVar;
            i11 = i18;
            ogVar = ogVar2;
            j10 = -9223372036854775807L;
            jLongValue = j16;
            j18 = jLongValue;
        }
        ohVar2.o(obj6, ogVar);
        ogVar.f11314f.a(i11).getClass();
        ogVar.f11314f.a(i11).getClass();
        return i(ohVar2, obj6, Math.max(0L, jLongValue), j10, j18, vz1Var.f14021d);
    }

    public final kv1 h(oh ohVar, Object obj, int i4, int i10, long j, long j10) {
        int i11;
        vz1 vz1Var = new vz1(obj, i4, i10, j10, -1);
        og ogVar = this.f10345a;
        long jB = ohVar.o(obj, ogVar).b(i4, i10);
        a aVarA = ogVar.f11314f.a(i4);
        int i12 = 0;
        while (true) {
            int[] iArr = aVarA.f6072d;
            if (i12 >= iArr.length || (i11 = iArr[i12]) == 0 || i11 == 1) {
                break;
            }
            i12++;
        }
        if (i10 == i12) {
            ogVar.f11314f.getClass();
        }
        ogVar.c(i4);
        long jMax = 0;
        if (jB != -9223372036854775807L && jB <= 0) {
            jMax = Math.max(0L, (-1) + jB);
        }
        return new kv1(vz1Var, jMax, -9223372036854775807L, j, jB, false, false, false);
    }

    public final kv1 i(oh ohVar, Object obj, long j, long j10, long j11, long j12) {
        og ogVar = this.f10345a;
        ohVar.o(obj, ogVar);
        ogVar.getClass();
        vz1 vz1Var = new vz1(obj, -1, j12);
        boolean z2 = !vz1Var.b();
        boolean zJ = j(ohVar, vz1Var);
        boolean zK = k(ohVar, vz1Var, z2);
        long jL = l(ohVar, vz1Var);
        return new kv1(vz1Var, (jL == -9223372036854775807L || j < jL) ? j : Math.max(0L, (-1) + jL), j10, j11, jL, z2, zJ, zK);
    }

    public final boolean j(oh ohVar, vz1 vz1Var) {
        if (!vz1Var.b() && vz1Var.f14022e == -1) {
            Object obj = vz1Var.f14018a;
            int i4 = ohVar.o(obj, this.f10345a).f11311c;
            if (ohVar.b(i4, this.f10346b, 0L).f15666l == ohVar.e(obj)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(oh ohVar, vz1 vz1Var, boolean z2) {
        int iE = ohVar.e(vz1Var.f14018a);
        og ogVar = this.f10345a;
        int i4 = ohVar.d(iE, ogVar, false).f11311c;
        zg zgVar = this.f10346b;
        return !ohVar.b(i4, zgVar, 0L).f15662g && ohVar.l(iE, ogVar, zgVar, this.f10350f, this.f10351g) == -1 && z2;
    }

    public final long l(oh ohVar, vz1 vz1Var) {
        Object obj = vz1Var.f14018a;
        og ogVar = this.f10345a;
        ohVar.o(obj, ogVar);
        if (vz1Var.b()) {
            return ogVar.b(vz1Var.f14019b, vz1Var.f14020c);
        }
        int i4 = vz1Var.f14022e;
        if (i4 == -1) {
            return ogVar.f11312d;
        }
        ogVar.f11314f.a(i4).getClass();
        return 0L;
    }

    public final int n(oh ohVar, int i4) {
        this.f10350f = i4;
        return f(ohVar);
    }

    public final int o(oh ohVar, boolean z2) {
        this.f10351g = z2;
        return f(ohVar);
    }

    public final void p(mu1 mu1Var) {
        mu1Var.getClass();
        r();
    }

    public final void q(long j) {
        jv1 jv1Var = this.f10354k;
        if (jv1Var != null) {
            iz.N(jv1Var.f9510m == null);
            if (jv1Var.f9503e) {
                jv1Var.f9499a.a(j - jv1Var.f9513p);
            }
        }
    }

    public final void r() {
        if (this.f10359p.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < this.f10359p.size(); i4++) {
            ((jv1) this.f10359p.get(i4)).h();
        }
        this.f10359p = arrayList;
        this.f10355l = null;
        z();
    }

    public final jv1 s() {
        return this.f10354k;
    }

    public final jv1 t() {
        return this.f10352h;
    }

    public final jv1 u() {
        for (jv1 jv1Var = this.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (jv1Var.equals(this.f10353i[i4])) {
                    return jv1Var;
                }
            }
        }
        return null;
    }

    public final jv1 v() {
        Object[] objArr = this.f10353i;
        jv1 jv1Var = objArr[0];
        for (jv1 jv1Var2 = this.f10352h; jv1Var2 != null; jv1Var2 = jv1Var2.f9510m) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (jv1Var2.equals(objArr[i4])) {
                    jv1Var = jv1Var2;
                    break;
                }
            }
        }
        return jv1Var;
    }

    public final jv1 w() {
        for (jv1 jv1Var = this.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (jv1Var.equals(this.j[i4])) {
                    return jv1Var;
                }
            }
        }
        return null;
    }

    public final jv1 x() {
        if (this.f10352h == null) {
            return null;
        }
        for (int i4 = 0; i4 < 2; i4++) {
            jv1 jv1Var = this.f10352h;
            jv1[] jv1VarArr = this.f10353i;
            if (jv1Var.equals(jv1VarArr[i4])) {
                jv1VarArr[i4] = this.f10352h.f9510m;
            }
        }
        this.f10352h.getClass();
        for (int i10 = 0; i10 < 2; i10++) {
            jv1 jv1Var2 = this.f10352h;
            jv1[] jv1VarArr2 = this.j;
            if (jv1Var2.equals(jv1VarArr2[i10])) {
                jv1VarArr2[i10] = this.f10352h.f9510m;
            }
        }
        jv1 jv1Var3 = this.f10352h;
        jv1Var3.getClass();
        jv1Var3.h();
        int i11 = this.f10356m - 1;
        this.f10356m = i11;
        if (i11 == 0) {
            this.f10354k = null;
            jv1 jv1Var4 = this.f10352h;
            this.f10357n = jv1Var4.f9500b;
            this.f10358o = jv1Var4.f9505g.f9928a.f14021d;
        }
        this.f10352h = this.f10352h.f9510m;
        d();
        return this.f10352h;
    }

    public final int y(jv1 jv1Var) {
        jv1[] jv1VarArr;
        jv1[] jv1VarArr2;
        jv1Var.getClass();
        int i4 = 0;
        if (jv1Var.equals(this.f10354k)) {
            return 0;
        }
        this.f10354k = jv1Var;
        int i10 = 0;
        while (true) {
            jv1Var = jv1Var.f9510m;
            if (jv1Var == null) {
                break;
            }
            int i11 = 0;
            while (true) {
                jv1VarArr = this.j;
                jv1VarArr2 = this.f10353i;
                if (i11 >= 2) {
                    break;
                }
                if (jv1Var.equals(jv1VarArr2[i11])) {
                    jv1 jv1Var2 = this.f10352h;
                    jv1VarArr2[i11] = jv1Var2;
                    jv1VarArr[i11] = jv1Var2;
                    i10 = 3;
                }
                i11++;
            }
            for (int i12 = 0; i12 < 2; i12++) {
                if (jv1Var.equals(jv1VarArr[i12])) {
                    jv1VarArr[i12] = jv1VarArr2[i12];
                    i10 |= 2;
                }
            }
            jv1Var.h();
            this.f10356m--;
        }
        jv1 jv1Var3 = this.f10354k;
        jv1Var3.getClass();
        if (jv1Var3.f9510m != null) {
            jv1Var3.k();
            jv1Var3.f9510m = null;
            while (true) {
                u uVar = jv1Var3.f9512o;
                if (i4 >= uVar.f13382a) {
                    break;
                }
                uVar.c(i4);
                s sVar = ((s[]) jv1Var3.f9512o.f13384c)[i4];
                i4++;
            }
        }
        d();
        return i10;
    }

    public final void z() {
        jv1 jv1Var = this.f10355l;
        if (jv1Var == null || jv1Var.c()) {
            this.f10355l = null;
            for (int i4 = 0; i4 < this.f10359p.size(); i4++) {
                jv1 jv1Var2 = (jv1) this.f10359p.get(i4);
                if (!jv1Var2.c()) {
                    this.f10355l = jv1Var2;
                    return;
                }
            }
        }
    }
}
