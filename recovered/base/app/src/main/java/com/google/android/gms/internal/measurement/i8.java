package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i8 extends f1 {
    private static final i8 zzk;
    private static volatile f2 zzl;
    private int zzb;
    private int zze;
    private String zzf = "";
    private e8 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        i8 i8Var = new i8();
        zzk = i8Var;
        f1.o(i8.class, i8Var);
    }

    public static h8 B() {
        return (h8) zzk.j();
    }

    public final boolean A() {
        return this.zzj;
    }

    public final /* synthetic */ void C(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new i8();
        }
        if (i10 == 4) {
            return new h8(zzk);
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
        synchronized (i8.class) {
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

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final e8 w() {
        e8 e8Var = this.zzg;
        return e8Var == null ? e8.B() : e8Var;
    }

    public final boolean x() {
        return this.zzh;
    }

    public final boolean y() {
        return this.zzi;
    }

    public final boolean z() {
        return (this.zzb & 32) != 0;
    }
}
