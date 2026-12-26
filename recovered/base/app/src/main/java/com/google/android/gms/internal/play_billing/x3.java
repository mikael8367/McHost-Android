package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x3 extends c2 {
    private static final x3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private d4 zzh;
    private int zzi;

    static {
        x3 x3Var = new x3();
        zzb = x3Var;
        c2.f(x3.class, x3Var);
    }

    public static /* synthetic */ void q(x3 x3Var, o4 o4Var) {
        x3Var.zzf = o4Var;
        x3Var.zze = 7;
    }

    public static /* synthetic */ void r(x3 x3Var, w4 w4Var) {
        x3Var.zzf = w4Var;
        x3Var.zze = 6;
    }

    public static /* synthetic */ void s(x3 x3Var, int i4) {
        x3Var.zzg = i4 - 1;
        x3Var.zzd |= 1;
    }

    public static w3 t() {
        return (w3) zzb.k();
    }

    public static x3 u(byte[] bArr) {
        return (x3) c2.n(zzb, bArr);
    }

    public static void w(x3 x3Var, f4 f4Var) {
        x3Var.zzi = f4Var.f17997a;
        x3Var.zzd |= 4;
    }

    public static /* synthetic */ void x(x3 x3Var, d4 d4Var) {
        x3Var.zzh = d4Var;
        x3Var.zzd |= 2;
    }

    public static /* synthetic */ void y(x3 x3Var, l4 l4Var) {
        x3Var.zzf = l4Var;
        x3Var.zze = 4;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", n1.f18048c, "zzh", l4.class, "zzi", n1.f18050e, w4.class, o4.class});
        }
        if (i10 == 3) {
            return new x3();
        }
        if (i10 == 4) {
            return new w3(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final o4 v() {
        return this.zze == 7 ? (o4) this.zzf : o4.q();
    }
}
