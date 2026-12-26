package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ak extends fp1 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final ak zzv;
    private int zzi;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzp;
    private int zzu;
    private mp1 zzj = eq1.f7700e;
    private String zzn = "";
    private String zzo = "";

    static {
        ak akVar = new ak();
        zzv = akVar;
        fp1.t(ak.class, akVar);
    }

    public static yj z() {
        return (yj) zzv.p();
    }

    public final void A(ArrayList arrayList) {
        mp1 mp1Var = this.zzj;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzj = mp1Var.zzh(size + size);
        }
        ho1.e(arrayList, this.zzj);
    }

    public final void B(int i4) {
        this.zzi |= 1;
        this.zzk = i4;
    }

    public final void C(int i4) {
        this.zzi |= 2;
        this.zzl = i4;
    }

    public final void D(long j) {
        this.zzi |= 4;
        this.zzm = j;
    }

    public final void E(String str) {
        Objects.requireNonNull(str);
        this.zzi |= 8;
        this.zzn = str;
    }

    public final void F() {
        String str = Build.MODEL;
        Objects.requireNonNull(str);
        this.zzi |= 16;
        this.zzo = str;
    }

    public final void G(long j) {
        this.zzi |= 32;
        this.zzp = j;
    }

    public final void H(int i4) {
        this.zzi |= 64;
        this.zzu = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzv, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzi", "zzj", xj.class, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu"});
        }
        if (iD == 3) {
            return new ak();
        }
        if (iD != 4) {
            return null;
        }
        return new yj(zzv);
    }
}
