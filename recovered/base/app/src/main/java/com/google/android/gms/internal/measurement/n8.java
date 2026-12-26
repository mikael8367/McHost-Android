package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n8 extends f1 {
    private static final n8 zzj;
    private static volatile f2 zzk;
    private int zzb;
    private p1 zze;
    private p1 zzf;
    private p1 zzg;
    private boolean zzh;
    private p1 zzi;

    static {
        n8 n8Var = new n8();
        zzj = n8Var;
        f1.o(n8.class, n8Var);
    }

    public n8() {
        i2 i2Var = i2.f17312e;
        this.zze = i2Var;
        this.zzf = i2Var;
        this.zzg = i2Var;
        this.zzi = i2Var;
    }

    public static n8 z() {
        return zzj;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zze", k8.class, "zzf", l8.class, "zzg", m8.class, "zzh", "zzi", k8.class});
        }
        if (i10 == 3) {
            return new n8();
        }
        if (i10 == 4) {
            return new f8(zzj);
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
        synchronized (n8.class) {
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

    public final List t() {
        return this.zze;
    }

    public final List u() {
        return this.zzf;
    }

    public final List v() {
        return this.zzg;
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final boolean x() {
        return this.zzh;
    }

    public final p1 y() {
        return this.zzi;
    }
}
