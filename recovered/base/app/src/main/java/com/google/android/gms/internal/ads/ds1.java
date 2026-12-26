package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ds1 extends fp1 {
    private static final ds1 zzl;
    private int zza;
    private int zzb;
    private ur1 zzd;
    private wr1 zze;
    private int zzf;
    private int zzi;
    private byte zzk = 2;
    private String zzc = "";
    private jp1 zzg = gp1.f8340e;
    private String zzh = "";
    private mp1 zzj = eq1.f7700e;

    static {
        ds1 ds1Var = new ds1();
        zzl = ds1Var;
        fp1.t(ds1.class, ds1Var);
    }

    public static cs1 B() {
        return (cs1) zzl.p();
    }

    public final int A() {
        return this.zzj.size();
    }

    public final /* synthetic */ void C(int i4) {
        this.zza |= 1;
        this.zzb = i4;
    }

    public final /* synthetic */ void D(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzc = str;
    }

    public final /* synthetic */ void E(ur1 ur1Var) {
        this.zzd = ur1Var;
        this.zza |= 4;
    }

    public final void F(String str) {
        Objects.requireNonNull(str);
        mp1 mp1Var = this.zzj;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzj = mp1Var.zzh(size + size);
        }
        this.zzj.add(str);
    }

    public final /* synthetic */ void G(int i4) {
        this.zzi = i4 - 1;
        this.zza |= 64;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (iD == 1) {
            this.zzk = fp1Var == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iD == 2) {
            return new fq1(zzl, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", gr1.f8360m, "zzj"});
        }
        if (iD == 3) {
            return new ds1();
        }
        if (iD != 4) {
            return null;
        }
        return new cs1(zzl);
    }

    public final String z() {
        return this.zzc;
    }
}
