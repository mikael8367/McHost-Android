package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u9 extends f1 {
    private static final u9 zzi;
    private static volatile f2 zzj;
    private int zzb;
    private p1 zze = i2.f17312e;
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        u9 u9Var = new u9();
        zzi = u9Var;
        f1.o(u9.class, u9Var);
    }

    public static t9 A() {
        return (t9) zzi.j();
    }

    public static t9 B(u9 u9Var) {
        d1 d1VarJ = zzi.j();
        d1VarJ.g(u9Var);
        return (t9) d1VarJ;
    }

    public final /* synthetic */ void C(int i4, w9 w9Var) {
        I();
        this.zze.set(i4, w9Var);
    }

    public final /* synthetic */ void D(w9 w9Var) {
        I();
        this.zze.add(w9Var);
    }

    public final /* synthetic */ void E(ArrayList arrayList) {
        I();
        l0.d(arrayList, this.zze);
    }

    public final void F() {
        this.zze = i2.f17312e;
    }

    public final /* synthetic */ void G(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzf = str;
    }

    public final /* synthetic */ void H(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzg = str;
    }

    public final void I() {
        p1 p1Var = this.zze;
        if (((m0) p1Var).f17442a) {
            return;
        }
        this.zze = com.google.android.gms.internal.ads.hc.s(p1Var);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzi, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zze", w9.class, "zzf", "zzg", "zzh", i0.f17304k});
        }
        if (i10 == 3) {
            return new u9();
        }
        if (i10 == 4) {
            return new t9(zzi);
        }
        if (i10 == 5) {
            return zzi;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzj;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (u9.class) {
            try {
                e1Var = zzj;
                if (e1Var == null) {
                    e1Var = new e1(zzi);
                    zzj = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final List t() {
        return this.zze;
    }

    public final int u() {
        return this.zze.size();
    }

    public final w9 v(int i4) {
        return (w9) this.zze.get(i4);
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final String x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final String z() {
        return this.zzg;
    }
}
