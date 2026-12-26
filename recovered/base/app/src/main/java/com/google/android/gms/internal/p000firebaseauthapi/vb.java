package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vb extends u1 {
    private static final vb zzc;
    private static volatile i2 zzd;
    private int zze;
    private wd zzf;

    static {
        vb vbVar = new vb();
        zzc = vbVar;
        u1.l(vb.class, vbVar);
    }

    public static ub s() {
        return (ub) zzc.o();
    }

    public static /* synthetic */ void t(vb vbVar, wd wdVar) {
        Objects.requireNonNull(wdVar);
        vbVar.zzf = wdVar;
        vbVar.zze |= 1;
    }

    public static vb u() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (xb.f16956a[i4 - 1]) {
            case 1:
                return new vb();
            case 2:
                return new ub(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (vb.class) {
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

    public final wd v() {
        wd wdVar = this.zzf;
        return wdVar == null ? wd.y() : wdVar;
    }
}
