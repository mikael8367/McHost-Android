package sh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f32271b = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32272a;

    public n0(int i4) {
        f32271b.getAndIncrement();
        this.f32272a = i4;
    }

    public static b1 a(a aVar, rh.q qVar) {
        if (qVar == null) {
            qVar = rh.m.f31665e;
        }
        rh.m mVar = qVar.f31676a;
        if (mVar == null || qVar == rh.m.f31665e) {
            return r.f32284e;
        }
        r rVar = r.f32284e;
        return b1.i(a(aVar, mVar), ((s0) ((h) ((ArrayList) aVar.f32204c).get(qVar.f31677b)).c(0)).f32287d.f32249b);
    }

    public static n0 b(n0 n0Var, oj.a aVar, IdentityHashMap identityHashMap) {
        if (n0Var.f()) {
            return n0Var;
        }
        n0 n0Var2 = (n0) identityHashMap.get(n0Var);
        if (n0Var2 != null) {
            return n0Var2;
        }
        HashMap map = (HashMap) aVar.f28842b;
        HashMap map2 = (HashMap) aVar.f28842b;
        n0 n0Var3 = (n0) map.get(n0Var);
        if (n0Var3 != null) {
            identityHashMap.put(n0Var, n0Var3);
            return n0Var3;
        }
        n0[] n0VarArr = new n0[n0Var.h()];
        boolean z2 = false;
        for (int i4 = 0; i4 < n0VarArr.length; i4++) {
            n0 n0VarB = b(n0Var.c(i4), aVar, identityHashMap);
            if (z2 || n0VarB != n0Var.c(i4)) {
                if (!z2) {
                    n0VarArr = new n0[n0Var.h()];
                    for (int i10 = 0; i10 < n0Var.h(); i10++) {
                        n0VarArr[i10] = n0Var.c(i10);
                    }
                    z2 = true;
                }
                n0VarArr[i4] = n0VarB;
            }
        }
        if (!z2) {
            if (n0Var != r.f32284e && ((n0) map2.get(n0Var)) == null) {
                map2.put(n0Var, n0Var);
            }
            identityHashMap.put(n0Var, n0Var);
            return n0Var;
        }
        n0 n0VarI = n0VarArr.length == 0 ? r.f32284e : n0VarArr.length == 1 ? b1.i(n0VarArr[0], n0Var.d(0)) : new k(n0VarArr, ((k) n0Var).f32265d);
        if (n0VarI != r.f32284e && ((n0) map2.get(n0VarI)) == null) {
            map2.put(n0VarI, n0VarI);
        }
        identityHashMap.put(n0VarI, n0VarI);
        identityHashMap.put(n0Var, n0VarI);
        return n0VarI;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    public static n0 g(n0 n0Var, n0 n0Var2, boolean z2, androidx.room.g0 g0Var) {
        n0[] n0VarArr;
        char c10;
        n0 kVar;
        n0 n0Var3;
        n0 kVar2 = n0Var;
        n0 kVar3 = n0Var2;
        if (kVar2 == kVar3 || n0Var.equals(n0Var2)) {
            return kVar2;
        }
        boolean z8 = kVar2 instanceof b1;
        if (z8 && (kVar3 instanceof b1)) {
            b1 b1Var = (b1) kVar2;
            n0 n0Var4 = b1Var.f32222c;
            int i4 = b1Var.f32223d;
            b1 b1Var2 = (b1) kVar3;
            n0 n0Var5 = b1Var2.f32222c;
            int i10 = b1Var2.f32223d;
            if (g0Var != null) {
                n0 n0Var6 = (n0) g0Var.b(b1Var, b1Var2);
                if (n0Var6 != null) {
                    return n0Var6;
                }
                n0 n0Var7 = (n0) g0Var.b(b1Var2, b1Var);
                if (n0Var7 != null) {
                    return n0Var7;
                }
            }
            n0 n0Var8 = null;
            if (z2) {
                n0Var3 = r.f32284e;
                if (b1Var != n0Var3 && b1Var2 != n0Var3) {
                    n0Var3 = null;
                }
            } else {
                n0 n0Var9 = r.f32284e;
                if (b1Var == n0Var9 && b1Var2 == n0Var9) {
                    n0Var3 = n0Var9;
                } else {
                    if (b1Var == n0Var9) {
                        kVar = new k(new n0[]{n0Var5, null}, new int[]{i10, Integer.MAX_VALUE});
                    } else if (b1Var2 == n0Var9) {
                        kVar = new k(new n0[]{n0Var4, null}, new int[]{i4, Integer.MAX_VALUE});
                    } else {
                        n0Var3 = null;
                    }
                    n0Var3 = kVar;
                }
            }
            if (n0Var3 != null) {
                if (g0Var != null) {
                    g0Var.c(b1Var, b1Var2, n0Var3);
                }
                return n0Var3;
            }
            if (i4 == i10) {
                n0 n0VarG = g(n0Var4, n0Var5, z2, g0Var);
                if (n0VarG == n0Var4) {
                    return b1Var;
                }
                if (n0VarG == n0Var5) {
                    return b1Var2;
                }
                n0 n0VarI = b1.i(n0VarG, i4);
                if (g0Var != null) {
                    g0Var.c(b1Var, b1Var2, n0VarI);
                }
                return n0VarI;
            }
            if (b1Var == b1Var2 || (n0Var4 != null && n0Var4.equals(n0Var5))) {
                n0Var8 = n0Var4;
            }
            if (n0Var8 != null) {
                int[] iArr = {i4, i10};
                if (i4 > i10) {
                    iArr[0] = i10;
                    iArr[1] = i4;
                }
                n0 kVar4 = new k(new n0[]{n0Var8, n0Var8}, iArr);
                if (g0Var != null) {
                    g0Var.c(b1Var, b1Var2, kVar4);
                }
                return kVar4;
            }
            int[] iArr2 = {i4, i10};
            n0[] n0VarArr2 = {n0Var4, n0Var5};
            if (i4 > i10) {
                iArr2[0] = i10;
                iArr2[1] = i4;
                n0VarArr2 = new n0[]{n0Var5, n0Var4};
            }
            n0 kVar5 = new k(n0VarArr2, iArr2);
            if (g0Var != null) {
                g0Var.c(b1Var, b1Var2, kVar5);
            }
            return kVar5;
        }
        if (z2) {
            if (kVar2 instanceof r) {
                return kVar2;
            }
            if (kVar3 instanceof r) {
                return kVar3;
            }
        }
        if (z8) {
            kVar2 = new k((b1) kVar2);
        }
        if (kVar3 instanceof b1) {
            kVar3 = new k((b1) kVar3);
        }
        k kVar6 = (k) kVar2;
        k kVar7 = (k) kVar3;
        if (g0Var != null) {
            n0 n0Var10 = (n0) g0Var.b(kVar6, kVar7);
            if (n0Var10 != null) {
                return n0Var10;
            }
            n0 n0Var11 = (n0) g0Var.b(kVar7, kVar6);
            if (n0Var11 != null) {
                return n0Var11;
            }
        }
        int[] iArr3 = kVar6.f32265d;
        n0[] n0VarArr3 = kVar6.f32264c;
        int length = iArr3.length;
        int[] iArr4 = kVar7.f32265d;
        n0[] n0VarArr4 = kVar7.f32264c;
        int[] iArrCopyOf = new int[length + iArr4.length];
        int length2 = iArr3.length + iArr4.length;
        n0[] n0VarArr5 = new n0[length2];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < iArr3.length && i12 < iArr4.length) {
            n0 n0Var12 = n0VarArr3[i11];
            n0 n0Var13 = n0VarArr4[i12];
            int i14 = iArr3[i11];
            n0[] n0VarArr6 = n0VarArr3;
            int i15 = iArr4[i12];
            if (i14 == i15) {
                n0VarArr = n0VarArr4;
                c10 = 65535;
                boolean z10 = i14 == Integer.MAX_VALUE && n0Var12 == null && n0Var13 == null;
                boolean z11 = (n0Var12 == null || n0Var13 == null || !n0Var12.equals(n0Var13)) ? false : true;
                if (z10 || z11) {
                    n0VarArr5[i13] = n0Var12;
                    iArrCopyOf[i13] = i14;
                } else {
                    n0VarArr5[i13] = g(n0Var12, n0Var13, z2, g0Var);
                    iArrCopyOf[i13] = i14;
                }
                i11++;
            } else {
                n0VarArr = n0VarArr4;
                c10 = 65535;
                if (i14 < i15) {
                    n0VarArr5[i13] = n0Var12;
                    iArrCopyOf[i13] = i14;
                    i11++;
                } else {
                    n0VarArr5[i13] = n0Var13;
                    iArrCopyOf[i13] = i15;
                }
                i13++;
                n0VarArr3 = n0VarArr6;
                n0VarArr4 = n0VarArr;
            }
            i12++;
            i13++;
            n0VarArr3 = n0VarArr6;
            n0VarArr4 = n0VarArr;
        }
        n0[] n0VarArr7 = n0VarArr3;
        n0[] n0VarArr8 = n0VarArr4;
        if (i11 < iArr3.length) {
            while (i11 < iArr3.length) {
                n0VarArr5[i13] = n0VarArr7[i11];
                iArrCopyOf[i13] = iArr3[i11];
                i13++;
                i11++;
            }
        } else {
            while (i12 < iArr4.length) {
                n0VarArr5[i13] = n0VarArr8[i12];
                iArrCopyOf[i13] = iArr4[i12];
                i13++;
                i12++;
            }
        }
        int i16 = i13;
        if (i16 < length2) {
            if (i16 == 1) {
                n0 n0VarI2 = b1.i(n0VarArr5[0], iArrCopyOf[0]);
                if (g0Var != null) {
                    g0Var.c(kVar6, kVar7, n0VarI2);
                }
                return n0VarI2;
            }
            n0VarArr5 = (n0[]) Arrays.copyOf(n0VarArr5, i16);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
        }
        n0 kVar8 = new k(n0VarArr5, iArrCopyOf);
        if (kVar8.equals(kVar6)) {
            if (g0Var != null) {
                g0Var.c(kVar6, kVar7, kVar6);
            }
            return kVar6;
        }
        if (kVar8.equals(kVar7)) {
            if (g0Var != null) {
                g0Var.c(kVar6, kVar7, kVar7);
            }
            return kVar7;
        }
        HashMap map = new HashMap();
        for (n0 n0Var14 : n0VarArr5) {
            if (!map.containsKey(n0Var14)) {
                map.put(n0Var14, n0Var14);
            }
        }
        for (int i17 = 0; i17 < n0VarArr5.length; i17++) {
            n0VarArr5[i17] = (n0) map.get(n0VarArr5[i17]);
        }
        if (g0Var != null) {
            g0Var.c(kVar6, kVar7, kVar8);
        }
        return kVar8;
    }

    public abstract n0 c(int i4);

    public abstract int d(int i4);

    public final boolean e() {
        return d(h() - 1) == Integer.MAX_VALUE;
    }

    public abstract boolean equals(Object obj);

    public boolean f() {
        return this == r.f32284e;
    }

    public abstract int h();

    public final int hashCode() {
        return this.f32272a;
    }
}
