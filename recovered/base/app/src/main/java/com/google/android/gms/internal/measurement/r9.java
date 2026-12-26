package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r9 extends f1 {
    private static final r9 zzk;
    private static volatile f2 zzl;
    private int zzb;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private p1 zzj = i2.f17312e;

    static {
        r9 r9Var = new r9();
        zzk = r9Var;
        f1.o(r9.class, r9Var);
    }

    public static q9 F() {
        return (q9) zzk.j();
    }

    public final float A() {
        return this.zzh;
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final double C() {
        return this.zzi;
    }

    public final p1 D() {
        return this.zzj;
    }

    public final int E() {
        return this.zzj.size();
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void I() {
        this.zzb &= -3;
        this.zzf = zzk.zzf;
    }

    public final /* synthetic */ void J(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void K() {
        this.zzb &= -5;
        this.zzg = 0L;
    }

    public final /* synthetic */ void L(double d10) {
        this.zzb |= 16;
        this.zzi = d10;
    }

    public final /* synthetic */ void M() {
        this.zzb &= -17;
        this.zzi = 0.0d;
    }

    public final void N(r9 r9Var) {
        p1 p1Var = this.zzj;
        if (!((m0) p1Var).f17442a) {
            this.zzj = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzj.add(r9Var);
    }

    public final void O(ArrayList arrayList) {
        p1 p1Var = this.zzj;
        if (!((m0) p1Var).f17442a) {
            this.zzj = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        l0.d(arrayList, this.zzj);
    }

    public final void P() {
        this.zzj = i2.f17312e;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", r9.class});
        }
        if (i10 == 3) {
            return new r9();
        }
        if (i10 == 4) {
            return new q9(zzk);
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
        synchronized (r9.class) {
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

    public final String u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final boolean x() {
        return (this.zzb & 4) != 0;
    }

    public final long y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
