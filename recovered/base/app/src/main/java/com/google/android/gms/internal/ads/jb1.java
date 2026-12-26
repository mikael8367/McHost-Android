package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jb1 extends fp1 {
    private static final jb1 zzf;
    private int zza;
    private gb1 zzb;
    private oq1 zzc;
    private mp1 zzd = eq1.f7700e;
    private lp1 zze = vp1.f13967e;

    static {
        jb1 jb1Var = new jb1();
        zzf = jb1Var;
        fp1.t(jb1.class, jb1Var);
    }

    public static ib1 z() {
        return (ib1) zzf.p();
    }

    public final /* synthetic */ void A(gb1 gb1Var) {
        this.zzb = gb1Var;
        this.zza |= 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(ArrayDeque arrayDeque) {
        lp1 lp1Var = this.zze;
        if (!((io1) lp1Var).f9117a) {
            this.zze = fp1.k(lp1Var);
        }
        ho1.e(arrayDeque, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004%", new Object[]{"zza", "zzb", "zzc", "zzd", oq1.class, "zze"});
        }
        if (iD == 3) {
            return new jb1();
        }
        if (iD != 4) {
            return null;
        }
        return new ib1(zzf);
    }
}
