package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gh extends fp1 {
    private static final gh zzd;
    private int zza;
    private nh zzb;
    private jp1 zzc = gp1.f8340e;

    static {
        gh ghVar = new gh();
        zzd = ghVar;
        fp1.t(gh.class, ghVar);
    }

    public static gh B(byte[] bArr, yo1 yo1Var) throws qp1 {
        fp1 fp1VarX = fp1.x(zzd, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (gh) fp1VarX;
    }

    public final List A() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new gh();
        }
        if (iD != 4) {
            return null;
        }
        return new sd(zzd);
    }

    public final nh z() {
        nh nhVar = this.zzb;
        return nhVar == null ? nh.D() : nhVar;
    }
}
