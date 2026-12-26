package com.google.android.gms.internal.ads;

import android.os.Build;
import com.google.protobuf.CodedOutputStream;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pd extends fp1 {
    private static final pd zzu;
    private int zza;
    private long zzc;
    private int zzg;
    private long zzi;
    private long zzl;
    private long zzm;
    private int zzo;
    private int zzp;
    private mp1 zzb = eq1.f7700e;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private jp1 zzn = gp1.f8340e;

    static {
        pd pdVar = new pd();
        zzu = pdVar;
        fp1.t(pd.class, pdVar);
    }

    public static od z() {
        return (od) zzu.p();
    }

    public final void A(xd xdVar) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(xdVar);
    }

    public final void B() {
        this.zzb = eq1.f7700e;
    }

    public final /* synthetic */ void C(long j) {
        this.zza |= 1;
        this.zzc = j;
    }

    public final /* synthetic */ void D(String str) {
        String str2 = Build.MODEL;
        Objects.requireNonNull(str2);
        this.zza |= 2;
        this.zzd = str2;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zze = str;
    }

    public final /* synthetic */ void F(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zzf = str;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzh = str;
    }

    public final /* synthetic */ void H(long j) {
        this.zza |= 64;
        this.zzi = j;
    }

    public final /* synthetic */ void I(String str) {
        Objects.requireNonNull(str);
        this.zza |= 128;
        this.zzj = str;
    }

    public final /* synthetic */ void J(String str) {
        Objects.requireNonNull(str);
        this.zza |= 256;
        this.zzk = str;
    }

    public final /* synthetic */ void K(long j) {
        this.zza |= 512;
        this.zzl = j;
    }

    public final /* synthetic */ void L(long j) {
        this.zza |= 1024;
        this.zzm = j;
    }

    public final void M(jp1 jp1Var) {
        RandomAccess randomAccess = this.zzn;
        if (!((io1) randomAccess).f9117a) {
            gp1 gp1Var = (gp1) randomAccess;
            int i4 = gp1Var.f8342c;
            this.zzn = gp1Var.zzh(i4 + i4);
        }
        ho1.e(jp1Var, this.zzn);
    }

    public final /* synthetic */ void N(int i4) {
        this.zzg = i4 - 1;
        this.zza |= 16;
    }

    public final void O(int i4) {
        this.zzo = i4 - 2;
        this.zza |= 2048;
    }

    public final /* synthetic */ void P(int i4) {
        this.zzp = 1;
        this.zza |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzu, "\u0004\u000f\u0000\u0001\bB\u000f\u0000\u0002\u0000\b\u001b\u0015ဂ\u0000\u0016ဈ\u0001\u0017ဈ\u0002\u0018ဈ\u0003\u0019᠌\u0004(ဈ\u0005)ဂ\u0006<ဈ\u0007=ဈ\b>ဂ\t?ဂ\n@'Aဌ\u000bBဌ\f", new Object[]{"zza", "zzb", xd.class, "zzc", "zzd", "zze", "zzf", "zzg", qd.f11995d, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (iD == 3) {
            return new pd();
        }
        if (iD != 4) {
            return null;
        }
        return new od(zzu);
    }
}
