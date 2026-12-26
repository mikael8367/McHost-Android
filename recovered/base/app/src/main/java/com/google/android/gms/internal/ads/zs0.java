package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zs0 extends fp1 {
    private static final zs0 zzb;
    private String zza = "";

    static {
        zs0 zs0Var = new zs0();
        zzb = zs0Var;
        fp1.t(zs0.class, zs0Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new zs0();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zzb);
    }
}
