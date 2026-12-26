package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class da extends f1 {
    private static final da zzh;
    private static volatile f2 zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        da daVar = new da();
        zzh = daVar;
        f1.o(da.class, daVar);
    }

    public static ca u() {
        return (ca) zzh.j();
    }

    public static da v() {
        return zzh;
    }

    public final /* synthetic */ void A(int i4) {
        this.zzg = i4 - 1;
        this.zzb |= 4;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", i0.f17308o, "zzf", i0.f17306m, "zzg", i0.f17307n});
        }
        if (i10 == 3) {
            return new da();
        }
        if (i10 == 4) {
            return new ca(zzh);
        }
        if (i10 == 5) {
            return zzh;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzi;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (da.class) {
            try {
                e1Var = zzi;
                if (e1Var == null) {
                    e1Var = new e1(zzh);
                    zzi = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final int t() {
        int i4 = com.google.android.gms.internal.ads.hc.i(this.zzf);
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public final void w(int i4) {
        this.zzf = com.google.android.gms.internal.ads.hc.o(i4);
        this.zzb |= 2;
    }

    public final int x() {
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

    /* JADX WARN: Code duplicated, block: B:15:0x0017 A[PHI: r3
      0x0017: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    public final int y() {
        int i4;
        int i10 = this.zzg;
        if (i10 != 0) {
            i4 = 2;
            if (i10 != 1) {
                int i11 = 3;
                if (i10 != 2) {
                    i4 = 4;
                    if (i10 != 3) {
                        i11 = 5;
                        if (i10 != 4) {
                            i4 = i10 != 5 ? 0 : 6;
                        } else {
                            i4 = i11;
                        }
                    }
                } else {
                    i4 = i11;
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

    public final /* synthetic */ void z(int i4) {
        this.zze = i4 - 1;
        this.zzb |= 1;
    }
}
