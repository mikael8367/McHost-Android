package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wc extends u1 {
    private static final wc zzc;
    private static volatile i2 zzd;
    private int zze;
    private zc zzf;
    private int zzg;
    private int zzh;

    static {
        wc wcVar = new wc();
        zzc = wcVar;
        u1.l(wc.class, wcVar);
    }

    public static wc t(f1 f1Var, p1 p1Var) {
        return (wc) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void v(wc wcVar, zc zcVar) {
        wcVar.zzf = zcVar;
        wcVar.zze |= 1;
    }

    public static vc x() {
        return (vc) zzc.o();
    }

    public static wc y() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (xc.f16957a[i4 - 1]) {
            case 1:
                return new wc();
            case 2:
                return new vc(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (wc.class) {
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

    public final int w() {
        return this.zzh;
    }

    public final zc z() {
        zc zcVar = this.zzf;
        return zcVar == null ? zc.x() : zcVar;
    }
}
