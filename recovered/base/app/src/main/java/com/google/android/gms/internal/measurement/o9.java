package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o9 extends f1 {
    private static final o9 zzm;
    private static volatile f2 zzn;
    private int zzb;
    private p1 zze = i2.f17312e;
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    static {
        o9 o9Var = new o9();
        zzm = o9Var;
        f1.o(o9.class, o9Var);
    }

    public static n9 J() {
        return (n9) zzm.j();
    }

    public final long A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final long C() {
        return this.zzh;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final int E() {
        return this.zzi;
    }

    public final boolean F() {
        return (this.zzb & 32) != 0;
    }

    public final long G() {
        return this.zzk;
    }

    public final boolean H() {
        return (this.zzb & 64) != 0;
    }

    public final long I() {
        return this.zzl;
    }

    public final /* synthetic */ void K(int i4, r9 r9Var) {
        u();
        this.zze.set(i4, r9Var);
    }

    public final /* synthetic */ void L(r9 r9Var) {
        r9Var.getClass();
        u();
        this.zze.add(r9Var);
    }

    public final /* synthetic */ void M(Iterable iterable) {
        u();
        l0.d(iterable, this.zze);
    }

    public final void N() {
        this.zze = i2.f17312e;
    }

    public final /* synthetic */ void O(int i4) {
        u();
        this.zze.remove(i4);
    }

    public final /* synthetic */ void P(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void Q(long j) {
        this.zzb |= 2;
        this.zzg = j;
    }

    public final /* synthetic */ void R(long j) {
        this.zzb |= 4;
        this.zzh = j;
    }

    public final /* synthetic */ void S(long j) {
        this.zzb |= 16;
        this.zzj = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zzb |= 32;
        this.zzk = j;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zze", r9.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i10 == 3) {
            return new o9();
        }
        if (i10 == 4) {
            return new n9(zzm);
        }
        if (i10 == 5) {
            return zzm;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzn;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (o9.class) {
            try {
                e1Var = zzn;
                if (e1Var == null) {
                    e1Var = new e1(zzm);
                    zzn = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final /* synthetic */ void t(long j) {
        this.zzb |= 64;
        this.zzl = j;
    }

    public final void u() {
        p1 p1Var = this.zze;
        if (((m0) p1Var).f17442a) {
            return;
        }
        this.zze = com.google.android.gms.internal.ads.hc.s(p1Var);
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return this.zze.size();
    }

    public final r9 x(int i4) {
        return (r9) this.zze.get(i4);
    }

    public final String y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
