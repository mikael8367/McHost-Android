package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yd extends u1 {
    private static final yd zzc;
    private static volatile i2 zzd;
    private int zzg;
    private boolean zzh;
    private String zze = "";
    private String zzf = "";
    private String zzi = "";

    static {
        yd ydVar = new yd();
        zzc = ydVar;
        u1.l(yd.class, ydVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (xd.f16958a[i4 - 1]) {
            case 1:
                return new yd();
            case 2:
                return new sb(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (yd.class) {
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
