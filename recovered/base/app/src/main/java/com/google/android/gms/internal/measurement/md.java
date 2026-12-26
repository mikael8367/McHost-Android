package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class md extends f1 {
    private static final md zze;
    private static volatile f2 zzf;
    private p1 zzb = i2.f17312e;

    static {
        md mdVar = new md();
        zze = mdVar;
        f1.o(md.class, mdVar);
    }

    public static md u(byte[] bArr, x0 x0Var) {
        return (md) f1.e(zze, bArr, x0Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zze, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i10 == 3) {
            return new md();
        }
        if (i10 == 4) {
            return new f8(zze);
        }
        if (i10 == 5) {
            return zze;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzf;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (md.class) {
            try {
                e1Var = zzf;
                if (e1Var == null) {
                    e1Var = new e1(zze);
                    zzf = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final List t() {
        return this.zzb;
    }
}
