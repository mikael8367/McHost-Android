package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ub extends f1 {
    private static final ub zzl;
    private static volatile f2 zzm;
    private int zzb;
    private String zze = "";
    private r0 zzf = r0.f17593b;
    private String zzg = "";
    private p1 zzh;
    private p1 zzi;
    private boolean zzj;
    private long zzk;

    static {
        ub ubVar = new ub();
        zzl = ubVar;
        f1.o(ub.class, ubVar);
    }

    public ub() {
        i2 i2Var = i2.f17312e;
        this.zzh = i2Var;
        this.zzi = i2Var;
    }

    public static tb z() {
        return (tb) zzl.j();
    }

    public final /* synthetic */ void A(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void B(q0 q0Var) {
        q0Var.getClass();
        this.zzb |= 2;
        this.zzf = q0Var;
    }

    public final /* synthetic */ void C(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final void D(wb wbVar) {
        p1 p1Var = this.zzh;
        if (!((m0) p1Var).f17442a) {
            this.zzh = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzh.add(wbVar);
    }

    public final void E(String str) {
        str.getClass();
        p1 p1Var = this.zzi;
        if (!((m0) p1Var).f17442a) {
            this.zzi = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzi.add(str);
    }

    public final /* synthetic */ void F(boolean z2) {
        this.zzb |= 8;
        this.zzj = z2;
    }

    public final /* synthetic */ void G(long j) {
        this.zzb |= 16;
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
            return new j2(zzl, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"zzb", "zzg", "zze", "zzf", "zzh", wb.class, "zzi", "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new ub();
        }
        if (i10 == 4) {
            return new tb(zzl);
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
        synchronized (ub.class) {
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

    public final String t() {
        return this.zze;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final r0 v() {
        return this.zzf;
    }

    public final String w() {
        return this.zzg;
    }

    public final p1 x() {
        return this.zzh;
    }

    public final long y() {
        return this.zzk;
    }
}
