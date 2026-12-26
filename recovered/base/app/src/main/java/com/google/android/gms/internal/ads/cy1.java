package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cy1 extends n20 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7046i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f7050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7051o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7052p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f7053q;

    @Override // com.google.android.gms.internal.ads.f20
    public final void b(ByteBuffer byteBuffer) {
        int iLimit;
        int i4;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f10749g.hasRemaining()) {
            if (this.f7047k != 0) {
                iz.N(this.f7051o < this.f7050n.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > 1024) {
                        int i10 = this.f7046i;
                        iLimit = (iPosition2 / i10) * i10;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i11 = this.f7051o;
                int i12 = this.f7052p;
                int i13 = i11 + i12;
                int length = this.f7050n.length;
                if (i13 < length) {
                    i4 = length - i13;
                } else {
                    i13 = i12 - (length - i11);
                    i4 = i11 - i13;
                }
                int iMin = Math.min(iPosition3, i4);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f7050n, i13, iMin);
                int i14 = this.f7052p + iMin;
                this.f7052p = i14;
                iz.N(i14 <= this.f7050n.length);
                boolean z2 = iLimit < iLimit2 && iPosition3 < i4;
                j(z2);
                if (z2) {
                    this.f7047k = 0;
                    this.f7049m = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.f7050n.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit4) << 8) | (byteBuffer.get(iLimit4 - 1) & 255)) > 1024) {
                        int i15 = this.f7046i;
                        iPosition = ((iLimit4 / i15) * i15) + i15;
                        break;
                    }
                    iLimit4 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f7047k = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    e(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final j00 f(j00 j00Var) throws t10 {
        if (j00Var.f9236c == 2) {
            return j00Var.f9234a == -1 ? j00.f9233e : j00Var;
        }
        throw new t10("Unhandled input format:", j00Var);
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void g() {
        if (this.f7052p > 0) {
            j(true);
            this.f7049m = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void h() {
        if (zzc()) {
            j00 j00Var = this.f10744b;
            int i4 = j00Var.f9235b;
            int i10 = i4 + i4;
            this.f7046i = i10;
            int i11 = ((((int) ((100000 * ((long) j00Var.f9234a)) / 1000000)) / 2) / i10) * i10;
            int i12 = i11 + i11;
            if (this.f7050n.length != i12) {
                this.f7050n = new byte[i12];
                this.f7053q = new byte[i12];
            }
        }
        this.f7047k = 0;
        this.f7048l = 0L;
        this.f7049m = 0;
        this.f7051o = 0;
        this.f7052p = 0;
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void i() {
        this.j = false;
        byte[] bArr = zr0.f15761b;
        this.f7050n = bArr;
        this.f7053q = bArr;
    }

    public final void j(boolean z2) {
        int i4;
        int length;
        int i10 = this.f7052p;
        int length2 = this.f7050n.length;
        if (i10 != length2) {
            if (!z2) {
                return;
            } else {
                z2 = true;
            }
        }
        if (this.f7049m == 0) {
            if (z2) {
                l(i10, 3);
                length = i10;
            } else {
                iz.N(i10 >= (length2 >> 1));
                length = this.f7050n.length >> 1;
                l(length, 0);
            }
            i4 = length;
        } else {
            int i11 = length2 >> 1;
            int i12 = i10 - i11;
            if (z2) {
                int iK = k(i12) + (this.f7050n.length >> 1);
                l(iK, 2);
                int i13 = i11 + i12;
                i4 = iK;
                length = i13;
            } else {
                int iK2 = k(i12);
                l(iK2, 1);
                i4 = iK2;
                length = i12;
            }
        }
        if (length % this.f7046i != 0) {
            throw new IllegalStateException(s80.L("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
        }
        iz.N(i10 >= i4);
        this.f7052p -= length;
        int i14 = this.f7051o + length;
        this.f7051o = i14;
        this.f7051o = i14 % this.f7050n.length;
        int i15 = this.f7049m;
        int i16 = this.f7046i;
        this.f7049m = (i4 / i16) + i15;
        this.f7048l += (long) ((length - i4) / i16);
    }

    public final int k(int i4) {
        int length = ((((int) ((2000000 * ((long) this.f10744b.f9234a)) / 1000000)) - this.f7049m) * this.f7046i) - (this.f7050n.length >> 1);
        iz.N(length >= 0);
        int iMin = (int) Math.min((i4 * 0.2f) + 0.5f, length);
        int i10 = this.f7046i;
        return (iMin / i10) * i10;
    }

    public final void l(int i4, int i10) {
        int i11;
        if (i4 == 0) {
            return;
        }
        iz.l(this.f7052p >= i4);
        if (i10 == 2) {
            int i12 = this.f7051o;
            int i13 = this.f7052p;
            int i14 = i12 + i13;
            byte[] bArr = this.f7050n;
            int length = bArr.length;
            if (i14 <= length) {
                System.arraycopy(bArr, i14 - i4, this.f7053q, 0, i4);
            } else {
                int i15 = i13 - (length - i12);
                if (i15 >= i4) {
                    System.arraycopy(bArr, i15 - i4, this.f7053q, 0, i4);
                } else {
                    int i16 = i4 - i15;
                    System.arraycopy(bArr, length - i16, this.f7053q, 0, i16);
                    System.arraycopy(this.f7050n, 0, this.f7053q, i16, i15);
                }
            }
        } else {
            int i17 = this.f7051o;
            int i18 = i17 + i4;
            byte[] bArr2 = this.f7050n;
            int length2 = bArr2.length;
            if (i18 <= length2) {
                System.arraycopy(bArr2, i17, this.f7053q, 0, i4);
            } else {
                int i19 = length2 - i17;
                System.arraycopy(bArr2, i17, this.f7053q, 0, i19);
                System.arraycopy(this.f7050n, 0, this.f7053q, i19, i4 - i19);
            }
        }
        iz.C("sizeToOutput is not aligned to frame size: %s", i4 % this.f7046i == 0, i4);
        iz.N(this.f7051o < this.f7050n.length);
        byte[] bArr3 = this.f7053q;
        iz.C("byteOutput size is not aligned to frame size %s", i4 % this.f7046i == 0, i4);
        if (i10 != 3) {
            for (int i20 = 0; i20 < i4; i20 += 2) {
                int i21 = i20 + 1;
                byte b10 = bArr3[i21];
                int i22 = bArr3[i20] & 255;
                int i23 = b10 << 8;
                if (i10 == 0) {
                    i11 = ((((i20 * 1000) / (i4 - 1)) * (-90)) / 1000) + 100;
                } else {
                    i11 = 10;
                    if (i10 == 2) {
                        i11 = 10 + (((90000 * i20) / (i4 - 1)) / 1000);
                    }
                }
                int i24 = ((i23 | i22) * i11) / 100;
                if (i24 >= 32767) {
                    bArr3[i20] = -1;
                    bArr3[i21] = 127;
                } else if (i24 <= -32768) {
                    bArr3[i20] = 0;
                    bArr3[i21] = -128;
                } else {
                    bArr3[i20] = (byte) (i24 & 255);
                    bArr3[i21] = (byte) (i24 >> 8);
                }
            }
        }
        e(i4).put(bArr3, 0, i4).flip();
    }

    @Override // com.google.android.gms.internal.ads.n20, com.google.android.gms.internal.ads.f20
    public final boolean zzc() {
        return super.zzc() && this.j;
    }
}
