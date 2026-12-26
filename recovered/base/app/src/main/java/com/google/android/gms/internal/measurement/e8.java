package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e8 extends f1 {
    private static final e8 zzi;
    private static volatile f2 zzj;
    private int zzb;
    private j8 zze;
    private g8 zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        e8 e8Var = new e8();
        zzi = e8Var;
        f1.o(e8.class, e8Var);
    }

    public static e8 B() {
        return zzi;
    }

    public final String A() {
        return this.zzh;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 8;
        this.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new e8();
        }
        if (i10 == 4) {
            return new d8(zzi);
        }
        if (i10 == 5) {
            return zzi;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzj;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (e8.class) {
            try {
                e1Var = zzj;
                if (e1Var == null) {
                    e1Var = new e1(zzi);
                    zzj = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final j8 u() {
        j8 j8Var = this.zze;
        return j8Var == null ? j8.A() : j8Var;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final g8 w() {
        g8 g8Var = this.zzf;
        return g8Var == null ? g8.C() : g8Var;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final boolean y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
