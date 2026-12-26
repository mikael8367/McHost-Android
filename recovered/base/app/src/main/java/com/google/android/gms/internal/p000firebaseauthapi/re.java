package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class re extends u1 {
    private static final re zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private ue zzg;

    static {
        re reVar = new re();
        zzc = reVar;
        u1.l(re.class, reVar);
    }

    public static re t(f1 f1Var, p1 p1Var) {
        return (re) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(re reVar, ue ueVar) {
        reVar.zzg = ueVar;
        reVar.zze |= 1;
    }

    public static qe v() {
        return (qe) zzc.o();
    }

    public static i2 x() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (pe.f16731a[i4 - 1]) {
            case 1:
                return new re();
            case 2:
                return new qe(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (re.class) {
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

    public final ue w() {
        ue ueVar = this.zzg;
        return ueVar == null ? ue.x() : ueVar;
    }
}
