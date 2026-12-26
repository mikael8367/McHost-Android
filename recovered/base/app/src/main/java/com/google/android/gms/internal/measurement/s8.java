package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s8 extends f1 {
    private static final s8 zzw;
    private static volatile f2 zzx;
    private int zzb;
    private long zze;
    private String zzf = "";
    private int zzg;
    private p1 zzh;
    private p1 zzi;
    private p1 zzj;
    private String zzk;
    private boolean zzl;
    private p1 zzm;
    private p1 zzn;
    private String zzo;
    private String zzp;
    private n8 zzq;
    private u8 zzr;
    private x8 zzs;
    private v8 zzt;
    private t8 zzu;
    private k1 zzv;

    static {
        s8 s8Var = new s8();
        zzw = s8Var;
        f1.o(s8.class, s8Var);
    }

    public s8() {
        i2 i2Var = i2.f17312e;
        this.zzh = i2Var;
        this.zzi = i2Var;
        this.zzj = i2Var;
        this.zzk = "";
        this.zzm = i2Var;
        this.zzn = i2Var;
        this.zzo = "";
        this.zzp = "";
        this.zzv = g1.f17211e;
    }

    public static r8 K() {
        return (r8) zzw.j();
    }

    public static s8 L() {
        return zzw;
    }

    public final List A() {
        return this.zzj;
    }

    public final p1 B() {
        return this.zzm;
    }

    public final int C() {
        return this.zzm.size();
    }

    public final p1 D() {
        return this.zzn;
    }

    public final String E() {
        return this.zzo;
    }

    public final boolean F() {
        return (this.zzb & 128) != 0;
    }

    public final n8 G() {
        n8 n8Var = this.zzq;
        return n8Var == null ? n8.z() : n8Var;
    }

    public final boolean H() {
        return (this.zzb & 512) != 0;
    }

    public final x8 I() {
        x8 x8Var = this.zzs;
        return x8Var == null ? x8.v() : x8Var;
    }

    public final k1 J() {
        return this.zzv;
    }

    public final void M(int i4, q8 q8Var) {
        p1 p1Var = this.zzi;
        if (!((m0) p1Var).f17442a) {
            this.zzi = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        this.zzi.set(i4, q8Var);
    }

    public final void N() {
        this.zzj = i2.f17312e;
    }

    public final void O() {
        this.zzm = i2.f17312e;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzw, "\u0004\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0006\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b\u0014+", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", w8.class, "zzi", q8.class, "zzj", a8.class, "zzk", "zzl", "zzm", ia.class, "zzn", o8.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
        }
        if (i10 == 3) {
            return new s8();
        }
        if (i10 == 4) {
            return new r8(zzw);
        }
        if (i10 == 5) {
            return zzw;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzx;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (s8.class) {
            try {
                e1Var = zzx;
                if (e1Var == null) {
                    e1Var = new e1(zzw);
                    zzx = e1Var;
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

    public final long u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzb & 2) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final p1 x() {
        return this.zzh;
    }

    public final int y() {
        return this.zzi.size();
    }

    public final q8 z(int i4) {
        return (q8) this.zzi.get(i4);
    }
}
