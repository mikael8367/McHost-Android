package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fc f17177b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final la.k f17178a;

    static {
        int i4 = la.k.f26572f;
        f17177b = new fc(la.z.D);
    }

    public fc(la.k kVar) {
        this.f17178a = kVar;
    }

    public static fc a(uo1 uo1Var) throws r1 {
        long j;
        String strS;
        ec ecVar;
        int iP0 = uo1Var.p0();
        if (iP0 < 0) {
            throw new r1("Negative number of flags");
        }
        int i4 = la.k.f26572f;
        la.j jVar = new la.j();
        long j10 = 0;
        for (int i10 = 0; i10 < iP0; i10++) {
            long jR0 = uo1Var.r0();
            int i11 = (int) jR0;
            long j11 = jR0 >>> 3;
            if (j11 == 0) {
                j = 0;
                strS = uo1Var.S();
            } else {
                long j12 = j11 + j10;
                if (j12 > 2305843009213693951L) {
                    throw new r1("Flag name larger than max size");
                }
                j = j12;
                strS = null;
            }
            int i12 = i11 & 7;
            if (i12 == 0 || i12 == 1) {
                ecVar = new ec(j, strS, i12, 0L, null);
            } else if (i12 == 2) {
                ecVar = new ec(j, strS, i12, uo1Var.r0(), null);
            } else if (i12 == 3) {
                ecVar = new ec(j, strS, i12, Double.doubleToRawLongBits(uo1Var.C()), null);
            } else if (i12 == 4) {
                ecVar = new ec(j, strS, i12, 0L, uo1Var.S());
            } else {
                if (i12 != 5) {
                    throw new r1(s.f0.m(i12, "Unrecognized flag type ", new StringBuilder(String.valueOf(i12).length() + 23)));
                }
                ecVar = new ec(j, strS, i12, 0L, uo1Var.Z());
            }
            long j13 = ecVar.f17147a;
            if (j13 != 0) {
                j10 = j13;
            }
            jVar.a(ecVar);
        }
        return new fc(jVar.c());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fc)) {
            return false;
        }
        return this.f17178a.equals(((fc) obj).f17178a);
    }

    public final int hashCode() {
        la.k kVar = this.f17178a;
        kVar.getClass();
        return z7.e0.j(kVar);
    }
}
