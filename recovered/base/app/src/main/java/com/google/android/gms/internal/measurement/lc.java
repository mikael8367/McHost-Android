package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lc extends f1 {
    private static final l1 zzl = new c1(14);
    private static final lc zzq;
    private static volatile f2 zzr;
    private int zzb;
    private boolean zzf;
    private long zzh;
    private p1 zzi;
    private p1 zzj;
    private k1 zzk;
    private nc zzm;
    private boolean zzn;
    private boolean zzo;
    private jc zzp;
    private r0 zze = r0.f17593b;
    private String zzg = "";

    static {
        lc lcVar = new lc();
        zzq = lcVar;
        f1.o(lc.class, lcVar);
    }

    public lc() {
        i2 i2Var = i2.f17312e;
        this.zzi = i2Var;
        this.zzj = i2Var;
        this.zzk = g1.f17211e;
    }

    public static kc G() {
        return (kc) zzq.j();
    }

    public static lc H() {
        return zzq;
    }

    public final List A() {
        return new m1(this.zzk, zzl);
    }

    public final boolean B() {
        return (this.zzb & 16) != 0;
    }

    public final nc C() {
        nc ncVar = this.zzm;
        return ncVar == null ? nc.v() : ncVar;
    }

    public final boolean D() {
        return this.zzn;
    }

    public final boolean E() {
        return this.zzo;
    }

    public final jc F() {
        jc jcVar = this.zzp;
        return jcVar == null ? jc.u() : jcVar;
    }

    public final /* synthetic */ void I(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzq, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001a\u0006\u001a\u0007ࠬ\bဉ\u0004\nဇ\u0005\u000bဇ\u0006\fဉ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", i0.f17296b, "zzm", "zzn", "zzo", "zzp"});
        }
        if (i10 == 3) {
            return new lc();
        }
        if (i10 == 4) {
            return new kc(zzq);
        }
        if (i10 == 5) {
            return zzq;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzr;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (lc.class) {
            try {
                e1Var = zzr;
                if (e1Var == null) {
                    e1Var = new e1(zzq);
                    zzr = e1Var;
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

    public final r0 u() {
        return this.zze;
    }

    public final boolean v() {
        return this.zzf;
    }

    public final String w() {
        return this.zzg;
    }

    public final long x() {
        return this.zzh;
    }

    public final p1 y() {
        return this.zzi;
    }

    public final p1 z() {
        return this.zzj;
    }
}
