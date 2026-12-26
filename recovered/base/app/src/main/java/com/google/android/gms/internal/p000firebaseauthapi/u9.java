package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u9 extends u1 {
    private static final u9 zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private x9 zzg;

    static {
        u9 u9Var = new u9();
        zzc = u9Var;
        u1.l(u9.class, u9Var);
    }

    public static u9 t(f1 f1Var, p1 p1Var) {
        return (u9) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void v(u9 u9Var, x9 x9Var) {
        u9Var.zzg = x9Var;
        u9Var.zze |= 1;
    }

    public static t9 w() {
        return (t9) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (s9.f16815a[i4 - 1]) {
            case 1:
                return new u9();
            case 2:
                return new t9(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (u9.class) {
                    try {
                        t1Var = zzd;
                        if (t1Var == null) {
                            t1Var = new t1();
                            zzd = t1Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return t1Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final int s() {
        return this.zzf;
    }

    public final x9 x() {
        x9 x9Var = this.zzg;
        return x9Var == null ? x9.v() : x9Var;
    }
}
