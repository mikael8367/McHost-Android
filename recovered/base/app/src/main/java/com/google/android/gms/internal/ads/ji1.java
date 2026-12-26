package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ji1 extends fp1 {
    private static final ji1 zza;

    static {
        ji1 ji1Var = new ji1();
        zza = ji1Var;
        fp1.t(ji1.class, ji1Var);
    }

    public static ji1 A() {
        return zza;
    }

    public static void z(qo1 qo1Var, yo1 yo1Var) {
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zza, "\u0000\u0000", null);
        }
        if (iD == 3) {
            return new ji1();
        }
        if (iD != 4) {
            return null;
        }
        return new vk(zza);
    }
}
