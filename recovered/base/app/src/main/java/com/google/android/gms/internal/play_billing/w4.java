package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w4 extends c2 {
    private static final w4 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        w4 w4Var = new w4();
        zzb = w4Var;
        c2.f(w4.class, w4Var);
    }

    public static v4 q() {
        return (v4) zzb.k();
    }

    public static /* synthetic */ void r(w4 w4Var, boolean z2) {
        w4Var.zzd |= 8;
        w4Var.zzh = z2;
    }

    public static /* synthetic */ void s(w4 w4Var, int i4) {
        w4Var.zzd |= 16;
        w4Var.zzi = i4;
    }

    public static /* synthetic */ void t(w4 w4Var, long j) {
        w4Var.zzd |= 4;
        w4Var.zzg = j;
    }

    public static /* synthetic */ void u(w4 w4Var) {
        w4Var.zzd |= 32;
        w4Var.zzj = 0;
    }

    public static /* synthetic */ void v(w4 w4Var) {
        w4Var.zzd |= 2;
        w4Var.zzf = true;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new w4();
        }
        if (i10 == 4) {
            return new v4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
