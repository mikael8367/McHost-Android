package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uc extends f1 {
    private static final uc zze;
    private static volatile f2 zzf;
    private x1 zzb = x1.f17781b;

    static {
        uc ucVar = new uc();
        zze = ucVar;
        f1.o(uc.class, ucVar);
    }

    public static uc u() {
        return zze;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final Object s(int i4) {
        f2 e1Var;
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new j2(zze, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"zzb", sc.f17639a});
        }
        if (i10 == 3) {
            return new uc();
        }
        if (i10 == 4) {
            return new tc(zze);
        }
        if (i10 == 5) {
            return zze;
        }
        if (i10 != 6) {
            throw null;
        }
        f2 f2Var = zzf;
        if (f2Var != null) {
            return f2Var;
        }
        synchronized (uc.class) {
            try {
                e1Var = zzf;
                if (e1Var == null) {
                    e1Var = new e1(zze);
                    zzf = e1Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return e1Var;
    }

    public final rc t(String str, rc rcVar) {
        str.getClass();
        rc rcVar2 = (rc) this.zzb.get(str);
        return rcVar2 != null ? rcVar2 : rcVar;
    }

    public final x1 v() {
        x1 x1Var = this.zzb;
        if (!x1Var.f17782a) {
            this.zzb = x1Var.c();
        }
        return this.zzb;
    }
}
