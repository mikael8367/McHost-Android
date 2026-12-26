package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ce extends f1 {
    private static final ce zzj;
    private static volatile f2 zzk;
    private int zzb;
    private long zzh;
    private String zze = "";
    private r0 zzf = r0.f17593b;
    private String zzg = "";
    private p1 zzi = i2.f17312e;

    static {
        ce ceVar = new ce();
        zzj = ceVar;
        f1.o(ce.class, ceVar);
    }

    public static ce A() {
        return zzj;
    }

    public static be z() {
        return (be) zzj.j();
    }

    public final /* synthetic */ void B(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void C(r0 r0Var) {
        r0Var.getClass();
        this.zzb |= 2;
        this.zzf = r0Var;
    }

    public final /* synthetic */ void D(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void E(long j) {
        this.zzb |= 8;
        this.zzh = j;
    }

    public final void F(ee eeVar) {
        p1 p1Var = this.zzi;
        if (!((m0) p1Var).f17442a) {
            this.zzi = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzi.add(eeVar);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", ee.class});
        }
        if (i10 == 3) {
            return new ce();
        }
        if (i10 == 4) {
            return new be(zzj);
        }
        if (i10 == 5) {
            return zzj;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzk;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (ce.class) {
            try {
                e1Var = zzk;
                if (e1Var == null) {
                    e1Var = new e1(zzj);
                    zzk = e1Var;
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

    public final r0 u() {
        return this.zzf;
    }

    public final String v() {
        return this.zzg;
    }

    public final long w() {
        return this.zzh;
    }

    public final p1 x() {
        return this.zzi;
    }

    public final int y() {
        return this.zzi.size();
    }
}
