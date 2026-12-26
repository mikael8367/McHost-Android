package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oh1 extends fp1 {
    private static final oh1 zze;
    private int zza;
    private int zzb;
    private sh1 zzc;
    private qo1 zzd = qo1.f12119b;

    static {
        oh1 oh1Var = new oh1();
        zze = oh1Var;
        fp1.t(oh1.class, oh1Var);
    }

    public static nh1 C() {
        return (nh1) zze.p();
    }

    public static oh1 D() {
        return zze;
    }

    public final sh1 A() {
        sh1 sh1Var = this.zzc;
        return sh1Var == null ? sh1.B() : sh1Var;
    }

    public final qo1 B() {
        return this.zzd;
    }

    public final /* synthetic */ void E(sh1 sh1Var) {
        this.zzc = sh1Var;
        this.zza |= 1;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzd = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new oh1();
        }
        if (iD != 4) {
            return null;
        }
        return new nh1(zze);
    }

    public final int z() {
        return this.zzb;
    }
}
