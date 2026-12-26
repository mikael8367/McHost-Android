package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g4 extends c2 {
    private static final g4 zzb;
    private int zzd;
    private int zzf;
    private d4 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private g2 zzg = d2.f17969e;
    private h2 zzh = a3.f17882e;

    static {
        g4 g4Var = new g4();
        zzb = g4Var;
        c2.f(g4.class, g4Var);
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", n1.f18051f, "zzg", n1.f18050e, "zzh", r4.class, "zzi", "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new g4();
        }
        if (i10 == 4) {
            return new a1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
