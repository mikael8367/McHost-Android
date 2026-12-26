package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18424d;

    public d0(int i4) {
        super();
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i4, 20)];
        this.f18421a = bArr;
        this.f18422b = bArr.length;
    }

    public final void a(byte b10) {
        int i4 = this.f18423c;
        this.f18423c = i4 + 1;
        this.f18421a[i4] = b10;
        this.f18424d++;
    }

    public final void b(int i4) {
        int i10 = this.f18423c;
        int i11 = i10 + 1;
        this.f18423c = i11;
        byte[] bArr = this.f18421a;
        bArr[i10] = (byte) (i4 & 255);
        int i12 = i10 + 2;
        this.f18423c = i12;
        bArr[i11] = (byte) ((i4 >> 8) & 255);
        int i13 = i10 + 3;
        this.f18423c = i13;
        bArr[i12] = (byte) ((i4 >> 16) & 255);
        this.f18423c = i10 + 4;
        bArr[i13] = (byte) ((i4 >> 24) & 255);
        this.f18424d += 4;
    }

    public final void c(long j) {
        int i4 = this.f18423c;
        int i10 = i4 + 1;
        this.f18423c = i10;
        byte[] bArr = this.f18421a;
        bArr[i4] = (byte) (j & 255);
        int i11 = i4 + 2;
        this.f18423c = i11;
        bArr[i10] = (byte) ((j >> 8) & 255);
        int i12 = i4 + 3;
        this.f18423c = i12;
        bArr[i11] = (byte) ((j >> 16) & 255);
        int i13 = i4 + 4;
        this.f18423c = i13;
        bArr[i12] = (byte) (255 & (j >> 24));
        int i14 = i4 + 5;
        this.f18423c = i14;
        bArr[i13] = (byte) (((int) (j >> 32)) & 255);
        int i15 = i4 + 6;
        this.f18423c = i15;
        bArr[i14] = (byte) (((int) (j >> 40)) & 255);
        int i16 = i4 + 7;
        this.f18423c = i16;
        bArr[i15] = (byte) (((int) (j >> 48)) & 255);
        this.f18423c = i4 + 8;
        bArr[i16] = (byte) (((int) (j >> 56)) & 255);
        this.f18424d += 8;
    }

    public final void d(int i4, int i10) {
        e(WireFormat.makeTag(i4, i10));
    }

    public final void e(int i4) {
        boolean z2 = CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.f18421a;
        if (!z2) {
            while ((i4 & (-128)) != 0) {
                int i10 = this.f18423c;
                this.f18423c = i10 + 1;
                bArr[i10] = (byte) ((i4 & 127) | 128);
                this.f18424d++;
                i4 >>>= 7;
            }
            int i11 = this.f18423c;
            this.f18423c = i11 + 1;
            bArr[i11] = (byte) i4;
            this.f18424d++;
            return;
        }
        long j = this.f18423c;
        while ((i4 & (-128)) != 0) {
            int i12 = this.f18423c;
            this.f18423c = i12 + 1;
            x4.n(bArr, i12, (byte) ((i4 & 127) | 128));
            i4 >>>= 7;
        }
        int i13 = this.f18423c;
        this.f18423c = i13 + 1;
        x4.n(bArr, i13, (byte) i4);
        this.f18424d += (int) (((long) this.f18423c) - j);
    }

    public final void f(long j) {
        boolean z2 = CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.f18421a;
        if (!z2) {
            while ((j & (-128)) != 0) {
                int i4 = this.f18423c;
                this.f18423c = i4 + 1;
                bArr[i4] = (byte) ((((int) j) & 127) | 128);
                this.f18424d++;
                j >>>= 7;
            }
            int i10 = this.f18423c;
            this.f18423c = i10 + 1;
            bArr[i10] = (byte) j;
            this.f18424d++;
            return;
        }
        long j10 = this.f18423c;
        while ((j & (-128)) != 0) {
            int i11 = this.f18423c;
            this.f18423c = i11 + 1;
            x4.n(bArr, i11, (byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        int i12 = this.f18423c;
        this.f18423c = i12 + 1;
        x4.n(bArr, i12, (byte) j);
        this.f18424d += (int) (((long) this.f18423c) - j10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return this.f18424d;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(byte[] bArr, int i4, int i10) {
        write(bArr, i4, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(ByteBuffer byteBuffer) {
        write(byteBuffer);
    }
}
