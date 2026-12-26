package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f11472f;

    public static e6 c(e6 e6Var, cu1 cu1Var, b7.c cVar, bn0 bn0Var) {
        if (cu1Var.i(1073741824)) {
            long j = cVar.f2182b;
            int iL = 1;
            bn0Var.y(1);
            e6 e6VarE = e(e6Var, j, bn0Var.f6617a, 1);
            long j10 = j + 1;
            byte b10 = bn0Var.f6617a[0];
            int i4 = b10 & 128;
            int i10 = b10 & 127;
            yt1 yt1Var = cu1Var.f7009d;
            byte[] bArr = yt1Var.f15380a;
            if (bArr == null) {
                yt1Var.f15380a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z2 = i4 != 0;
            e6Var = e(e6VarE, j10, yt1Var.f15380a, i10);
            long j11 = j10 + ((long) i10);
            if (z2) {
                bn0Var.y(2);
                e6Var = e(e6Var, j11, bn0Var.f6617a, 2);
                j11 += 2;
                iL = bn0Var.L();
            }
            int[] iArr = yt1Var.f15383d;
            if (iArr == null || iArr.length < iL) {
                iArr = new int[iL];
            }
            int[] iArr2 = yt1Var.f15384e;
            if (iArr2 == null || iArr2.length < iL) {
                iArr2 = new int[iL];
            }
            if (z2) {
                int i11 = iL * 6;
                bn0Var.y(i11);
                e6Var = e(e6Var, j11, bn0Var.f6617a, i11);
                j11 += (long) i11;
                bn0Var.E(0);
                for (int i12 = 0; i12 < iL; i12++) {
                    iArr[i12] = bn0Var.L();
                    iArr2[i12] = bn0Var.h();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = cVar.f2183c - ((int) (j11 - cVar.f2182b));
            }
            j3 j3Var = (j3) cVar.f2184d;
            String str = zr0.f15760a;
            byte[] bArr2 = j3Var.f9258b;
            byte[] bArr3 = yt1Var.f15380a;
            int i13 = j3Var.f9257a;
            int i14 = j3Var.f9259c;
            int i15 = j3Var.f9260d;
            yt1Var.f15385f = iL;
            yt1Var.f15383d = iArr;
            yt1Var.f15384e = iArr2;
            yt1Var.f15381b = bArr2;
            yt1Var.f15380a = bArr3;
            yt1Var.f15382c = i13;
            yt1Var.f15386g = i14;
            yt1Var.f15387h = i15;
            MediaCodec.CryptoInfo cryptoInfo = yt1Var.f15388i;
            cryptoInfo.numSubSamples = iL;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i13;
            u50 u50Var = yt1Var.j;
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) u50Var.f13492c;
            pattern.set(i14, i15);
            ((MediaCodec.CryptoInfo) u50Var.f13491b).setPattern(pattern);
            long j12 = cVar.f2182b;
            int i16 = (int) (j11 - j12);
            cVar.f2182b = j12 + ((long) i16);
            cVar.f2183c -= i16;
        }
        if (!cu1Var.i(268435456)) {
            cu1Var.k(cVar.f2183c);
            return d(e6Var, cVar.f2182b, cu1Var.f7010e, cVar.f2183c);
        }
        bn0Var.y(4);
        e6 e6VarE2 = e(e6Var, cVar.f2182b, bn0Var.f6617a, 4);
        int iH = bn0Var.h();
        cVar.f2182b += 4;
        cVar.f2183c -= 4;
        cu1Var.k(iH);
        e6 e6VarD = d(e6VarE2, cVar.f2182b, cu1Var.f7010e, iH);
        cVar.f2182b += (long) iH;
        int i17 = cVar.f2183c - iH;
        cVar.f2183c = i17;
        ByteBuffer byteBuffer = cu1Var.f7012g;
        if (byteBuffer == null || byteBuffer.capacity() < i17) {
            cu1Var.f7012g = ByteBuffer.allocate(i17);
        } else {
            cu1Var.f7012g.clear();
        }
        return d(e6VarD, cVar.f2182b, cu1Var.f7012g, cVar.f2183c);
    }

    public static e6 d(e6 e6Var, long j, ByteBuffer byteBuffer, int i4) {
        while (j >= e6Var.f7564b) {
            e6Var = (e6) e6Var.f7566d;
        }
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (e6Var.f7564b - j));
            v vVar = (v) e6Var.f7565c;
            byte[] bArr = vVar.f13728a;
            long j10 = j - e6Var.f7563a;
            vVar.getClass();
            byteBuffer.put(bArr, (int) j10, iMin);
            i4 -= iMin;
            j += (long) iMin;
            if (j == e6Var.f7564b) {
                e6Var = (e6) e6Var.f7566d;
            }
        }
        return e6Var;
    }

    public static e6 e(e6 e6Var, long j, byte[] bArr, int i4) {
        while (j >= e6Var.f7564b) {
            e6Var = (e6) e6Var.f7566d;
        }
        int i10 = i4;
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (e6Var.f7564b - j));
            v vVar = (v) e6Var.f7565c;
            byte[] bArr2 = vVar.f13728a;
            long j10 = j - e6Var.f7563a;
            vVar.getClass();
            System.arraycopy(bArr2, (int) j10, bArr, i4 - i10, iMin);
            i10 -= iMin;
            j += (long) iMin;
            if (j == e6Var.f7564b) {
                e6Var = (e6) e6Var.f7566d;
            }
        }
        return e6Var;
    }

    public void a(long j) {
        e6 e6Var;
        if (j != -1) {
            while (true) {
                e6Var = (e6) this.f11470d;
                if (j < e6Var.f7564b) {
                    break;
                }
                ((w) this.f11468b).a((v) e6Var.f7565c);
                e6 e6Var2 = (e6) this.f11470d;
                e6Var2.f7565c = null;
                e6 e6Var3 = (e6) e6Var2.f7566d;
                e6Var2.f7566d = null;
                this.f11470d = e6Var3;
            }
            if (((e6) this.f11471e).f7563a < e6Var.f7563a) {
                this.f11471e = e6Var;
            }
        }
    }

    public int b(int i4) {
        e6 e6Var = (e6) this.f11472f;
        if (((v) e6Var.f7565c) == null) {
            v vVarZza = ((w) this.f11468b).zza();
            e6 e6Var2 = new e6(((e6) this.f11472f).f7564b);
            e6Var.f7565c = vVarZza;
            e6Var.f7566d = e6Var2;
        }
        return Math.min(i4, (int) (((e6) this.f11472f).f7564b - this.f11467a));
    }
}
