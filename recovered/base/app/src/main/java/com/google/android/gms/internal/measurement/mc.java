package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mc extends f1 {
    private static final mc zzo;
    private static volatile f2 zzp;
    private int zzb;
    private boolean zzf;
    private p1 zzh;
    private p1 zzi;
    private k1 zzj;
    private nc zzk;
    private boolean zzl;
    private boolean zzm;
    private jc zzn;
    private r0 zze = r0.f17593b;
    private String zzg = "";

    static {
        mc mcVar = new mc();
        zzo = mcVar;
        f1.o(mc.class, mcVar);
    }

    public mc() {
        i2 i2Var = i2.f17312e;
        this.zzh = i2Var;
        this.zzi = i2Var;
        this.zzj = g1.f17211e;
    }

    public static mc t() {
        return zzo;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzo, "\u0004\n\u0000\u0001\u0001\f\n\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", i0.f17296b, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i10 == 3) {
            return new mc();
        }
        if (i10 == 4) {
            return new f8(zzo);
        }
        if (i10 == 5) {
            return zzo;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzp;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (mc.class) {
            try {
                e1Var = zzp;
                if (e1Var == null) {
                    e1Var = new e1(zzo);
                    zzp = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }
}
