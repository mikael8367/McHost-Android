package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kt0 extends fp1 {
    private static final kt0 zzc;
    private mp1 zza = eq1.f7700e;
    private long zzb;

    static {
        kt0 kt0Var = new kt0();
        zzc = kt0Var;
        fp1.t(kt0.class, kt0Var);
    }

    public static jt0 z() {
        return (jt0) zzc.p();
    }

    public final void A(ks0 ks0Var) {
        mp1 mp1Var = this.zza;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zza = mp1Var.zzh(size + size);
        }
        this.zza.add(ks0Var);
    }

    public final /* synthetic */ void B(long j) {
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"zza", ks0.class, "zzb"});
        }
        if (iD == 3) {
            return new kt0();
        }
        if (iD != 4) {
            return null;
        }
        return new jt0(zzc);
    }
}
