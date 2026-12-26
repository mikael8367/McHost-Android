package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ij1 extends fp1 {
    private static final ij1 zzd;
    private String zza = "";
    private qo1 zzb = qo1.f12119b;
    private int zzc;

    static {
        ij1 ij1Var = new ij1();
        zzd = ij1Var;
        fp1.t(ij1.class, ij1Var);
    }

    public static ij1 B(byte[] bArr, yo1 yo1Var) {
        return (ij1) fp1.n(zzd, bArr, yo1Var);
    }

    public static hj1 C() {
        return (hj1) zzd.p();
    }

    public static ij1 D() {
        return zzd;
    }

    public final qo1 A() {
        return this.zzb;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void F(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzb = qo1Var;
    }

    public final int G() {
        int iF = bp1.f(this.zzc);
        if (iF == 0) {
            return 1;
        }
        return iF;
    }

    public final /* synthetic */ void H(int i4) {
        this.zzc = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new ij1();
        }
        if (iD != 4) {
            return null;
        }
        return new hj1(zzd);
    }

    public final String z() {
        return this.zza;
    }
}
