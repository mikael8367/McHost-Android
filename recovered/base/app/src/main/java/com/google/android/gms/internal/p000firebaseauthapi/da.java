package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class da extends u1 {
    private static final da zzc;
    private static volatile i2 zzd;
    private int zze;
    private ja zzf;
    private wc zzg;

    static {
        da daVar = new da();
        zzc = daVar;
        u1.l(da.class, daVar);
    }

    public static ca s() {
        return (ca) zzc.o();
    }

    public static da t(f1 f1Var, p1 p1Var) {
        return (da) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(da daVar, ja jaVar) {
        daVar.zzf = jaVar;
        daVar.zze |= 1;
    }

    public static /* synthetic */ void v(da daVar, wc wcVar) {
        daVar.zzg = wcVar;
        daVar.zze |= 2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ba.f16262a[i4 - 1]) {
            case 1:
                return new da();
            case 2:
                return new ca(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (da.class) {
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

    public final ja w() {
        ja jaVar = this.zzf;
        return jaVar == null ? ja.w() : jaVar;
    }

    public final wc x() {
        wc wcVar = this.zzg;
        return wcVar == null ? wc.y() : wcVar;
    }
}
