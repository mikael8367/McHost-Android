package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ue extends u1 {
    private static final ue zzc;
    private static volatile i2 zzd;
    private int zze;
    private String zzf = "";
    private wd zzg;

    static {
        ue ueVar = new ue();
        zzc = ueVar;
        u1.l(ue.class, ueVar);
    }

    public static ue t(f1 f1Var, p1 p1Var) {
        return (ue) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(ue ueVar, wd wdVar) {
        Objects.requireNonNull(wdVar);
        ueVar.zzg = wdVar;
        ueVar.zze |= 1;
    }

    public static /* synthetic */ void v(ue ueVar, String str) {
        Objects.requireNonNull(str);
        ueVar.zzf = str;
    }

    public static te w() {
        return (te) zzc.o();
    }

    public static ue x() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (se.f16816a[i4 - 1]) {
            case 1:
                return new ue();
            case 2:
                return new te(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (ue.class) {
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

    public final wd s() {
        wd wdVar = this.zzg;
        return wdVar == null ? wd.y() : wdVar;
    }

    public final String y() {
        return this.zzf;
    }
}
