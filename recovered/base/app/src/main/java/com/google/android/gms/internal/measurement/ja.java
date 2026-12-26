package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ja extends f1 {
    private static final ja zzk;
    private static volatile f2 zzl;
    private int zzb;
    private int zze;
    private p1 zzf = i2.f17312e;
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        ja jaVar = new ja();
        zzk = jaVar;
        f1.o(ja.class, jaVar);
    }

    public final double A() {
        return this.zzj;
    }

    public final int B() {
        int i4;
        int i10 = this.zze;
        if (i10 != 0) {
            i4 = 2;
            if (i10 != 1) {
                if (i10 != 2) {
                    i4 = 4;
                    if (i10 != 3) {
                        i4 = i10 != 4 ? 0 : 5;
                    }
                } else {
                    i4 = 3;
                }
            }
        } else {
            i4 = 1;
        }
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zze", i0.f17309p, "zzf", ja.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new ja();
        }
        if (i10 == 4) {
            return new f8(zzk);
        }
        if (i10 == 5) {
            return zzk;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzl;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (ja.class) {
            try {
                e1Var = zzl;
                if (e1Var == null) {
                    e1Var = new e1(zzk);
                    zzl = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final List t() {
        return this.zzf;
    }

    public final String u() {
        return this.zzg;
    }

    public final boolean v() {
        return (this.zzb & 4) != 0;
    }

    public final String w() {
        return this.zzh;
    }

    public final boolean x() {
        return (this.zzb & 8) != 0;
    }

    public final boolean y() {
        return this.zzi;
    }

    public final boolean z() {
        return (this.zzb & 16) != 0;
    }
}
