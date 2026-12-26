package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zc extends u1 {
    private static final zc zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;

    static {
        zc zcVar = new zc();
        zzc = zcVar;
        u1.l(zc.class, zcVar);
    }

    public static yc w() {
        return (yc) zzc.o();
    }

    public static zc x() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ad.f16210a[i4 - 1]) {
            case 1:
                return new zc();
            case 2:
                return new yc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (zc.class) {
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
        return this.zzf;
    }

    public final tc v() {
        tc tcVarA = tc.a(this.zze);
        return tcVarA == null ? tc.UNRECOGNIZED : tcVarA;
    }
}
