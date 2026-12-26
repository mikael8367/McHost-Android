package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nj1 extends fp1 {
    private static final nj1 zzc;
    private int zza;
    private mp1 zzb = eq1.f7700e;

    static {
        nj1 nj1Var = new nj1();
        zzc = nj1Var;
        fp1.t(nj1.class, nj1Var);
    }

    public static nj1 C(byte[] bArr, yo1 yo1Var) {
        fp1 fp1VarX = fp1.x(zzc, bArr, bArr.length, yo1Var);
        fp1.y(fp1VarX);
        return (nj1) fp1VarX;
    }

    public static nj1 D(ByteArrayInputStream byteArrayInputStream, yo1 yo1Var) throws qp1 {
        fp1 fp1VarL = fp1.l(zzc, new to1(byteArrayInputStream), yo1Var);
        fp1.y(fp1VarL);
        return (nj1) fp1VarL;
    }

    public static kj1 E() {
        return (kj1) zzc.p();
    }

    public final List A() {
        return this.zzb;
    }

    public final int B() {
        return this.zzb.size();
    }

    public final /* synthetic */ void F(int i4) {
        this.zza = i4;
    }

    public final void G(mj1 mj1Var) {
        mp1 mp1Var = this.zzb;
        if (!((io1) mp1Var).f9117a) {
            int size = mp1Var.size();
            this.zzb = mp1Var.zzh(size + size);
        }
        this.zzb.add(mj1Var);
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            return new fq1(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", mj1.class});
        }
        if (iD == 3) {
            return new nj1();
        }
        if (iD != 4) {
            return null;
        }
        return new kj1(zzc);
    }

    public final int z() {
        return this.zza;
    }
}
