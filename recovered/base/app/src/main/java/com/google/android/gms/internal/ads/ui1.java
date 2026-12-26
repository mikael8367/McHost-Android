package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ui1 extends fp1 {
    public static final /* synthetic */ int zza = 0;
    private static final ui1 zzf;
    private int zzb;
    private int zzc;
    private qo1 zzd = qo1.f12119b;
    private wi1 zze;

    static {
        ui1 ui1Var = new ui1();
        zzf = ui1Var;
        fp1.t(ui1.class, ui1Var);
    }

    public static ui1 C(qo1 qo1Var, yo1 yo1Var) {
        return (ui1) fp1.m(zzf, qo1Var, yo1Var);
    }

    public static ti1 D() {
        return (ti1) zzf.p();
    }

    public final qo1 A() {
        return this.zzd;
    }

    public final wi1 B() {
        wi1 wi1Var = this.zze;
        return wi1Var == null ? wi1.D() : wi1Var;
    }

    public final /* synthetic */ void E(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzd = qo1Var;
    }

    public final /* synthetic */ void F(wi1 wi1Var) {
        this.zze = wi1Var;
        this.zzb |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzb", "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new ui1();
        }
        if (iD != 4) {
            return null;
        }
        return new ti1(zzf);
    }

    public final int z() {
        return this.zzc;
    }
}
