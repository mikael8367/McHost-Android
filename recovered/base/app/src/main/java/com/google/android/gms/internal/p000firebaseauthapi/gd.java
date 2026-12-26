package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gd extends u1 {
    private static final gd zzc;
    private static volatile i2 zzd;
    private int zze;
    private jd zzf;

    static {
        gd gdVar = new gd();
        zzc = gdVar;
        u1.l(gd.class, gdVar);
    }

    public static gd s(f1 f1Var, p1 p1Var) {
        return (gd) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void t(gd gdVar, jd jdVar) {
        gdVar.zzf = jdVar;
        gdVar.zze |= 1;
    }

    public static fd u() {
        return (fd) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ed.f16403a[i4 - 1]) {
            case 1:
                return new gd();
            case 2:
                return new fd(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (gd.class) {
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

    public final jd v() {
        jd jdVar = this.zzf;
        return jdVar == null ? jd.z() : jdVar;
    }
}
