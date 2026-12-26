package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e02 implements s02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k02 f7491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k02 f7492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u50 f7493c = new u50(23);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cu1 f7494d = new cu1(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LongSparseArray f7495e = new LongSparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f7497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7499i;
    public boolean j;

    public e02(k02 k02Var, k02 k02Var2, jy1 jy1Var) {
        this.f7491a = k02Var;
        this.f7492b = k02Var2;
        int i4 = jy1Var.f9562q;
        this.f7496f = i4 != -1 ? i4 + 2 : 18;
        this.f7498h = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int a(long j) {
        return this.f7491a.a(j);
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int b(u50 u50Var, cu1 cu1Var, int i4) {
        int i10;
        byte[] bArr;
        int length;
        int i11;
        int iB = this.f7491a.b(u50Var, cu1Var, i4);
        int i12 = -4;
        if (iB != -4) {
            return iB;
        }
        int i13 = 4;
        if (!cu1Var.i(4) && (i4 & 4) == 0) {
            boolean z2 = true;
            if ((i4 & 1) == 0 && !this.f7499i) {
                long j = cu1Var.f7011f;
                boolean z8 = this.j;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.f7495e;
                if (!z8) {
                    while (true) {
                        cu1 cu1Var2 = this.f7494d;
                        cu1Var2.j();
                        k02 k02Var = this.f7492b;
                        u50 u50Var2 = this.f7493c;
                        int iB2 = k02Var.b(u50Var2, cu1Var2, 0);
                        if (iB2 != -3) {
                            if (iB2 != -5) {
                                if (cu1Var2.i(i13)) {
                                    this.j = z2;
                                } else {
                                    long j10 = cu1Var2.f7011f;
                                    i10 = i12;
                                    long j11 = this.f7498h;
                                    if (j11 != -9223372036854775807L && j10 < j11) {
                                        this.f7499i = z2;
                                        longSparseArray.clear();
                                        this.f7497g = bArr2;
                                    }
                                    this.f7498h = j10;
                                    ByteBuffer byteBuffer = cu1Var2.f7010e;
                                    if (!this.f7499i && byteBuffer != null) {
                                        cu1Var2.m();
                                        jy1 jy1Var = (jy1) u50Var2.f13492c;
                                        if (jy1Var != null) {
                                            int i14 = 0;
                                            length = 0;
                                            while (true) {
                                                List list = jy1Var.f9563r;
                                                if (i14 >= list.size()) {
                                                    break;
                                                }
                                                length += ((byte[]) list.get(i14)).length;
                                                i14++;
                                            }
                                        } else {
                                            length = 0;
                                        }
                                        byte[] bArr3 = new byte[byteBuffer.remaining() + length];
                                        if (jy1Var != null) {
                                            int i15 = 0;
                                            i11 = 0;
                                            while (true) {
                                                List list2 = jy1Var.f9563r;
                                                if (i15 >= list2.size()) {
                                                    break;
                                                }
                                                byte[] bArr4 = (byte[]) list2.get(i15);
                                                int length2 = bArr4.length;
                                                System.arraycopy(bArr4, 0, bArr3, i11, length2);
                                                i11 += length2;
                                                i15++;
                                            }
                                        } else {
                                            i11 = 0;
                                        }
                                        byteBuffer.get(bArr3, i11, byteBuffer.remaining());
                                        longSparseArray.put(j10, bArr3);
                                        while (longSparseArray.size() > this.f7496f) {
                                            longSparseArray.removeAt(0);
                                        }
                                    }
                                    if (j10 > j) {
                                        break;
                                    }
                                    i12 = i10;
                                    i13 = 4;
                                    z2 = true;
                                    bArr2 = null;
                                }
                            }
                        }
                        i10 = i12;
                        break;
                    }
                } else {
                    i10 = i12;
                    break;
                }
                long j12 = cu1Var.f7011f;
                int size = longSparseArray.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        bArr = null;
                        break;
                    }
                    if (longSparseArray.keyAt(size) <= j12) {
                        bArr = (byte[]) longSparseArray.valueAt(size);
                        break;
                    }
                }
                if (bArr != null) {
                    this.f7497g = bArr;
                }
                byte[] bArr5 = this.f7497g;
                if (bArr5 == null) {
                    return i10;
                }
                int length3 = bArr5.length;
                ByteBuffer byteBuffer2 = cu1Var.f7012g;
                if (byteBuffer2 == null || byteBuffer2.capacity() < length3) {
                    cu1Var.f7012g = ByteBuffer.allocate(length3);
                } else {
                    cu1Var.f7012g.clear();
                }
                cu1Var.f7012g.put(bArr5);
                cu1Var.f12996b = 268435456 | cu1Var.f12996b;
                return i10;
            }
        }
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final boolean zzc() {
        return this.f7491a.zzc();
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final void zzd() {
        this.f7491a.zzd();
        if (this.f7499i) {
            return;
        }
        this.f7492b.zzd();
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int zzg() {
        return this.f7491a.zzg();
    }
}
