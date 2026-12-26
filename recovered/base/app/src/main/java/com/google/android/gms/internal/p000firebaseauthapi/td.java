package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class td extends u1 {
    private static final td zzc;
    private static volatile i2 zzd;
    private String zze = "";
    private f1 zzf = f1.f16410b;
    private int zzg;

    static {
        td tdVar = new td();
        zzc = tdVar;
        u1.l(td.class, tdVar);
    }

    public static sd s() {
        return (sd) zzc.o();
    }

    public static void t(td tdVar, int i4) {
        int i10;
        if (i4 == 6) {
            w1.c();
            throw null;
        }
        switch (i4) {
            case 1:
                i10 = 0;
                break;
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 4;
                break;
            case 6:
                i10 = -1;
                break;
            default:
                throw null;
        }
        tdVar.zzg = i10;
    }

    public static /* synthetic */ void u(td tdVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        tdVar.zzf = f1Var;
    }

    public static /* synthetic */ void v(td tdVar, String str) {
        Objects.requireNonNull(str);
        tdVar.zze = str;
    }

    public static td x() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (rd.f16775a[i4 - 1]) {
            case 1:
                return new td();
            case 2:
                return new sd(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (td.class) {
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

    /* JADX WARN: Code duplicated, block: B:13:0x0014 A[PHI: r2
      0x0014: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:5:0x0006, B:9:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    public final int w() {
        int i4 = this.zzg;
        int i10 = 1;
        if (i4 != 0) {
            int i11 = 2;
            if (i4 != 1) {
                i10 = 3;
                if (i4 != 2) {
                    i11 = 4;
                    if (i4 != 3) {
                        i10 = i4 != 4 ? 0 : 5;
                    } else {
                        i10 = i11;
                    }
                }
            } else {
                i10 = i11;
            }
        }
        if (i10 == 0) {
            return 6;
        }
        return i10;
    }

    public final f1 y() {
        return this.zzf;
    }

    public final String z() {
        return this.zze;
    }
}
