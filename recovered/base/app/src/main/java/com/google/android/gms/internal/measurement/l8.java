package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l8 extends f1 {
    private static final l8 zzg;
    private static volatile f2 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        l8 l8Var = new l8();
        zzg = l8Var;
        f1.o(l8.class, l8Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            i0 i0Var = i0.f17300f;
            return new j2(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", i0Var, "zzf", i0Var});
        }
        if (i10 == 3) {
            return new l8();
        }
        if (i10 == 4) {
            return new f8(zzg);
        }
        if (i10 == 5) {
            return zzg;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzh;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (l8.class) {
            try {
                e1Var = zzh;
                if (e1Var == null) {
                    e1Var = new e1(zzg);
                    zzh = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final int t() {
        int iA = fb.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int u() {
        int iA = fb.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
