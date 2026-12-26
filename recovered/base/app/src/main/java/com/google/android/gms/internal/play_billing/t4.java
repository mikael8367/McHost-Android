package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends c2 {
    private static final t4 zzb;
    private int zzd;
    private d4 zze;
    private long zzf;

    static {
        t4 t4Var = new t4();
        zzb = t4Var;
        c2.f(t4.class, t4Var);
    }

    public static s4 q() {
        return (s4) zzb.k();
    }

    public static /* synthetic */ void r(t4 t4Var, d4 d4Var) {
        t4Var.zze = d4Var;
        t4Var.zzd |= 1;
    }

    public static /* synthetic */ void s(t4 t4Var, long j) {
        t4Var.zzd |= 2;
        t4Var.zzf = j;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new t4();
        }
        if (i10 == 4) {
            return new s4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
