package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jc extends f1 {
    private static final jc zzf;
    private static volatile f2 zzg;
    private int zzb;
    private boolean zze;

    static {
        jc jcVar = new jc();
        zzf = jcVar;
        f1.o(jc.class, jcVar);
    }

    public static jc u() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i10 == 3) {
            return new jc();
        }
        if (i10 == 4) {
            return new f8(zzf);
        }
        if (i10 == 5) {
            return zzf;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzg;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (jc.class) {
            try {
                e1Var = zzg;
                if (e1Var == null) {
                    e1Var = new e1(zzf);
                    zzg = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final boolean t() {
        return this.zze;
    }
}
