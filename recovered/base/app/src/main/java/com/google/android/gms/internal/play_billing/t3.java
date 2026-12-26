package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends c2 {
    private static final t3 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        t3 t3Var = new t3();
        zzb = t3Var;
        c2.f(t3.class, t3Var);
    }

    public static s3 q() {
        return (s3) zzb.k();
    }

    public static t3 r() {
        return zzb;
    }

    public static /* synthetic */ void s(t3 t3Var, String str) {
        str.getClass();
        t3Var.zzd = 3;
        t3Var.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"zze", "zzd", i3.class, o2.class});
        }
        if (i10 == 3) {
            return new t3();
        }
        if (i10 == 4) {
            return new s3(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
