package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ie extends u1 {
    private static final ie zzc;
    private static volatile i2 zzd;
    private int zze;
    private x1 zzf = j2.f16531e;

    static {
        ie ieVar = new ie();
        zzc = ieVar;
        u1.l(ie.class, ieVar);
    }

    public static void t(ie ieVar, ge geVar) {
        x1 x1Var = ieVar.zzf;
        if (!((d1) x1Var).f16302a) {
            j2 j2Var = (j2) x1Var;
            ieVar.zzf = j2Var.b(j2Var.f16533c << 1);
        }
        ((j2) ieVar.zzf).add(geVar);
    }

    public static he u() {
        return (he) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ee.f16404a[i4 - 1]) {
            case 1:
                return new ie();
            case 2:
                return new he(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", ge.class});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ie.class) {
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
}
