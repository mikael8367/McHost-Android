package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rr1 extends fp1 {
    private static final rr1 zze;
    private int zza;
    private qo1 zzb;
    private qo1 zzc;
    private byte zzd = 2;

    static {
        rr1 rr1Var = new rr1();
        zze = rr1Var;
        fp1.t(rr1.class, rr1Var);
    }

    public rr1() {
        oo1 oo1Var = qo1.f12119b;
        this.zzb = oo1Var;
        this.zzc = oo1Var;
    }

    public static qr1 z() {
        return (qr1) zze.p();
    }

    public final /* synthetic */ void A(oo1 oo1Var) {
        Objects.requireNonNull(oo1Var);
        this.zza |= 1;
        this.zzb = oo1Var;
    }

    public final /* synthetic */ void B(qo1 qo1Var) {
        Objects.requireNonNull(qo1Var);
        this.zza |= 2;
        this.zzc = qo1Var;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 0) {
            return Byte.valueOf(this.zzd);
        }
        if (iD == 1) {
            this.zzd = fp1Var == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iD == 2) {
            return new fq1(zze, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iD == 3) {
            return new rr1();
        }
        if (iD != 4) {
            return null;
        }
        return new qr1(zze);
    }
}
