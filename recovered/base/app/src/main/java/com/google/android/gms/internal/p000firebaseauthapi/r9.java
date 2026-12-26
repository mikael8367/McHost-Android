package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r9 extends u1 {
    private static final r9 zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private f1 zzg = f1.f16410b;
    private x9 zzh;

    static {
        r9 r9Var = new r9();
        zzc = r9Var;
        u1.l(r9.class, r9Var);
    }

    public static r9 t(f1 f1Var, p1 p1Var) {
        return (r9) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(r9 r9Var, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        r9Var.zzg = i1Var;
    }

    public static /* synthetic */ void v(r9 r9Var, x9 x9Var) {
        r9Var.zzh = x9Var;
        r9Var.zze |= 1;
    }

    public static q9 w() {
        return (q9) zzc.o();
    }

    public static i2 z() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (p9.f16730a[i4 - 1]) {
            case 1:
                return new r9();
            case 2:
                return new q9(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (r9.class) {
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
        x9 x9Var = this.zzh;
        return x9Var == null ? x9.v() : x9Var;
    }

    public final f1 y() {
        return this.zzg;
    }
}
