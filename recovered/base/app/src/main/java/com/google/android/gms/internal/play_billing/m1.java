package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends c2 {
    private static final m1 zzb;
    private int zzd;
    private String zze = "";

    static {
        m1 m1Var = new m1();
        zzb = m1Var;
        c2.f(m1.class, m1Var);
    }

    public static l1 q() {
        return (l1) zzb.k();
    }

    public static /* synthetic */ void r(m1 m1Var, String str) {
        m1Var.zzd |= 1;
        m1Var.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i10 == 3) {
            return new m1();
        }
        if (i10 == 4) {
            return new l1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
