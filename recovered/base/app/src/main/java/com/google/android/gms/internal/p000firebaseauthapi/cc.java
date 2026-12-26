package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cc extends u1 {
    private static final cc zzc;
    private static volatile i2 zzd;
    private int zze;
    private lc zzf;
    private vb zzg;
    private int zzh;

    static {
        cc ccVar = new cc();
        zzc = ccVar;
        u1.l(cc.class, ccVar);
    }

    public static /* synthetic */ void t(cc ccVar, vb vbVar) {
        ccVar.zzg = vbVar;
        ccVar.zze |= 2;
    }

    public static /* synthetic */ void v(cc ccVar, lc lcVar) {
        ccVar.zzf = lcVar;
        ccVar.zze |= 1;
    }

    public static bc x() {
        return (bc) zzc.o();
    }

    public static cc y() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (dc.f16333a[i4 - 1]) {
            case 1:
                return new cc();
            case 2:
                return new bc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (cc.class) {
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

    public final wb s() {
        wb wbVar;
        int i4 = this.zzh;
        if (i4 == 0) {
            wbVar = wb.UNKNOWN_FORMAT;
        } else if (i4 == 1) {
            wbVar = wb.UNCOMPRESSED;
        } else if (i4 != 2) {
            wbVar = i4 != 3 ? null : wb.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        } else {
            wbVar = wb.COMPRESSED;
        }
        return wbVar == null ? wb.UNRECOGNIZED : wbVar;
    }

    public final vb w() {
        vb vbVar = this.zzg;
        return vbVar == null ? vb.u() : vbVar;
    }

    public final lc z() {
        lc lcVar = this.zzf;
        return lcVar == null ? lc.w() : lcVar;
    }
}
