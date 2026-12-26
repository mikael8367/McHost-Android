package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z9 extends f1 {
    private static final z9 zzh;
    private static volatile f2 zzi;
    private o1 zzb;
    private o1 zze;
    private p1 zzf;
    private p1 zzg;

    static {
        z9 z9Var = new z9();
        zzh = z9Var;
        f1.o(z9.class, z9Var);
    }

    public z9() {
        v1 v1Var = v1.f17701e;
        this.zzb = v1Var;
        this.zze = v1Var;
        i2 i2Var = i2.f17312e;
        this.zzf = i2Var;
        this.zzg = i2Var;
    }

    public static y9 B() {
        return (y9) zzh.j();
    }

    public static z9 C() {
        return zzh;
    }

    public final int A() {
        return this.zzg.size();
    }

    public final void D(Iterable iterable) {
        RandomAccess randomAccess = this.zzb;
        if (!((m0) randomAccess).f17442a) {
            v1 v1Var = (v1) randomAccess;
            int i4 = v1Var.f17703c;
            this.zzb = v1Var.zzg(i4 + i4);
        }
        l0.d(iterable, this.zzb);
    }

    public final void E() {
        this.zzb = v1.f17701e;
    }

    public final void F(List list) {
        RandomAccess randomAccess = this.zze;
        if (!((m0) randomAccess).f17442a) {
            v1 v1Var = (v1) randomAccess;
            int i4 = v1Var.f17703c;
            this.zze = v1Var.zzg(i4 + i4);
        }
        l0.d(list, this.zze);
    }

    public final void G() {
        this.zze = v1.f17701e;
    }

    public final void H(ArrayList arrayList) {
        p1 p1Var = this.zzf;
        if (!((m0) p1Var).f17442a) {
            this.zzf = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        l0.d(arrayList, this.zzf);
    }

    public final void I() {
        this.zzf = i2.f17312e;
    }

    public final void J(Iterable iterable) {
        p1 p1Var = this.zzg;
        if (!((m0) p1Var).f17442a) {
            this.zzg = com.google.android.gms.internal.ads.hc.s(p1Var);
        }
        l0.d(iterable, this.zzg);
    }

    public final void K() {
        this.zzg = i2.f17312e;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzh, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zze", "zzf", m9.class, "zzg", ba.class});
        }
        if (i10 == 3) {
            return new z9();
        }
        if (i10 == 4) {
            return new y9(zzh);
        }
        if (i10 == 5) {
            return zzh;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzi;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (z9.class) {
            try {
                e1Var = zzi;
                if (e1Var == null) {
                    e1Var = new e1(zzh);
                    zzi = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final List t() {
        return this.zzb;
    }

    public final int u() {
        return ((v1) this.zzb).size();
    }

    public final List v() {
        return this.zze;
    }

    public final int w() {
        return ((v1) this.zze).size();
    }

    public final p1 x() {
        return this.zzf;
    }

    public final int y() {
        return this.zzf.size();
    }

    public final p1 z() {
        return this.zzg;
    }
}
