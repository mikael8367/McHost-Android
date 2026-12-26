package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 extends fp1 {
    private static final fr1 zzb;
    private mp1 zza = eq1.f7700e;

    static {
        fr1 fr1Var = new fr1();
        zzb = fr1Var;
        fp1.t(fr1.class, fr1Var);
    }

    public static er1 z() {
        return (er1) zzb.p();
    }

    public final void A(dr1 dr1Var) {
        mp1 mp1Var = this.zza;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zza = mp1Var.zzh(size + size);
        }
        this.zza.add(dr1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", dr1.class});
        }
        if (iD == 3) {
            return new fr1();
        }
        if (iD != 4) {
            return null;
        }
        return new er1(zzb);
    }
}
