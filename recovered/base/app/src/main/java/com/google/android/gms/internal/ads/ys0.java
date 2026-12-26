package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ys0 extends fp1 {
    private static final ys0 zzd;
    private int zza;
    private mp1 zzb = eq1.f7700e;
    private ar1 zzc;

    static {
        ys0 ys0Var = new ys0();
        zzd = ys0Var;
        fp1.t(ys0.class, ys0Var);
    }

    public static vs0 A() {
        return (vs0) zzd.p();
    }

    public final void B(xs0 xs0Var) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(xs0Var);
    }

    public final void C() {
        this.zzb = eq1.f7700e;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", xs0.class, "zzc"});
        }
        if (iD == 3) {
            return new ys0();
        }
        if (iD != 4) {
            return null;
        }
        return new vs0(zzd);
    }

    public final int z() {
        return this.zzb.size();
    }
}
