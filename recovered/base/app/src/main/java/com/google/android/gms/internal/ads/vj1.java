package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vj1 extends fp1 {
    private static final vj1 zzb;
    private String zza = "";

    static {
        vj1 vj1Var = new vj1();
        zzb = vj1Var;
        fp1.t(vj1.class, vj1Var);
    }

    public static vj1 A(qo1 qo1Var, yo1 yo1Var) {
        return (vj1) fp1.m(zzb, qo1Var, yo1Var);
    }

    public static uj1 B() {
        return (uj1) zzb.p();
    }

    public static vj1 C() {
        return zzb;
    }

    public final /* synthetic */ void D(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new vj1();
        }
        if (iD != 4) {
            return null;
        }
        return new uj1(zzb);
    }

    public final String z() {
        return this.zza;
    }
}
