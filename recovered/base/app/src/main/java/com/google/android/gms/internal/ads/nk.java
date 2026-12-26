package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nk extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final nk zzh;
    private int zzd;
    private int zze;
    private qk zzf;
    private sk zzg;

    static {
        nk nkVar = new nk();
        zzh = nkVar;
        fp1.t(nk.class, nkVar);
    }

    public static mk A() {
        return (mk) zzh.p();
    }

    public final void B() {
        this.zze = t.f.d(2);
        this.zzd |= 1;
    }

    public final void C(qk qkVar) {
        Objects.requireNonNull(qkVar);
        this.zzf = qkVar;
        this.zzd |= 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", qd.f12012v, "zzf", "zzg"});
        }
        if (iD == 3) {
            return new nk();
        }
        if (iD != 4) {
            return null;
        }
        return new mk(zzh);
    }

    public final void z(sk skVar) {
        this.zzg = skVar;
        this.zzd |= 4;
    }
}
