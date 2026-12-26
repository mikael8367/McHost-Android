package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements q2 {
    public int C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zt1 f9646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9648d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9650f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f9649e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9645a = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];

    static {
        r5.a("media3.extractor");
    }

    public k2(zt1 zt1Var, long j, long j10) {
        this.f9646b = zt1Var;
        this.f9648d = j;
        this.f9647c = j10;
    }

    public final boolean b(int i4, boolean z2) throws EOFException, InterruptedIOException {
        g(i4);
        int iO = this.C - this.f9650f;
        while (iO < i4) {
            int i10 = i4;
            boolean z8 = z2;
            iO = o(this.f9650f, i10, iO, z8, this.f9649e);
            if (iO == -1) {
                return false;
            }
            this.C = this.f9650f + iO;
            i4 = i10;
            z2 = z8;
        }
        this.f9650f += i4;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final void c(int i4) throws EOFException, InterruptedIOException {
        b(i4, false);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final void d(byte[] bArr, int i4, int i10) throws EOFException, InterruptedIOException {
        j(bArr, i4, i10, false);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final void e(int i4) throws EOFException, InterruptedIOException {
        h(i4, false);
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws EOFException, InterruptedIOException {
        k2 k2Var;
        int i11 = this.C;
        int iO = 0;
        if (i11 != 0) {
            int iMin = Math.min(i11, i10);
            System.arraycopy(this.f9649e, 0, bArr, i4, iMin);
            n(iMin);
            iO = iMin;
        }
        if (iO == 0) {
            k2Var = this;
            iO = k2Var.o(i4, i10, 0, true, bArr);
        } else {
            k2Var = this;
        }
        if (iO != -1) {
            k2Var.f9648d += (long) iO;
        }
        return iO;
    }

    public final void g(int i4) {
        int i10 = this.f9650f + i4;
        int length = this.f9649e.length;
        if (i10 > length) {
            String str = zr0.f15760a;
            this.f9649e = Arrays.copyOf(this.f9649e, Math.max(65536 + i10, Math.min(length + length, i10 + 524288)));
        }
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final boolean h(int i4, boolean z2) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.C, i4);
        n(iMin);
        int iO = iMin;
        while (iO < i4 && iO != -1) {
            iO = o(-iO, Math.min(i4, iO + CodedOutputStream.DEFAULT_BUFFER_SIZE), iO, z2, this.f9645a);
        }
        if (iO != -1) {
            this.f9648d += (long) iO;
        }
        return iO != -1;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final void i(byte[] bArr, int i4, int i10) {
        l(bArr, i4, i10, false);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final boolean j(byte[] bArr, int i4, int i10, boolean z2) throws EOFException, InterruptedIOException {
        int iMin;
        int i11 = this.C;
        if (i11 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i11, i10);
            System.arraycopy(this.f9649e, 0, bArr, i4, iMin);
            n(iMin);
        }
        int iO = iMin;
        while (iO < i10 && iO != -1) {
            iO = o(i4, i10, iO, z2, bArr);
        }
        if (iO != -1) {
            this.f9648d += (long) iO;
        }
        return iO != -1;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final int k(byte[] bArr, int i4, int i10) throws EOFException, InterruptedIOException {
        k2 k2Var;
        int iMin;
        g(i10);
        int i11 = this.C;
        int i12 = this.f9650f;
        int i13 = i11 - i12;
        if (i13 == 0) {
            k2Var = this;
            iMin = k2Var.o(i12, i10, 0, true, this.f9649e);
            if (iMin == -1) {
                return -1;
            }
            k2Var.C += iMin;
        } else {
            k2Var = this;
            iMin = Math.min(i10, i13);
        }
        System.arraycopy(k2Var.f9649e, k2Var.f9650f, bArr, i4, iMin);
        k2Var.f9650f += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final boolean l(byte[] bArr, int i4, int i10, boolean z2) {
        if (!b(i10, z2)) {
            return false;
        }
        System.arraycopy(this.f9649e, this.f9650f - i10, bArr, i4, i10);
        return true;
    }

    public final void n(int i4) {
        int i10 = this.C - i4;
        this.C = i10;
        this.f9650f = 0;
        byte[] bArr = this.f9649e;
        byte[] bArr2 = i10 < bArr.length + (-524288) ? new byte[65536 + i10] : bArr;
        System.arraycopy(bArr, i4, bArr2, 0, i10);
        this.f9649e = bArr2;
    }

    public final int o(int i4, int i10, int i11, boolean z2, byte[] bArr) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iF = this.f9646b.f(bArr, i4 + i11, i10 - i11);
        if (iF != -1) {
            return i11 + iF;
        }
        if (i11 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final int zzd() throws EOFException, InterruptedIOException {
        k2 k2Var;
        int iMin = Math.min(this.C, 1);
        n(iMin);
        if (iMin == 0) {
            k2Var = this;
            iMin = k2Var.o(0, Math.min(1, CodedOutputStream.DEFAULT_BUFFER_SIZE), 0, true, this.f9645a);
        } else {
            k2Var = this;
        }
        if (iMin != -1) {
            k2Var.f9648d += (long) iMin;
        }
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final void zzl() {
        this.f9650f = 0;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final long zzm() {
        return this.f9648d + ((long) this.f9650f);
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final long zzn() {
        return this.f9648d;
    }

    @Override // com.google.android.gms.internal.ads.q2
    public final long zzo() {
        return this.f9647c;
    }
}
