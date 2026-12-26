package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nd extends fp1 {
    private static final nd zzj;
    private int zza;
    private int zzb;
    private boolean zze;
    private vd zzg;
    private yd zzh;
    private boolean zzi;
    private boolean zzc = true;
    private String zzd = "unknown_host";
    private boolean zzf = true;

    static {
        nd ndVar = new nd();
        zzj = ndVar;
        fp1.t(nd.class, ndVar);
    }

    public static md D() {
        return (md) zzj.p();
    }

    public final boolean A() {
        return this.zze;
    }

    public final vd B() {
        vd vdVar = this.zzg;
        return vdVar == null ? vd.C() : vdVar;
    }

    public final void C() {
        if (this.zzh == null) {
            int i4 = yd.f14834a;
        }
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    public final /* synthetic */ void F(boolean z2) {
        this.zza |= 8;
        this.zze = z2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzj, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zza", "zzb", qd.f11993b, "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (iD == 3) {
            return new nd();
        }
        if (iD != 4) {
            return null;
        }
        return new md(zzj);
    }

    public final String z() {
        return this.zzd;
    }
}
