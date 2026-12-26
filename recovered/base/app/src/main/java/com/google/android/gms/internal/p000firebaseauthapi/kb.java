package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kb extends u1 {
    private static final kb zzc;
    private static volatile i2 zzd;
    private int zze;
    private f1 zzf = f1.f16410b;

    static {
        kb kbVar = new kb();
        zzc = kbVar;
        u1.l(kb.class, kbVar);
    }

    public static kb t(f1 f1Var, p1 p1Var) {
        return (kb) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(kb kbVar, i1 i1Var) {
        Objects.requireNonNull(i1Var);
        kbVar.zzf = i1Var;
    }

    public static jb v() {
        return (jb) zzc.o();
    }

    public static i2 x() {
        return (i2) zzc.h(7);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ib.f16517a[i4 - 1]) {
            case 1:
                return new kb();
            case 2:
                return new jb(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (kb.class) {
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
        return this.zze;
    }

    public final f1 w() {
        return this.zzf;
    }
}
