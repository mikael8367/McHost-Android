package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l4 extends c2 {
    private static final l4 zzb;
    private int zzd;
    private int zze;

    static {
        l4 l4Var = new l4();
        zzb = l4Var;
        c2.f(l4.class, l4Var);
    }

    public static k4 q() {
        return (k4) zzb.k();
    }

    public static /* synthetic */ void r(l4 l4Var, int i4) {
        l4Var.zze = i4 - 1;
        l4Var.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", n1.f18052g});
        }
        if (i10 == 3) {
            return new l4();
        }
        if (i10 == 4) {
            return new k4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
