package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c8 extends f1 {
    private static final c8 zzm;
    private static volatile f2 zzn;
    private int zzb;
    private int zze;
    private String zzf = "";
    private p1 zzg = i2.f17312e;
    private boolean zzh;
    private g8 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        c8 c8Var = new c8();
        zzm = c8Var;
        f1.o(c8.class, c8Var);
    }

    public static b8 F() {
        return (b8) zzm.j();
    }

    public final g8 A() {
        g8 g8Var = this.zzi;
        return g8Var == null ? g8.C() : g8Var;
    }

    public final boolean B() {
        return this.zzj;
    }

    public final boolean C() {
        return this.zzk;
    }

    public final boolean D() {
        return (this.zzb & 64) != 0;
    }

    public final boolean E() {
        return this.zzl;
    }

    public final /* synthetic */ void G(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void H(int i4, e8 e8Var) {
        p1 p1Var = this.zzg;
        if (!((m0) p1Var).f17442a) {
            this.zzg = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzg.set(i4, e8Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzm, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", e8.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i10 == 3) {
            return new c8();
        }
        if (i10 == 4) {
            return new b8(zzm);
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
        synchronized (c8.class) {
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

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final List w() {
        return this.zzg;
    }

    public final int x() {
        return this.zzg.size();
    }

    public final e8 y(int i4) {
        return (e8) this.zzg.get(i4);
    }

    public final boolean z() {
        return (this.zzb & 8) != 0;
    }
}
