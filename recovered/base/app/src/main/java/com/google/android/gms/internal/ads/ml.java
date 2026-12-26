package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ml extends fp1 {
    private static final ml zzF;
    public static final int zza = 9;
    public static final int zzb = 10;
    public static final int zzc = 11;
    public static final int zzd = 12;
    public static final int zze = 13;
    public static final int zzf = 14;
    public static final int zzg = 15;
    public static final int zzh = 16;
    public static final int zzi = 17;
    public static final int zzj = 18;
    public static final int zzk = 19;
    public static final int zzl = 20;
    public static final int zzm = 21;
    private uj zzA;
    private sj zzB;
    private ak zzC;
    private bl zzD;
    private tk zzE;
    private int zzn;
    private int zzo;
    private int zzu;
    private hk zzw;
    private jl zzy;
    private kl zzz;
    private String zzp = "";
    private int zzv = 1000;
    private lp1 zzx = vp1.f13967e;

    static {
        ml mlVar = new ml();
        zzF = mlVar;
        fp1.t(ml.class, mlVar);
    }

    public static ll K() {
        return (ll) zzF.p();
    }

    public final void A(String str) {
        Objects.requireNonNull(str);
        this.zzn |= 2;
        this.zzp = str;
    }

    public final sj B() {
        sj sjVar = this.zzB;
        return sjVar == null ? sj.z() : sjVar;
    }

    public final void C(tk tkVar) {
        this.zzE = tkVar;
        this.zzn |= 2048;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D(ArrayList arrayList) {
        lp1 lp1Var = this.zzx;
        if (!((io1) lp1Var).f9117a) {
            this.zzx = fp1.k(lp1Var);
        }
        ho1.e(arrayList, this.zzx);
    }

    public final void E() {
        this.zzx = vp1.f13967e;
    }

    public final void F(jl jlVar) {
        this.zzy = jlVar;
        this.zzn |= 32;
    }

    public final void G(sj sjVar) {
        this.zzB = sjVar;
        this.zzn |= 256;
    }

    public final void H(ak akVar) {
        this.zzC = akVar;
        this.zzn |= 512;
    }

    public final void I(bl blVar) {
        this.zzD = blVar;
        this.zzn |= 1024;
    }

    public final String J() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzF, "\u0004\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzn", "zzo", "zzp", "zzu", "zzv", qd.f12015y, "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE"});
        }
        if (iD == 3) {
            return new ml();
        }
        if (iD != 4) {
            return null;
        }
        return new ll(zzF);
    }

    public final jl z() {
        jl jlVar = this.zzy;
        return jlVar == null ? jl.z() : jlVar;
    }
}
