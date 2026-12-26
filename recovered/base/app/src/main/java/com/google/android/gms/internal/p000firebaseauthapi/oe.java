package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oe extends u1 {
    private static final oe zzc;
    private static volatile i2 zzd;
    private String zze = "";

    static {
        oe oeVar = new oe();
        zzc = oeVar;
        u1.l(oe.class, oeVar);
    }

    public static ne s() {
        return (ne) zzc.o();
    }

    public static oe t(f1 f1Var, p1 p1Var) {
        return (oe) u1.e(zzc, f1Var, p1Var);
    }

    public static /* synthetic */ void u(oe oeVar, String str) {
        Objects.requireNonNull(str);
        oeVar.zze = str;
    }

    public static oe v() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (me.f16654a[i4 - 1]) {
            case 1:
                return new oe();
            case 2:
                return new ne(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (oe.class) {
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

    public final String w() {
        return this.zze;
    }
}
