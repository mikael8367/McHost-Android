package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j9 extends f1 {
    private static final j9 zzg;
    private static volatile f2 zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        j9 j9Var = new j9();
        zzg = j9Var;
        f1.o(j9.class, j9Var);
    }

    public static i9 t() {
        return (i9) zzg.j();
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", i0.f17303i, "zzf", i0.j});
        }
        if (i10 == 3) {
            return new j9();
        }
        if (i10 == 4) {
            return new i9(zzg);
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
        synchronized (j9.class) {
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

    public final int u() {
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

    public final int v() {
        int i4;
        int i10 = this.zzf;
        if (i10 != 0) {
            i4 = 2;
            if (i10 != 1) {
                i4 = i10 != 2 ? 0 : 3;
            }
        } else {
            i4 = 1;
        }
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public final /* synthetic */ void w(int i4) {
        this.zze = i4 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void x(int i4) {
        this.zzf = i4 - 1;
        this.zzb |= 2;
    }
}
