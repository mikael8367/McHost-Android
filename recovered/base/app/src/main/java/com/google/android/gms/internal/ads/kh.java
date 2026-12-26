package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kh extends fp1 {
    private static final kh zzd;
    private int zza;
    private mp1 zzb = eq1.f7700e;
    private dh zzc;

    static {
        kh khVar = new kh();
        zzd = khVar;
        fp1.t(kh.class, khVar);
    }

    public static jh z() {
        return (jh) zzd.p();
    }

    public final void A(ih ihVar) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(ihVar);
    }

    public final /* synthetic */ void B(dh dhVar) {
        Objects.requireNonNull(dhVar);
        this.zzc = dhVar;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zzb", ih.class, "zzc"});
        }
        if (iD == 3) {
            return new kh();
        }
        if (iD != 4) {
            return null;
        }
        return new jh(zzd);
    }
}
