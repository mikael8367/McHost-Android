package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ge extends u1 {
    private static final ge zzc;
    private static volatile i2 zzd;
    private String zze = "";
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ge geVar = new ge();
        zzc = geVar;
        u1.l(ge.class, geVar);
    }

    public static /* synthetic */ void t(ge geVar, String str) {
        Objects.requireNonNull(str);
        geVar.zze = str;
    }

    public static fe w() {
        return (fe) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ee.f16404a[i4 - 1]) {
            case 1:
                return new ge();
            case 2:
                return new fe(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ge.class) {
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
