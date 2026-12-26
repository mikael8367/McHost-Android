package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wx0 extends fp1 {
    private static final wx0 zzn;
    private int zza;
    private String zzb = "";
    private long zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private lp1 zzk;
    private lp1 zzl;
    private lp1 zzm;

    static {
        wx0 wx0Var = new wx0();
        zzn = wx0Var;
        fp1.t(wx0.class, wx0Var);
    }

    public wx0() {
        vp1 vp1Var = vp1.f13967e;
        this.zzk = vp1Var;
        this.zzl = vp1Var;
        this.zzm = vp1Var;
    }

    public static wx0 Q() {
        return zzn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(long j) {
        lp1 lp1Var = this.zzm;
        if (!((io1) lp1Var).f9117a) {
            this.zzm = fp1.k(lp1Var);
        }
        ((vp1) this.zzm).d(j);
    }

    public final void B() {
        this.zzm = vp1.f13967e;
    }

    public final String C() {
        return this.zzb;
    }

    public final long D() {
        return this.zzc;
    }

    public final int E() {
        return this.zzd;
    }

    public final boolean F() {
        return this.zze;
    }

    public final boolean G() {
        return this.zzf;
    }

    public final long H() {
        return this.zzg;
    }

    public final long I() {
        return this.zzh;
    }

    public final long J() {
        return this.zzi;
    }

    public final boolean K() {
        return (this.zza & 64) != 0;
    }

    public final lp1 L() {
        return this.zzk;
    }

    public final int M() {
        return ((vp1) this.zzk).size();
    }

    public final int N() {
        return ((vp1) this.zzl).size();
    }

    public final lp1 O() {
        return this.zzm;
    }

    public final int P() {
        return ((vp1) this.zzm).size();
    }

    public final /* synthetic */ void R(String str) {
        Objects.requireNonNull(str);
        this.zzb = str;
    }

    public final /* synthetic */ void S(long j) {
        this.zza |= 1;
        this.zzc = j;
    }

    public final /* synthetic */ void T(int i4) {
        this.zza |= 2;
        this.zzd = i4;
    }

    public final /* synthetic */ void U() {
        this.zza |= 4;
        this.zze = true;
    }

    public final /* synthetic */ void V(boolean z2) {
        this.zza |= 8;
        this.zzf = true;
    }

    public final /* synthetic */ void W(long j) {
        this.zza |= 16;
        this.zzg = j;
    }

    public final /* synthetic */ void X(long j) {
        this.zzh = j;
    }

    public final /* synthetic */ void Y(long j) {
        this.zza |= 32;
        this.zzi = j;
    }

    public final /* synthetic */ void Z(long j) {
        this.zza |= 64;
        this.zzj = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(long j) {
        lp1 lp1Var = this.zzk;
        if (!((io1) lp1Var).f9117a) {
            this.zzk = fp1.k(lp1Var);
        }
        ((vp1) this.zzk).d(j);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzn, "\u0004\f\u0000\u0001\u0001\f\f\u0000\u0003\u0000\u0001Ȉ\u0002ဂ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဂ\u0004\u0007\u0002\bဂ\u0005\tဂ\u0006\n%\u000b%\f%", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (iD == 3) {
            return new wx0();
        }
        if (iD != 4) {
            return null;
        }
        return new vx0(zzn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j) {
        lp1 lp1Var = this.zzl;
        if (!((io1) lp1Var).f9117a) {
            this.zzl = fp1.k(lp1Var);
        }
        ((vp1) this.zzl).d(j);
    }
}
