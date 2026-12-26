package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sw0 extends fp1 {
    private static final sw0 zzf;
    private int zza;
    private jp1 zzb = gp1.f8340e;
    private String zzc = "";
    private String zzd = "";
    private String zze = "";

    static {
        sw0 sw0Var = new sw0();
        zzf = sw0Var;
        fp1.t(sw0.class, sw0Var);
    }

    public static rw0 z() {
        return (rw0) zzf.p();
    }

    public final void A() {
        RandomAccess randomAccess = this.zzb;
        if (!((io1) randomAccess).f9117a) {
            gp1 gp1Var = (gp1) randomAccess;
            int i4 = gp1Var.f8342c;
            this.zzb = gp1Var.zzh(i4 + i4);
        }
        ((gp1) this.zzb).e(2);
    }

    public final /* synthetic */ void B(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zza", "zzb", qd.f12016z, "zzc", "zzd", "zze"});
        }
        if (iD == 3) {
            return new sw0();
        }
        if (iD != 4) {
            return null;
        }
        return new rw0(zzf);
    }
}
