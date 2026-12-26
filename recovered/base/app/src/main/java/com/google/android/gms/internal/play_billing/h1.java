package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 extends c2 {
    private static final h1 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        h1 h1Var = new h1();
        zzb = h1Var;
        c2.f(h1.class, h1Var);
    }

    public static h1 r(byte[] bArr) {
        return (h1) c2.n(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new h1();
        }
        if (i10 == 4) {
            return new a1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int q() {
        return this.zze;
    }

    public final String s() {
        return this.zzf;
    }
}
