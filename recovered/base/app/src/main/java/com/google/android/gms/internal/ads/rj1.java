package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rj1 extends fp1 {
    private static final rj1 zzc;
    private int zza;
    private mp1 zzb = eq1.f7700e;

    static {
        rj1 rj1Var = new rj1();
        zzc = rj1Var;
        fp1.t(rj1.class, rj1Var);
    }

    public static oj1 z() {
        return (oj1) zzc.p();
    }

    public final /* synthetic */ void A(int i4) {
        this.zza = i4;
    }

    public final void B(qj1 qj1Var) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(qj1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", qj1.class});
        }
        if (iD == 3) {
            return new rj1();
        }
        if (iD != 4) {
            return null;
        }
        return new oj1(zzc);
    }
}
