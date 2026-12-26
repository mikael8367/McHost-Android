package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ba extends f1 {
    private static final ba zzg;
    private static volatile f2 zzh;
    private int zzb;
    private int zze;
    private o1 zzf = v1.f17701e;

    static {
        ba baVar = new ba();
        zzg = baVar;
        f1.o(ba.class, baVar);
    }

    public static aa y() {
        return (aa) zzg.j();
    }

    public final void A(List list) {
        RandomAccess randomAccess = this.zzf;
        if (!((m0) randomAccess).f17442a) {
            v1 v1Var = (v1) randomAccess;
            int i4 = v1Var.f17703c;
            this.zzf = v1Var.zzg(i4 + i4);
        }
        l0.d(list, this.zzf);
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zzg, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new ba();
        }
        if (i10 == 4) {
            return new aa(zzg);
        }
        if (i10 == 5) {
            return zzg;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzh;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (ba.class) {
            try {
                e1Var = zzh;
                if (e1Var == null) {
                    e1Var = new e1(zzg);
                    zzh = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final int u() {
        return this.zze;
    }

    public final List v() {
        return this.zzf;
    }

    public final int w() {
        return ((v1) this.zzf).size();
    }

    public final long x(int i4) {
        return ((v1) this.zzf).b(i4);
    }

    public final /* synthetic */ void z(int i4) {
        this.zzb |= 1;
        this.zze = i4;
    }
}
