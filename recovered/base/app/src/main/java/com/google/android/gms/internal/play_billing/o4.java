package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends c2 {
    private static final o4 zzb;
    private int zzd;
    private h2 zze = a3.f17882e;
    private String zzf = "";
    private boolean zzg;

    static {
        o4 o4Var = new o4();
        zzb = o4Var;
        c2.f(o4.class, o4Var);
    }

    public static o4 q() {
        return zzb;
    }

    public static /* synthetic */ void r(o4 o4Var, boolean z2) {
        o4Var.zzd |= 2;
        o4Var.zzg = z2;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", n4.class, "zzf", "zzg"});
        }
        if (i10 == 3) {
            return new o4();
        }
        if (i10 == 4) {
            return new m4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
