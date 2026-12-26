package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a8 extends f1 {
    private static final a8 zzj;
    private static volatile f2 zzk;
    private int zzb;
    private int zze;
    private p1 zzf;
    private p1 zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        a8 a8Var = new a8();
        zzj = a8Var;
        f1.o(a8.class, a8Var);
    }

    public a8() {
        i2 i2Var = i2.f17312e;
        this.zzf = i2Var;
        this.zzg = i2Var;
    }

    public final c8 A(int i4) {
        return (c8) this.zzg.get(i4);
    }

    public final void B(int i4, i8 i8Var) {
        p1 p1Var = this.zzf;
        if (!((m0) p1Var).f17442a) {
            this.zzf = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzf.set(i4, i8Var);
    }

    public final void C(int i4, c8 c8Var) {
        p1 p1Var = this.zzg;
        if (!((m0) p1Var).f17442a) {
            this.zzg = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzg.set(i4, c8Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zze", "zzf", i8.class, "zzg", c8.class, "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new a8();
        }
        if (i10 == 4) {
            return new z7(zzj);
        }
        if (i10 == 5) {
            return zzj;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzk;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (a8.class) {
            try {
                e1Var = zzk;
                if (e1Var == null) {
                    e1Var = new e1(zzj);
                    zzk = e1Var;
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

    public final List v() {
        return this.zzf;
    }

    public final int w() {
        return this.zzf.size();
    }

    public final i8 x(int i4) {
        return (i8) this.zzf.get(i4);
    }

    public final p1 y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzg.size();
    }
}
