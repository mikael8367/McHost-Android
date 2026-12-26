package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o8 extends f1 {
    private static final o8 zzh;
    private static volatile f2 zzi;
    private int zzb;
    private String zze = "";
    private p1 zzf = i2.f17312e;
    private boolean zzg;

    static {
        o8 o8Var = new o8();
        zzh = o8Var;
        f1.o(o8.class, o8Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zze", "zzf", v8.class, "zzg"});
        }
        if (i10 == 3) {
            return new o8();
        }
        if (i10 == 4) {
            return new f8(zzh);
        }
        if (i10 == 5) {
            return zzh;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzi;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (o8.class) {
            try {
                e1Var = zzi;
                if (e1Var == null) {
                    e1Var = new e1(zzh);
                    zzi = e1Var;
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
}
