package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends q5 {
    private static final a2 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        a2 a2Var = new a2();
        zzb = a2Var;
        q5.l(a2.class, a2Var);
    }

    public static z1 m() {
        return (z1) zzb.g();
    }

    public static /* synthetic */ void n(a2 a2Var, String str) {
        a2Var.zzd |= 2;
        a2Var.zzf = str;
    }

    public static /* synthetic */ void o(a2 a2Var, long j) {
        a2Var.zzd |= 4;
        a2Var.zzg = j;
    }

    public static /* synthetic */ void p(a2 a2Var, int i4) {
        a2Var.zze = i4 - 2;
        a2Var.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.q5
    public final Object f(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j6(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i10 == 3) {
            return new a2();
        }
        if (i10 == 4) {
            return new z1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
