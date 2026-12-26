package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class oh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zf f11325a = new zf();

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public abstract int a();

    public abstract zg b(int i4, zg zgVar, long j);

    public abstract int c();

    public abstract og d(int i4, og ogVar, boolean z2);

    public abstract int e(Object obj);

    public final boolean equals(Object obj) {
        int iJ;
        if (this != obj) {
            if (obj instanceof oh) {
                oh ohVar = (oh) obj;
                if (ohVar.a() == a() && ohVar.c() == c()) {
                    zg zgVar = new zg();
                    og ogVar = new og();
                    zg zgVar2 = new zg();
                    og ogVar2 = new og();
                    for (int i4 = 0; i4 < a(); i4++) {
                        if (b(i4, zgVar, 0L).equals(ohVar.b(i4, zgVar2, 0L))) {
                        }
                    }
                    for (int i10 = 0; i10 < c(); i10++) {
                        if (d(i10, ogVar, true).equals(ohVar.d(i10, ogVar2, true))) {
                        }
                    }
                    int iK = k(true);
                    if (iK == ohVar.k(true) && (iJ = j(true)) == ohVar.j(true)) {
                        while (iK != iJ) {
                            int iH = h(iK, 0, true);
                            if (iH == ohVar.h(iK, 0, true)) {
                                iK = iH;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract Object f(int i4);

    public final boolean g() {
        return a() == 0;
    }

    public int h(int i4, int i10, boolean z2) {
        if (i10 == 0) {
            if (i4 == j(z2)) {
                return -1;
            }
            return i4 + 1;
        }
        if (i10 == 1) {
            return i4;
        }
        if (i10 == 2) {
            return i4 == j(z2) ? k(z2) : i4 + 1;
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        int i4;
        zg zgVar = new zg();
        og ogVar = new og();
        int iA = a() + 217;
        int i10 = 0;
        while (true) {
            i4 = iA * 31;
            if (i10 >= a()) {
                break;
            }
            iA = i4 + b(i10, zgVar, 0L).hashCode();
            i10++;
        }
        int iC = c() + i4;
        for (int i11 = 0; i11 < c(); i11++) {
            iC = (iC * 31) + d(i11, ogVar, true).hashCode();
        }
        int iK = k(true);
        while (iK != -1) {
            iC = (iC * 31) + iK;
            iK = h(iK, 0, true);
        }
        return iC;
    }

    public int i(int i4) {
        if (i4 == k(false)) {
            return -1;
        }
        return i4 - 1;
    }

    public int j(boolean z2) {
        if (g()) {
            return -1;
        }
        return a() - 1;
    }

    public int k(boolean z2) {
        return g() ? -1 : 0;
    }

    public final int l(int i4, og ogVar, zg zgVar, int i10, boolean z2) {
        int i11 = d(i4, ogVar, false).f11311c;
        if (b(i11, zgVar, 0L).f15666l != i4) {
            return i4 + 1;
        }
        int iH = h(i11, i10, z2);
        if (iH == -1) {
            return -1;
        }
        return b(iH, zgVar, 0L).f15665k;
    }

    public final Pair m(zg zgVar, og ogVar, int i4, long j) {
        Pair pairN = n(zgVar, ogVar, i4, j, 0L);
        pairN.getClass();
        return pairN;
    }

    public final Pair n(zg zgVar, og ogVar, int i4, long j, long j10) {
        iz.U(i4, a());
        b(i4, zgVar, j10);
        if (j == -9223372036854775807L) {
            zgVar.getClass();
            j = 0;
        }
        int i10 = zgVar.f15665k;
        d(i10, ogVar, false);
        while (i10 < zgVar.f15666l) {
            ogVar.getClass();
            if (j == 0) {
                break;
            }
            int i11 = i10 + 1;
            d(i11, ogVar, false).getClass();
            if (j < 0) {
                break;
            }
            i10 = i11;
        }
        d(i10, ogVar, true);
        ogVar.getClass();
        long j11 = ogVar.f11312d;
        if (j11 != -9223372036854775807L) {
            j = Math.min(j, j11 - 1);
        }
        long jMax = Math.max(0L, j);
        Object obj = ogVar.f11310b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public og o(Object obj, og ogVar) {
        return d(e(obj), ogVar, true);
    }
}
