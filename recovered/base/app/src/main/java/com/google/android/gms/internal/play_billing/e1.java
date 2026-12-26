package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends c2 {
    private static final e1 zzb;
    private int zzd;
    private m1 zze;
    private m1 zzf;
    private int zzg;

    static {
        e1 e1Var = new e1();
        zzb = e1Var;
        c2.f(e1.class, e1Var);
    }

    public static d1 q() {
        return (d1) zzb.k();
    }

    public static /* synthetic */ void r(e1 e1Var, m1 m1Var) {
        e1Var.zze = m1Var;
        e1Var.zzd |= 1;
    }

    public static /* synthetic */ void s(e1 e1Var, m1 m1Var) {
        e1Var.zzf = m1Var;
        e1Var.zzd |= 2;
    }

    public static /* synthetic */ void t(e1 e1Var, int i4) {
        e1Var.zzg = i4 - 1;
        e1Var.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", n1.f18047b});
        }
        if (i10 == 3) {
            return new e1();
        }
        if (i10 == 4) {
            return new d1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
