package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qj1 extends fp1 {
    private static final qj1 zze;
    private String zza = "";
    private int zzb;
    private int zzc;
    private int zzd;

    static {
        qj1 qj1Var = new qj1();
        zze = qj1Var;
        fp1.t(qj1.class, qj1Var);
    }

    public static pj1 z() {
        return (pj1) zze.p();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void B(int i4) {
        this.zzc = i4;
    }

    public final void C(int i4) {
        if (i4 != 1) {
            this.zzb = i4 - 2;
        } else {
            np1.a();
            throw null;
        }
    }

    public final /* synthetic */ void D(int i4) {
        if (i4 != 1) {
            this.zzd = i4 - 2;
        } else {
            np1.a();
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zze, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iD == 3) {
            return new qj1();
        }
        if (iD != 4) {
            return null;
        }
        return new pj1(zze);
    }
}
