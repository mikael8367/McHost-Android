package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wb extends f1 {
    private static final wb zzh;
    private static volatile f2 zzi;
    private int zzb;
    private Object zzf;
    private int zze = 0;
    private String zzg = "";

    static {
        wb wbVar = new wb();
        zzh = wbVar;
        f1.o(wb.class, wbVar);
    }

    public static wb A() {
        return zzh;
    }

    public static vb z() {
        return (vb) zzh.j();
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzg = str;
    }

    public final /* synthetic */ void C(long j) {
        this.zze = 1;
        this.zzf = Long.valueOf(j);
    }

    public final /* synthetic */ void D(boolean z2) {
        this.zze = 2;
        this.zzf = Boolean.valueOf(z2);
    }

    public final /* synthetic */ void E(double d10) {
        this.zze = 3;
        this.zzf = Double.valueOf(d10);
    }

    public final /* synthetic */ void F(String str) {
        str.getClass();
        this.zze = 4;
        this.zzf = str;
    }

    public final /* synthetic */ void G(q0 q0Var) {
        q0Var.getClass();
        this.zze = 5;
        this.zzf = q0Var;
    }

    public final int H() {
        int i4 = this.zze;
        if (i4 == 0) {
            return 6;
        }
        int i10 = 1;
        if (i4 != 1) {
            i10 = 2;
            if (i4 != 2) {
                i10 = 3;
                if (i4 != 3) {
                    i10 = 4;
                    if (i4 != 4) {
                        i10 = 5;
                        if (i4 != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzh, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"zzf", "zze", "zzb", "zzg"});
        }
        if (i10 == 3) {
            return new wb();
        }
        if (i10 == 4) {
            return new vb(zzh);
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
        synchronized (wb.class) {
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

    public final String t() {
        return this.zzg;
    }

    public final long u() {
        if (this.zze == 1) {
            return ((Long) this.zzf).longValue();
        }
        return 0L;
    }

    public final boolean v() {
        if (this.zze == 2) {
            return ((Boolean) this.zzf).booleanValue();
        }
        return false;
    }

    public final double w() {
        if (this.zze == 3) {
            return ((Double) this.zzf).doubleValue();
        }
        return 0.0d;
    }

    public final String x() {
        return this.zze == 4 ? (String) this.zzf : "";
    }

    public final r0 y() {
        return this.zze == 5 ? (r0) this.zzf : r0.f17593b;
    }
}
