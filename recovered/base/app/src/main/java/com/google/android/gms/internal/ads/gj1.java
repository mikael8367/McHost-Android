package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gj1 extends fp1 {
    private static final gj1 zzd;
    private String zza = "";
    private qo1 zzb = qo1.f12119b;
    private int zzc;

    static {
        gj1 gj1Var = new gj1();
        zzd = gj1Var;
        fp1.t(gj1.class, gj1Var);
    }

    public static fj1 B() {
        return (fj1) zzd.p();
    }

    public static gj1 C() {
        return zzd;
    }

    public final qo1 A() {
        return this.zzb;
    }

    public final /* synthetic */ void D(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    public final /* synthetic */ void E(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zzb = qo1Var;
    }

    public final int F() {
        int i4 = this.zzc;
        int i10 = 2;
        if (i4 != 0) {
            if (i4 == 1) {
                i10 = 3;
            } else if (i4 == 2) {
                i10 = 4;
            } else if (i4 != 3) {
                i10 = i4 != 4 ? 0 : 6;
            } else {
                i10 = 5;
            }
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final /* synthetic */ void G(int i4) {
        this.zzc = i4 - 2;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new gj1();
        }
        if (iD != 4) {
            return null;
        }
        return new fj1(zzd);
    }

    public final String z() {
        return this.zza;
    }
}
