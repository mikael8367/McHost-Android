package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ey1 extends n20 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7784i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f7787m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7788n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7789o;

    @Override // com.google.android.gms.internal.ads.f20
    public final long a(long j) {
        return Math.max(0L, j - zr0.v(this.f10744b.f9234a, this.j + this.f7784i));
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        if (i4 == 0) {
            return;
        }
        int iMin = Math.min(i4, this.f7786l);
        this.f7789o += (long) (iMin / this.f10744b.f9237d);
        this.f7786l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f7786l <= 0) {
            int i10 = i4 - iMin;
            int length = (this.f7788n + i10) - this.f7787m.length;
            ByteBuffer byteBufferE = e(length);
            int i11 = this.f7788n;
            String str = zr0.f15760a;
            int iMax = Math.max(0, Math.min(length, i11));
            byteBufferE.put(this.f7787m, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i10));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferE.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i12 = i10 - iMax2;
            int i13 = this.f7788n - iMax;
            this.f7788n = i13;
            byte[] bArr = this.f7787m;
            System.arraycopy(bArr, iMax, bArr, 0, i13);
            byteBuffer.get(this.f7787m, this.f7788n, i12);
            this.f7788n += i12;
            byteBufferE.flip();
        }
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final j00 f(j00 j00Var) throws t10 {
        if (!zr0.d(j00Var.f9236c)) {
            throw new t10("Unhandled input format:", j00Var);
        }
        this.f7785k = true;
        return (this.f7784i == 0 && this.j == 0) ? j00.f9233e : j00Var;
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void g() {
        if (this.f7785k) {
            int i4 = this.f7788n;
            if (i4 > 0) {
                this.f7789o += (long) (i4 / this.f10744b.f9237d);
            }
            this.f7788n = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void h() {
        if (this.f7785k) {
            this.f7785k = false;
            int i4 = this.j;
            int i10 = this.f10744b.f9237d;
            this.f7787m = new byte[i4 * i10];
            this.f7786l = this.f7784i * i10;
        }
        this.f7788n = 0;
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void i() {
        this.f7787m = zr0.f15761b;
    }

    @Override // com.google.android.gms.internal.ads.n20, com.google.android.gms.internal.ads.f20
    public final ByteBuffer zzf() {
        int i4;
        if (super.zzg() && (i4 = this.f7788n) > 0) {
            e(i4).put(this.f7787m, 0, this.f7788n).flip();
            this.f7788n = 0;
        }
        return super.zzf();
    }

    @Override // com.google.android.gms.internal.ads.n20, com.google.android.gms.internal.ads.f20
    public final boolean zzg() {
        return super.zzg() && this.f7788n == 0;
    }
}
