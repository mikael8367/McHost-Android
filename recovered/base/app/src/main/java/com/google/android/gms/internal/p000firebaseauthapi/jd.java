package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jd extends u1 {
    private static final jd zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        jd jdVar = new jd();
        zzc = jdVar;
        u1.l(jd.class, jdVar);
    }

    public static id y() {
        return (id) zzc.o();
    }

    public static jd z() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (hd.f16484a[i4 - 1]) {
            case 1:
                return new jd();
            case 2:
                return new id(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (jd.class) {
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

    public final bd s() {
        bd bdVar;
        int i4 = this.zzg;
        if (i4 == 0) {
            bdVar = bd.AEAD_UNKNOWN;
        } else if (i4 == 1) {
            bdVar = bd.AES_128_GCM;
        } else if (i4 != 2) {
            bdVar = i4 != 3 ? null : bd.CHACHA20_POLY1305;
        } else {
            bdVar = bd.AES_256_GCM;
        }
        return bdVar == null ? bd.UNRECOGNIZED : bdVar;
    }

    public final dd w() {
        dd ddVar;
        int i4 = this.zzf;
        if (i4 == 0) {
            ddVar = dd.KDF_UNKNOWN;
        } else if (i4 == 1) {
            ddVar = dd.HKDF_SHA256;
        } else if (i4 != 2) {
            ddVar = i4 != 3 ? null : dd.HKDF_SHA512;
        } else {
            ddVar = dd.HKDF_SHA384;
        }
        return ddVar == null ? dd.UNRECOGNIZED : ddVar;
    }

    public final cd x() {
        cd cdVar;
        switch (this.zze) {
            case 0:
                cdVar = cd.KEM_UNKNOWN;
                break;
            case 1:
                cdVar = cd.DHKEM_X25519_HKDF_SHA256;
                break;
            case 2:
                cdVar = cd.DHKEM_P256_HKDF_SHA256;
                break;
            case 3:
                cdVar = cd.DHKEM_P384_HKDF_SHA384;
                break;
            case 4:
                cdVar = cd.DHKEM_P521_HKDF_SHA512;
                break;
            case 5:
                cdVar = cd.X_WING;
                break;
            case 6:
                cdVar = cd.ML_KEM768;
                break;
            case 7:
                cdVar = cd.ML_KEM1024;
                break;
            default:
                cdVar = null;
                break;
        }
        return cdVar == null ? cd.UNRECOGNIZED : cdVar;
    }
}
