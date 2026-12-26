package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends c2 {
    private static final d4 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        d4 d4Var = new d4();
        zzb = d4Var;
        c2.f(d4.class, d4Var);
    }

    public static /* synthetic */ void q(d4 d4Var, int i4) {
        d4Var.zzd |= 1;
        d4Var.zze = i4;
    }

    public static b4 r() {
        return (b4) zzb.k();
    }

    public static /* synthetic */ void s(d4 d4Var, String str) {
        d4Var.zzd |= 8;
        d4Var.zzh = str;
    }

    public static /* synthetic */ void t(d4 d4Var, String str) {
        str.getClass();
        d4Var.zzd |= 2;
        d4Var.zzf = str;
    }

    public static /* synthetic */ void u(d4 d4Var) {
        d4Var.zzd |= 32;
        d4Var.zzj = 0;
    }

    public static /* synthetic */ void v(d4 d4Var, int i4) {
        d4Var.zzd |= 16;
        d4Var.zzi = i4;
    }

    public static void w(d4 d4Var, c4 c4Var) {
        d4Var.zzg = c4Var.f17964a;
        d4Var.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", n1.f18049d, "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new d4();
        }
        if (i10 == 4) {
            return new b4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
