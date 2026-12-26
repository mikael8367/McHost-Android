package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 extends fp1 {
    private static final wk1 zzd;
    private int zza;
    private int zzb;
    private zk1 zzc;

    static {
        wk1 wk1Var = new wk1();
        zzd = wk1Var;
        fp1.t(wk1.class, wk1Var);
    }

    public static wk1 B(qo1 qo1Var, yo1 yo1Var) {
        return (wk1) fp1.m(zzd, qo1Var, yo1Var);
    }

    public static vk1 C() {
        return (vk1) zzd.p();
    }

    public final zk1 A() {
        zk1 zk1Var = this.zzc;
        return zk1Var == null ? zk1.B() : zk1Var;
    }

    public final /* synthetic */ void D(zk1 zk1Var) {
        this.zzc = zk1Var;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003ဉ\u0000", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new wk1();
        }
        if (iD != 4) {
            return null;
        }
        return new vk1(zzd);
    }

    public final int z() {
        return this.zzb;
    }
}
