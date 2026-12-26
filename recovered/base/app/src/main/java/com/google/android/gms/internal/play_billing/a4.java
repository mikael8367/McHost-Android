package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a4 extends c2 {
    private static final a4 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        a4 a4Var = new a4();
        zzb = a4Var;
        c2.f(a4.class, a4Var);
    }

    public static /* synthetic */ void q(a4 a4Var, int i4) {
        a4Var.zzg = i4 - 1;
        a4Var.zzd |= 1;
    }

    public static y3 r() {
        return (y3) zzb.k();
    }

    public static void t(a4 a4Var, f4 f4Var) {
        a4Var.zzh = f4Var.f17997a;
        a4Var.zzd |= 2;
    }

    public static /* synthetic */ void u(a4 a4Var, l4 l4Var) {
        a4Var.zzf = l4Var;
        a4Var.zze = 2;
    }

    public static /* synthetic */ void v(a4 a4Var, o4 o4Var) {
        a4Var.zzf = o4Var;
        a4Var.zze = 4;
    }

    public static /* synthetic */ void w(a4 a4Var, w4 w4Var) {
        a4Var.zzf = w4Var;
        a4Var.zze = 3;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", n1.f18048c, l4.class, w4.class, o4.class, "zzh", n1.f18050e});
        }
        if (i10 == 3) {
            return new a4();
        }
        if (i10 == 4) {
            return new y3(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final o4 s() {
        return this.zze == 4 ? (o4) this.zzf : o4.q();
    }
}
