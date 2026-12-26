package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g9 extends f1 {
    private static final g9 zzi;
    private static volatile f2 zzj;
    private int zzb;
    private int zze;
    private z9 zzf;
    private z9 zzg;
    private boolean zzh;

    static {
        g9 g9Var = new g9();
        zzi = g9Var;
        f1.o(g9.class, g9Var);
    }

    public static f9 A() {
        return (f9) zzi.j();
    }

    public final /* synthetic */ void B(int i4) {
        this.zzb |= 1;
        this.zze = i4;
    }

    public final /* synthetic */ void C(z9 z9Var) {
        this.zzf = z9Var;
        this.zzb |= 2;
    }

    public final /* synthetic */ void D(z9 z9Var) {
        this.zzg = z9Var;
        this.zzb |= 4;
    }

    public final /* synthetic */ void E(boolean z2) {
        this.zzb |= 8;
        this.zzh = z2;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzi, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new g9();
        }
        if (i10 == 4) {
            return new f9(zzi);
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
        synchronized (g9.class) {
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

    public final int u() {
        return this.zze;
    }

    public final z9 v() {
        z9 z9Var = this.zzf;
        return z9Var == null ? z9.C() : z9Var;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final z9 x() {
        z9 z9Var = this.zzg;
        return z9Var == null ? z9.C() : z9Var;
    }

    public final boolean y() {
        return (this.zzb & 8) != 0;
    }

    public final boolean z() {
        return this.zzh;
    }
}
