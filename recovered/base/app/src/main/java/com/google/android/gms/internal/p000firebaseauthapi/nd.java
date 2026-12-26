package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nd extends u1 {
    private static final nd zzc;
    private static volatile i2 zzd;
    private int zze;
    private int zzf;
    private qd zzg;
    private f1 zzh = f1.f16410b;

    static {
        nd ndVar = new nd();
        zzc = ndVar;
        u1.l(nd.class, ndVar);
    }

    public static i2 A() {
        return (i2) zzc.h(7);
    }

    public static nd t(f1 f1Var, p1 p1Var) {
        return (nd) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void v(nd ndVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        ndVar.zzh = i1Var;
    }

    public static /* synthetic */ void w(nd ndVar, qd qdVar) {
        ndVar.zzg = qdVar;
        ndVar.zze |= 1;
    }

    public static md x() {
        return (md) zzc.o();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (kd.f16583a[i4 - 1]) {
            case 1:
                return new nd();
            case 2:
                return new md(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (nd.class) {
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

    public final qd y() {
        qd qdVar = this.zzg;
        return qdVar == null ? qd.A() : qdVar;
    }

    public final f1 z() {
        return this.zzh;
    }
}
