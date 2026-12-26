package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mr1 extends fp1 {
    private static final mr1 zzc;
    private int zza;
    private String zzb = "";

    static {
        mr1 mr1Var = new mr1();
        zzc = mr1Var;
        fp1.t(mr1.class, mr1Var);
    }

    public static lr1 z() {
        return (lr1) zzc.p();
    }

    public final /* synthetic */ void A(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zza", "zzb"});
        }
        if (iD == 3) {
            return new mr1();
        }
        if (iD != 4) {
            return null;
        }
        return new lr1(zzc);
    }
}
