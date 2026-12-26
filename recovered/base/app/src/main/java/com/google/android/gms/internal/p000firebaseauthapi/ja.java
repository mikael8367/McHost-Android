package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ja extends u1 {
    private static final ja zzc;
    private static volatile i2 zzd;
    private int zze;
    private ma zzf;
    private int zzg;

    static {
        ja jaVar = new ja();
        zzc = jaVar;
        u1.l(ja.class, jaVar);
    }

    public static /* synthetic */ void u(ja jaVar, ma maVar) {
        jaVar.zzf = maVar;
        jaVar.zze |= 1;
    }

    public static ia v() {
        return (ia) zzc.o();
    }

    public static ja w() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ha.f16483a[i4 - 1]) {
            case 1:
                return new ja();
            case 2:
                return new ia(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ja.class) {
                    try {
                        t1Var = zzd;
                        if (t1Var == null) {
                            t1Var = new t1();
                            zzd = t1Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return t1Var;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    public final int s() {
        return this.zzg;
    }

    public final ma x() {
        ma maVar = this.zzf;
        return maVar == null ? ma.v() : maVar;
    }
}
