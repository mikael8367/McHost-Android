package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lc extends u1 {
    private static final lc zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private f1 zzg = f1.f16410b;

    static {
        lc lcVar = new lc();
        zzc = lcVar;
        u1.l(lc.class, lcVar);
    }

    public static kc s() {
        return (kc) zzc.o();
    }

    public static /* synthetic */ void t(lc lcVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        lcVar.zzg = f1Var;
    }

    public static lc w() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (mc.f16653a[i4 - 1]) {
            case 1:
                return new lc();
            case 2:
                return new kc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (lc.class) {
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

    public final nc x() {
        nc ncVar;
        int i4 = this.zze;
        if (i4 == 0) {
            ncVar = nc.UNKNOWN_CURVE;
        } else if (i4 == 2) {
            ncVar = nc.NIST_P256;
        } else if (i4 == 3) {
            ncVar = nc.NIST_P384;
        } else if (i4 != 4) {
            ncVar = i4 != 5 ? null : nc.CURVE25519;
        } else {
            ncVar = nc.NIST_P521;
        }
        return ncVar == null ? nc.UNRECOGNIZED : ncVar;
    }

    public final tc y() {
        tc tcVarA = tc.a(this.zzf);
        return tcVarA == null ? tc.UNRECOGNIZED : tcVarA;
    }

    public final f1 z() {
        return this.zzg;
    }
}
