package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends c2 {
    private static final b1 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        b1 b1Var = new b1();
        zzb = b1Var;
        c2.f(b1.class, b1Var);
    }

    public static b1 q(byte[] bArr) {
        return (b1) c2.n(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002<\u0000", new Object[]{"zze", "zzd", c1.class});
        }
        if (i10 == 3) {
            return new b1();
        }
        if (i10 == 4) {
            return new a1(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final c1 r() {
        return this.zzd == 2 ? (c1) this.zze : c1.q();
    }
}
