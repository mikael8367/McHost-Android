package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xj extends fp1 {
    private static final xj zzG;
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    public static final int zzi = 9;
    public static final int zzj = 10;
    public static final int zzk = 11;
    public static final int zzl = 12;
    public static final int zzm = 13;
    private static final kp1 zzx = new bc1(25);
    private int zzA;
    private int zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private long zzF;
    private int zzn;
    private long zzo;
    private int zzp;
    private long zzu;
    private long zzv;
    private jp1 zzw = gp1.f8340e;
    private uj zzy;
    private int zzz;

    static {
        xj xjVar = new xj();
        zzG = xjVar;
        fp1.t(xj.class, xjVar);
    }

    public static xj O(byte[] bArr) throws qp1 {
        xj xjVar = zzG;
        int length = bArr.length;
        yo1 yo1Var = yo1.f15347a;
        int i4 = jo1.f9456a;
        fp1 fp1VarX = fp1.x(xjVar, bArr, length, yo1.f15348b);
        fp1.y(fp1VarX);
        return (xj) fp1VarX;
    }

    public static wj P() {
        return (wj) zzG.p();
    }

    public final void A(int i4) {
        this.zzp = hc.n(i4);
        this.zzn |= 2;
    }

    public final void B(long j) {
        this.zzn |= 4;
        this.zzu = j;
    }

    public final void C(long j) {
        this.zzn |= 8;
        this.zzv = j;
    }

    public final void D(ArrayList arrayList) {
        RandomAccess randomAccess = this.zzw;
        if (!((io1) randomAccess).f9117a) {
            gp1 gp1Var = (gp1) randomAccess;
            int i4 = gp1Var.f8342c;
            this.zzw = gp1Var.zzh(i4 + i4);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((gp1) this.zzw).e(((cl) obj).f6916a);
        }
    }

    public final void E(uj ujVar) {
        this.zzy = ujVar;
        this.zzn |= 16;
    }

    public final void F(int i4) {
        this.zzz = hc.n(i4);
        this.zzn |= 32;
    }

    public final void G(int i4) {
        this.zzA = hc.n(i4);
        this.zzn |= 64;
    }

    public final void H(int i4) {
        this.zzB = hc.n(i4);
        this.zzn |= 128;
    }

    public final void I(int i4) {
        this.zzn |= 256;
        this.zzC = i4;
    }

    public final void J(int i4) {
        this.zzD = hc.n(i4);
        this.zzn |= 512;
    }

    public final void K(zj zjVar) {
        this.zzE = zjVar.f15685a;
        this.zzn |= 1024;
    }

    public final void L(long j) {
        this.zzn |= 2048;
        this.zzF = j;
    }

    public final long M() {
        return this.zzo;
    }

    public final int N() {
        int i4;
        int i10 = this.zzp;
        if (i10 == 0) {
            i4 = 1;
        } else if (i10 != 1) {
            i4 = i10 != 1000 ? 0 : 3;
        } else {
            i4 = 2;
        }
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.f12015y;
            return new fq1(zzG, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzn", "zzo", "zzp", qdVar, "zzu", "zzv", "zzw", qd.f12013w, "zzy", "zzz", qdVar, "zzA", qdVar, "zzB", qdVar, "zzC", "zzD", qdVar, "zzE", qd.f12010t, "zzF"});
        }
        if (iD == 3) {
            return new xj();
        }
        if (iD != 4) {
            return null;
        }
        return new wj(zzG);
    }

    public final void z(long j) {
        this.zzn |= 1;
        this.zzo = j;
    }
}
