package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q4 extends c2 {
    private static final q4 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private i4 zzg;
    private j4 zzh;

    static {
        q4 q4Var = new q4();
        zzb = q4Var;
        c2.f(q4.class, q4Var);
    }

    public static /* synthetic */ void q(q4 q4Var, u4 u4Var) {
        q4Var.zzf = u4Var;
        q4Var.zze = 4;
    }

    public static p4 r() {
        return (p4) zzb.k();
    }

    public static /* synthetic */ void s(q4 q4Var, x3 x3Var) {
        q4Var.zzf = x3Var;
        q4Var.zze = 2;
    }

    public static /* synthetic */ void t(q4 q4Var, a4 a4Var) {
        q4Var.zzf = a4Var;
        q4Var.zze = 3;
    }

    public static /* synthetic */ void u(q4 q4Var, e4 e4Var) {
        e4Var.getClass();
        q4Var.zzf = e4Var;
        q4Var.zze = 7;
    }

    public static /* synthetic */ void v(q4 q4Var, i4 i4Var) {
        i4Var.getClass();
        q4Var.zzg = i4Var;
        q4Var.zzd |= 1;
    }

    public static /* synthetic */ void w(q4 q4Var, t4 t4Var) {
        q4Var.zzf = t4Var;
        q4Var.zze = 8;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", x3.class, a4.class, u4.class, g4.class, "zzh", e4.class, t4.class});
        }
        if (i10 == 3) {
            return new q4();
        }
        if (i10 == 4) {
            return new p4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
