package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ks1 extends fp1 {
    private static final ks1 zzQ;
    private is1 zzA;
    private mp1 zzB;
    private or1 zzC;
    private String zzD;
    private ir1 zzE;
    private mp1 zzF;
    private int zzG;
    private mp1 zzH;
    private mp1 zzI;
    private long zzJ;
    private js1 zzK;
    private yr1 zzL;
    private String zzM;
    private hs1 zzN;
    private mp1 zzO;
    private int zza;
    private int zzb;
    private int zzc;
    private mr1 zzg;
    private mp1 zzh;
    private mp1 zzi;
    private String zzj;
    private bs1 zzk;
    private boolean zzl;
    private mp1 zzm;
    private String zzn;
    private boolean zzo;
    private boolean zzp;
    private qo1 zzu;
    private fs1 zzv;
    private boolean zzw;
    private String zzx;
    private mp1 zzy;
    private mp1 zzz;
    private byte zzP = 2;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";

    static {
        ks1 ks1Var = new ks1();
        zzQ = ks1Var;
        fp1.t(ks1.class, ks1Var);
    }

    public ks1() {
        eq1 eq1Var = eq1.f7700e;
        this.zzh = eq1Var;
        this.zzi = eq1Var;
        this.zzj = "";
        this.zzm = eq1Var;
        this.zzn = "";
        this.zzu = qo1.f12119b;
        this.zzx = "";
        this.zzy = eq1Var;
        this.zzz = eq1Var;
        this.zzB = eq1Var;
        this.zzD = "";
        this.zzF = eq1Var;
        this.zzH = eq1Var;
        this.zzI = eq1Var;
        this.zzM = "";
        this.zzO = eq1Var;
    }

    public static jr1 C() {
        return (jr1) zzQ.p();
    }

    public final List A() {
        return this.zzh;
    }

    public final String B() {
        return this.zzj;
    }

    public final /* synthetic */ void D(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    public final /* synthetic */ void F(mr1 mr1Var) {
        this.zzg = mr1Var;
        this.zza |= 32;
    }

    public final void G(ds1 ds1Var) {
        mp1 mp1Var = this.zzh;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzh = mp1Var.zzh(size + size);
        }
        this.zzh.add(ds1Var);
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzj = str;
    }

    public final /* synthetic */ void I() {
        this.zza &= -65;
        this.zzj = zzQ.zzj;
    }

    public final /* synthetic */ void J(bs1 bs1Var) {
        this.zzk = bs1Var;
        this.zza |= 128;
    }

    public final /* synthetic */ void K(fs1 fs1Var) {
        this.zzv = fs1Var;
        this.zza |= 8192;
    }

    public final void L(ArrayList arrayList) {
        mp1 mp1Var = this.zzy;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzy = mp1Var.zzh(size + size);
        }
        ho1.e(arrayList, this.zzy);
    }

    public final void M(ArrayList arrayList) {
        mp1 mp1Var = this.zzz;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzz = mp1Var.zzh(size + size);
        }
        ho1.e(arrayList, this.zzz);
    }

    public final /* synthetic */ void N(int i4) {
        this.zzb = i4 - 1;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 0) {
            return Byte.valueOf(this.zzP);
        }
        if (iD == 1) {
            this.zzP = fp1Var == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iD == 2) {
            return new fq1(zzQ, "\u0001$\u0000\u0001\u0001%$\u0000\n\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001d᠌\u0014\u001e\u001b\u001f\u001b ဂ\u0015!ဉ\u0016\"ဉ\u0017#ဈ\u0018$ဉ\u0019%\u001b", new Object[]{"zza", "zzd", "zze", "zzf", "zzh", ds1.class, "zzl", "zzm", "zzn", "zzo", "zzp", "zzb", gr1.f8359l, "zzc", gr1.f8354f, "zzg", "zzj", "zzk", "zzu", "zzi", ns1.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", ps1.class, "zzC", "zzD", "zzE", "zzF", pr1.class, "zzG", gr1.f8363p, "zzH", xr1.class, "zzI", zr1.class, "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", gs1.class});
        }
        if (iD == 3) {
            return new ks1();
        }
        if (iD != 4) {
            return null;
        }
        return new jr1(zzQ);
    }

    public final String z() {
        return this.zzd;
    }
}
