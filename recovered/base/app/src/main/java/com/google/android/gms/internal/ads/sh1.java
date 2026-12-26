package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sh1 extends fp1 {
    private static final sh1 zzb;
    private int zza;

    static {
        sh1 sh1Var = new sh1();
        zzb = sh1Var;
        fp1.t(sh1.class, sh1Var);
    }

    public static rh1 A() {
        return (rh1) zzb.p();
    }

    public static sh1 B() {
        return zzb;
    }

    public final /* synthetic */ void C(int i4) {
        this.zza = i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iD == 3) {
            return new sh1();
        }
        if (iD != 4) {
            return null;
        }
        return new rh1(zzb);
    }

    public final int z() {
        return this.zza;
    }
}
