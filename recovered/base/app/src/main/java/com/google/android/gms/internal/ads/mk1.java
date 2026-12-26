package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mk1 extends fp1 {
    private static final mk1 zze;
    private int zza;
    private ok1 zzb;
    private int zzc;
    private qo1 zzd = qo1.f12119b;

    static {
        mk1 mk1Var = new mk1();
        zze = mk1Var;
        fp1.t(mk1.class, mk1Var);
    }

    public static mk1 C(qo1 qo1Var, yo1 yo1Var) {
        return (mk1) fp1.m(zze, qo1Var, yo1Var);
    }

    public static lk1 D() {
        return (lk1) zze.p();
    }

    public final int A() {
        return this.zzc;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final /* synthetic */ void E(ok1 ok1Var) {
        this.zzb = ok1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void F(int i4) {
        this.zzc = i4;
    }

    public final /* synthetic */ void G(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzd = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new mk1();
        }
        if (iD != 4) {
            return null;
        }
        return new lk1(zze);
    }

    public final ok1 z() {
        ok1 ok1Var = this.zzb;
        return ok1Var == null ? ok1.D() : ok1Var;
    }
}
