package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e9 extends f1 {
    private static final e9 zzl;
    private static volatile f2 zzm;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        e9 e9Var = new e9();
        zzl = e9Var;
        f1.o(e9.class, e9Var);
    }

    public static d9 A() {
        return (d9) zzl.j();
    }

    public static e9 B() {
        return zzl;
    }

    public final /* synthetic */ void C(boolean z2) {
        this.zzb |= 1;
        this.zze = z2;
    }

    public final /* synthetic */ void D(boolean z2) {
        this.zzb |= 2;
        this.zzf = z2;
    }

    public final /* synthetic */ void E(boolean z2) {
        this.zzb |= 4;
        this.zzg = z2;
    }

    public final /* synthetic */ void F(boolean z2) {
        this.zzb |= 8;
        this.zzh = z2;
    }

    public final /* synthetic */ void G(boolean z2) {
        this.zzb |= 16;
        this.zzi = z2;
    }

    public final /* synthetic */ void H(boolean z2) {
        this.zzb |= 32;
        this.zzj = z2;
    }

    public final /* synthetic */ void I(boolean z2) {
        this.zzb |= 64;
        this.zzk = z2;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzl, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new e9();
        }
        if (i10 == 4) {
            return new d9(zzl);
        }
        if (i10 == 5) {
            return zzl;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzm;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (e9.class) {
            try {
                e1Var = zzm;
                if (e1Var == null) {
                    e1Var = new e1(zzl);
                    zzm = e1Var;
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

    public final boolean u() {
        return this.zzf;
    }

    public final boolean v() {
        return this.zzg;
    }

    public final boolean w() {
        return this.zzh;
    }

    public final boolean x() {
        return this.zzi;
    }

    public final boolean y() {
        return this.zzj;
    }

    public final boolean z() {
        return this.zzk;
    }
}
