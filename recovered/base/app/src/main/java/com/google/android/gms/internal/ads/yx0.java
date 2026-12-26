package com.google.android.gms.internal.ads;

import java.io.FileInputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yx0 extends fp1 {
    private static final yx0 zzb;
    private xp1 zza = xp1.f14616b;

    static {
        yx0 yx0Var = new yx0();
        zzb = yx0Var;
        fp1.t(yx0.class, yx0Var);
    }

    public static yx0 B(FileInputStream fileInputStream) throws qp1 {
        yx0 yx0Var = zzb;
        to1 to1Var = new to1(fileInputStream);
        yo1 yo1Var = yo1.f15347a;
        int i4 = jo1.f9456a;
        fp1 fp1VarL = fp1.l(yx0Var, to1Var, yo1.f15348b);
        fp1.y(fp1VarL);
        return (yx0) fp1VarL;
    }

    public static yx0 C() {
        return zzb;
    }

    public final Map A() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final xp1 D() {
        xp1 xp1Var = this.zza;
        if (!xp1Var.f14617a) {
            this.zza = xp1Var.c();
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zza", new wp1(xq1.f14622c, xq1.f14624e, wx0.Q())});
        }
        if (iD == 3) {
            return new yx0();
        }
        if (iD != 4) {
            return null;
        }
        return new xx0(zzb);
    }

    public final int z() {
        return this.zza.size();
    }
}
