package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends c2 {
    private static final j1 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        j1 j1Var = new j1();
        zzb = j1Var;
        c2.f(j1.class, j1Var);
    }

    public static i1 q() {
        return (i1) zzb.k();
    }

    public static /* synthetic */ void r(j1 j1Var, String str) {
        j1Var.zzd |= 4;
        j1Var.zzg = str;
    }

    public static /* synthetic */ void s(j1 j1Var, String str) {
        str.getClass();
        j1Var.zzd |= 16;
        j1Var.zzi = str;
    }

    public static /* synthetic */ void t(j1 j1Var, String str) {
        j1Var.zzd |= 32;
        j1Var.zzj = str;
    }

    public static /* synthetic */ void u(j1 j1Var, String str) {
        str.getClass();
        j1Var.zzd |= 8;
        j1Var.zzh = str;
    }

    public static /* synthetic */ void v(j1 j1Var) {
        j1Var.zzd |= 1;
        j1Var.zze = 24;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new j1();
        }
        if (i10 == 4) {
            return new i1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
