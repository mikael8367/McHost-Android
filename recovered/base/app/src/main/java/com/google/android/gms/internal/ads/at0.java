package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class at0 extends fp1 {
    private static final at0 zzc;
    private int zza;
    private String zzb = "";

    static {
        at0 at0Var = new at0();
        zzc = at0Var;
        fp1.t(at0.class, at0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002Ȉ", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new at0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzc);
    }
}
