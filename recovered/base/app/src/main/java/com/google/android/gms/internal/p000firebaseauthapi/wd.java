package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wd extends u1 {
    private static final wd zzc;
    private static volatile i2 zzd;
    private String zze = "";
    private f1 zzf = f1.f16410b;
    private int zzg;

    static {
        wd wdVar = new wd();
        zzc = wdVar;
        u1.l(wd.class, wdVar);
    }

    public static vd s() {
        return (vd) zzc.o();
    }

    public static vd t(wd wdVar) {
        s1 s1VarO = zzc.o();
        s1VarO.b(wdVar);
        return (vd) s1VarO;
    }

    public static wd u(byte[] bArr, p1 p1Var) {
        return (wd) u1.f(zzc, bArr, p1Var);
    }

    public static /* synthetic */ void w(wd wdVar, f1 f1Var) {
        Objects.requireNonNull(f1Var);
        wdVar.zzf = f1Var;
    }

    public static /* synthetic */ void x(wd wdVar, String str) {
        Objects.requireNonNull(str);
        wdVar.zze = str;
    }

    public static wd y() {
        return zzc;
    }

    public final f1 A() {
        return this.zzf;
    }

    public final String B() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u1
    public final Object h(int i4) {
        i2 t1Var;
        switch (ud.f16879a[i4 - 1]) {
            case 1:
                return new wd();
            case 2:
                return new vd(zzc);
            case 3:
                return new m2(zzc, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                i2 i2Var = zzd;
                if (i2Var != null) {
                    return i2Var;
                }
                synchronized (wd.class) {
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

    public final int z() {
        int iF = hc.f(this.zzg);
        if (iF == 0) {
            return 7;
        }
        return iF;
    }
}
