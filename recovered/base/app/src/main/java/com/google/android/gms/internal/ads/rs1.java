package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rs1 extends fp1 {
    private static final rs1 zzb;
    private mp1 zza = eq1.f7700e;

    static {
        rs1 rs1Var = new rs1();
        zzb = rs1Var;
        fp1.t(rs1.class, rs1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", qs1.class});
        }
        if (iD == 3) {
            return new rs1();
        }
        if (iD != 4) {
            return null;
        }
        return new bk1(zzb);
    }
}
