package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class be extends u1 {
    private static final be zzc;
    private static volatile i2 zzd;
    private int zze;
    private td zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        be beVar = new be();
        zzc = beVar;
        u1.l(be.class, beVar);
    }

    public static ae A() {
        return (ae) zzc.o();
    }

    public static /* synthetic */ void v(be beVar, td tdVar) {
        beVar.zzf = tdVar;
        beVar.zze |= 1;
    }

    public final int B() {
        int iF = hc.f(this.zzi);
        if (iF == 0) {
            return 7;
        }
        return iF;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (zd.f17025a[i4 - 1]) {
            case 1:
                return new be();
            case 2:
                return new ae(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (be.class) {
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

    public final boolean s() {
        return (this.zze & 1) != 0;
    }

    public final int t() {
        return this.zzh;
    }

    public final td y() {
        td tdVar = this.zzf;
        return tdVar == null ? td.x() : tdVar;
    }

    public final int z() {
        int i4 = this.zzg;
        int i10 = 1;
        if (i4 != 0) {
            if (i4 != 1) {
                i10 = 3;
                if (i4 != 2) {
                    i10 = i4 != 3 ? 0 : 4;
                }
            } else {
                i10 = 2;
            }
        }
        if (i10 == 0) {
            return 5;
        }
        return i10;
    }
}
