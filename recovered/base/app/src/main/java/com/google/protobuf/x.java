package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends CodedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable f18624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f18625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f18626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18632i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f18635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f18637o;

    public x(Iterable iterable, int i4, boolean z2) {
        super();
        this.f18631h = Integer.MAX_VALUE;
        this.f18629f = i4;
        this.f18624a = iterable;
        this.f18625b = iterable.iterator();
        this.f18627d = z2;
        this.j = 0;
        this.f18633k = 0;
        if (i4 != 0) {
            g();
            return;
        }
        this.f18626c = Internal.EMPTY_BYTE_BUFFER;
        this.f18634l = 0L;
        this.f18635m = 0L;
        this.f18637o = 0L;
        this.f18636n = 0L;
    }

    public final long a() {
        return this.f18637o - this.f18634l;
    }

    public final void b() throws InvalidProtocolBufferException {
        if (!this.f18625b.hasNext()) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        g();
    }

    public final void c(int i4, byte[] bArr) throws InvalidProtocolBufferException {
        if (i4 < 0 || i4 > e()) {
            if (i4 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i4 != 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            return;
        }
        int i10 = i4;
        while (i10 > 0) {
            if (a() == 0) {
                b();
            }
            int iMin = Math.min(i10, (int) a());
            long j = iMin;
            x4.g(this.f18634l, bArr, i4 - i10, j);
            i10 -= iMin;
            this.f18634l += j;
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void checkLastTagWas(int i4) throws InvalidProtocolBufferException {
        if (this.f18632i != i4) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final void d() {
        int i4 = this.f18629f + this.f18630g;
        this.f18629f = i4;
        int i10 = i4 - this.f18633k;
        int i11 = this.f18631h;
        if (i10 <= i11) {
            this.f18630g = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f18630g = i12;
        this.f18629f = i4 - i12;
    }

    public final int e() {
        return (int) ((((long) (this.f18629f - this.j)) - this.f18634l) + this.f18635m);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void enableAliasing(boolean z2) {
        this.f18628e = z2;
    }

    public final ByteBuffer f(int i4, int i10) {
        int iPosition = this.f18626c.position();
        int iLimit = this.f18626c.limit();
        ByteBuffer byteBuffer = this.f18626c;
        try {
            try {
                byteBuffer.position(i4);
                byteBuffer.limit(i10);
                ByteBuffer byteBufferSlice = this.f18626c.slice();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                return byteBufferSlice;
            } catch (IllegalArgumentException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        } catch (Throwable th2) {
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            throw th2;
        }
    }

    public final void g() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f18625b.next();
        this.f18626c = byteBuffer;
        this.j += (int) (this.f18634l - this.f18635m);
        long jPosition = byteBuffer.position();
        this.f18634l = jPosition;
        this.f18635m = jPosition;
        this.f18637o = this.f18626c.limit();
        long jB = x4.b(this.f18626c);
        this.f18636n = jB;
        this.f18634l += jB;
        this.f18635m += jB;
        this.f18637o += jB;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getBytesUntilLimit() {
        int i4 = this.f18631h;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - getTotalBytesRead();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getLastTag() {
        return this.f18632i;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getTotalBytesRead() {
        return (int) ((((long) (this.j - this.f18633k)) + this.f18634l) - this.f18635m);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean isAtEnd() {
        return (((long) this.j) + this.f18634l) - this.f18635m == ((long) this.f18629f);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void popLimit(int i4) {
        this.f18631h = i4;
        d();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int pushLimit(int i4) throws InvalidProtocolBufferException {
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int totalBytesRead = getTotalBytesRead() + i4;
        int i10 = this.f18631h;
        if (totalBytesRead > i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f18631h = totalBytesRead;
        d();
        return i10;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean readBool() {
        return readRawVarint64() != 0;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte[] readByteArray() {
        return readRawBytes(readRawVarint32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final ByteBuffer readByteBuffer() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            if (j <= a()) {
                if (this.f18627d || !this.f18628e) {
                    byte[] bArr = new byte[rawVarint32];
                    x4.g(this.f18634l, bArr, 0L, j);
                    this.f18634l += j;
                    return ByteBuffer.wrap(bArr);
                }
                long j10 = this.f18634l + j;
                this.f18634l = j10;
                long j11 = j10 - this.f18636n;
                return f((int) (j11 - j), (int) j11);
            }
        }
        if (rawVarint32 > 0 && rawVarint32 <= e()) {
            byte[] bArr2 = new byte[rawVarint32];
            c(rawVarint32, bArr2);
            return ByteBuffer.wrap(bArr2);
        }
        if (rawVarint32 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final ByteString readBytes() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        boolean z2 = this.f18627d;
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j10 = this.f18637o;
            long j11 = this.f18634l;
            if (j <= j10 - j11) {
                if (z2 && this.f18628e) {
                    int i4 = (int) (j11 - this.f18636n);
                    ByteString byteStringWrap = ByteString.wrap(f(i4, rawVarint32 + i4));
                    this.f18634l += j;
                    return byteStringWrap;
                }
                byte[] bArr = new byte[rawVarint32];
                x4.g(j11, bArr, 0L, j);
                this.f18634l += j;
                return ByteString.wrap(bArr);
            }
        }
        if (rawVarint32 <= 0 || rawVarint32 > e()) {
            if (rawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (!z2 || !this.f18628e) {
            byte[] bArr2 = new byte[rawVarint32];
            c(rawVarint32, bArr2);
            return ByteString.wrap(bArr2);
        }
        ArrayList arrayList = new ArrayList();
        while (rawVarint32 > 0) {
            if (a() == 0) {
                b();
            }
            int iMin = Math.min(rawVarint32, (int) a());
            int i10 = (int) (this.f18634l - this.f18636n);
            arrayList.add(ByteString.wrap(f(i10, i10 + iMin)));
            rawVarint32 -= iMin;
            this.f18634l += (long) iMin;
        }
        return ByteString.copyFrom(arrayList);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final double readDouble() {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readEnum() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readFixed32() {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readFixed64() {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final float readFloat() {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readGroup(int i4, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        checkRecursionLimit();
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i4, 4));
        this.recursionDepth--;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readInt32() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readInt64() {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() != 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        popLimit(iPushLimit);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte readRawByte() throws InvalidProtocolBufferException {
        if (a() == 0) {
            b();
        }
        long j = this.f18634l;
        this.f18634l = 1 + j;
        return x4.f18650c.f(j);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte[] readRawBytes(int i4) throws InvalidProtocolBufferException {
        if (i4 >= 0) {
            long j = i4;
            if (j <= a()) {
                byte[] bArr = new byte[i4];
                x4.g(this.f18634l, bArr, 0L, j);
                this.f18634l += j;
                return bArr;
            }
        }
        if (i4 >= 0 && i4 <= e()) {
            byte[] bArr2 = new byte[i4];
            c(i4, bArr2);
            return bArr2;
        }
        if (i4 > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i4 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readRawLittleEndian32() {
        if (a() < 4) {
            return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
        }
        long j = this.f18634l;
        this.f18634l = 4 + j;
        w4 w4Var = x4.f18650c;
        return ((w4Var.f(j + 3) & 255) << 24) | (w4Var.f(j) & 255) | ((w4Var.f(1 + j) & 255) << 8) | ((w4Var.f(2 + j) & 255) << 16);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawLittleEndian64() {
        if (a() < 8) {
            return (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48) | ((((long) readRawByte()) & 255) << 56);
        }
        long j = this.f18634l;
        this.f18634l = 8 + j;
        w4 w4Var = x4.f18650c;
        return (((long) w4Var.f(j)) & 255) | ((((long) w4Var.f(j + 1)) & 255) << 8) | ((((long) w4Var.f(j + 2)) & 255) << 16) | ((((long) w4Var.f(3 + j)) & 255) << 24) | ((((long) w4Var.f(4 + j)) & 255) << 32) | ((((long) w4Var.f(5 + j)) & 255) << 40) | ((((long) w4Var.f(6 + j)) & 255) << 48) | ((((long) w4Var.f(j + 7)) & 255) << 56);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readRawVarint32() {
        int i4;
        long j = this.f18634l;
        if (this.f18637o != j) {
            long j10 = j + 1;
            w4 w4Var = x4.f18650c;
            byte bF = w4Var.f(j);
            if (bF >= 0) {
                this.f18634l++;
                return bF;
            }
            if (this.f18637o - this.f18634l >= 10) {
                long j11 = 2 + j;
                int iF = (w4Var.f(j10) << 7) ^ bF;
                if (iF < 0) {
                    i4 = iF ^ (-128);
                } else {
                    long j12 = 3 + j;
                    int iF2 = (w4Var.f(j11) << 14) ^ iF;
                    if (iF2 >= 0) {
                        i4 = iF2 ^ 16256;
                    } else {
                        long j13 = 4 + j;
                        int iF3 = iF2 ^ (w4Var.f(j12) << 21);
                        if (iF3 < 0) {
                            i4 = (-2080896) ^ iF3;
                        } else {
                            j12 = 5 + j;
                            byte bF2 = w4Var.f(j13);
                            int i10 = (iF3 ^ (bF2 << 28)) ^ 266354560;
                            if (bF2 < 0) {
                                j13 = 6 + j;
                                if (w4Var.f(j12) < 0) {
                                    j12 = 7 + j;
                                    if (w4Var.f(j13) < 0) {
                                        j13 = 8 + j;
                                        if (w4Var.f(j12) < 0) {
                                            j12 = 9 + j;
                                            if (w4Var.f(j13) < 0) {
                                                long j14 = j + 10;
                                                if (w4Var.f(j12) >= 0) {
                                                    i4 = i10;
                                                    j11 = j14;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4 = i10;
                            }
                            i4 = i10;
                        }
                        j11 = j13;
                    }
                    j11 = j12;
                }
                this.f18634l = j11;
                return i4;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawVarint64() {
        long j;
        long j10;
        long j11;
        long j12 = this.f18634l;
        if (this.f18637o != j12) {
            long j13 = j12 + 1;
            w4 w4Var = x4.f18650c;
            byte bF = w4Var.f(j12);
            if (bF >= 0) {
                this.f18634l++;
                return bF;
            }
            if (this.f18637o - this.f18634l >= 10) {
                long j14 = 2 + j12;
                int iF = (w4Var.f(j13) << 7) ^ bF;
                if (iF < 0) {
                    j = iF ^ (-128);
                } else {
                    long j15 = 3 + j12;
                    int iF2 = (w4Var.f(j14) << 14) ^ iF;
                    if (iF2 >= 0) {
                        j = iF2 ^ 16256;
                    } else {
                        long j16 = 4 + j12;
                        int iF3 = iF2 ^ (w4Var.f(j15) << 21);
                        if (iF3 < 0) {
                            j = (-2080896) ^ iF3;
                            j14 = j16;
                        } else {
                            long j17 = 5 + j12;
                            long jF = (((long) w4Var.f(j16)) << 28) ^ ((long) iF3);
                            if (jF >= 0) {
                                j11 = 266354560;
                            } else {
                                j15 = 6 + j12;
                                long jF2 = jF ^ (((long) w4Var.f(j17)) << 35);
                                if (jF2 < 0) {
                                    j10 = -34093383808L;
                                } else {
                                    j17 = 7 + j12;
                                    jF = jF2 ^ (((long) w4Var.f(j15)) << 42);
                                    if (jF >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        j15 = 8 + j12;
                                        jF2 = jF ^ (((long) w4Var.f(j17)) << 49);
                                        if (jF2 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            j17 = 9 + j12;
                                            long jF3 = (jF2 ^ (((long) w4Var.f(j15)) << 56)) ^ 71499008037633920L;
                                            if (jF3 < 0) {
                                                long j18 = j12 + 10;
                                                if (w4Var.f(j17) >= 0) {
                                                    j14 = j18;
                                                    j = jF3;
                                                }
                                            } else {
                                                j = jF3;
                                                j14 = j17;
                                            }
                                        }
                                    }
                                }
                                j = j10 ^ jF2;
                            }
                            j = j11 ^ jF;
                            j14 = j17;
                        }
                    }
                    j14 = j15;
                }
                this.f18634l = j14;
                return j;
            }
        }
        return readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawVarint64SlowPath() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            byte rawByte = readRawByte();
            j |= ((long) (rawByte & 127)) << i4;
            if ((rawByte & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readSFixed32() {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readSFixed64() {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readSInt32() {
        return CodedInputStream.decodeZigZag32(readRawVarint32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readSInt64() {
        return CodedInputStream.decodeZigZag64(readRawVarint64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final String readString() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j10 = this.f18637o;
            long j11 = this.f18634l;
            if (j <= j10 - j11) {
                byte[] bArr = new byte[rawVarint32];
                x4.g(j11, bArr, 0L, j);
                String str = new String(bArr, Internal.UTF_8);
                this.f18634l += j;
                return str;
            }
        }
        if (rawVarint32 > 0 && rawVarint32 <= e()) {
            byte[] bArr2 = new byte[rawVarint32];
            c(rawVarint32, bArr2);
            return new String(bArr2, Internal.UTF_8);
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final String readStringRequireUtf8() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j10 = this.f18637o;
            long j11 = this.f18634l;
            if (j <= j10 - j11) {
                String strC = a5.c(this.f18626c, (int) (j11 - this.f18635m), rawVarint32);
                this.f18634l += j;
                return strC;
            }
        }
        if (rawVarint32 >= 0 && rawVarint32 <= e()) {
            byte[] bArr = new byte[rawVarint32];
            c(rawVarint32, bArr);
            return a5.f18401a.d(bArr, 0, rawVarint32);
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readTag() throws InvalidProtocolBufferException {
        if (isAtEnd()) {
            this.f18632i = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.f18632i = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.f18632i;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readUInt32() {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readUInt64() {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void readUnknownGroup(int i4, MessageLite.Builder builder) throws InvalidProtocolBufferException {
        readGroup(i4, builder, ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void resetSizeCounter() {
        this.f18633k = (int) ((((long) this.j) + this.f18634l) - this.f18635m);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean skipField(int i4) throws InvalidProtocolBufferException {
        int tagWireType = WireFormat.getTagWireType(i4);
        if (tagWireType == 0) {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return true;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }
        if (tagWireType == 1) {
            skipRawBytes(8);
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i4), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        skipRawBytes(4);
        return true;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void skipRawBytes(int i4) throws InvalidProtocolBufferException {
        if (i4 < 0 || i4 > (((long) (this.f18629f - this.j)) - this.f18634l) + this.f18635m) {
            if (i4 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        while (i4 > 0) {
            if (a() == 0) {
                b();
            }
            int iMin = Math.min(i4, (int) a());
            i4 -= iMin;
            this.f18634l += (long) iMin;
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public final MessageLite readGroup(int i4, Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        checkRecursionLimit();
        this.recursionDepth++;
        MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i4, 4));
        this.recursionDepth--;
        return messageLite;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final MessageLite readMessage(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        MessageLite messageLite = (MessageLite) parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() == 0) {
            popLimit(iPushLimit);
            return messageLite;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean skipField(int i4, CodedOutputStream codedOutputStream) throws InvalidProtocolBufferException {
        int tagWireType = WireFormat.getTagWireType(i4);
        if (tagWireType == 0) {
            long rawVarint64 = readRawVarint64();
            codedOutputStream.writeUInt32NoTag(i4);
            codedOutputStream.writeUInt64NoTag(rawVarint64);
            return true;
        }
        if (tagWireType == 1) {
            long rawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeUInt32NoTag(i4);
            codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
            return true;
        }
        if (tagWireType == 2) {
            ByteString bytes = readBytes();
            codedOutputStream.writeUInt32NoTag(i4);
            codedOutputStream.writeBytesNoTag(bytes);
            return true;
        }
        if (tagWireType == 3) {
            codedOutputStream.writeUInt32NoTag(i4);
            skipMessage(codedOutputStream);
            int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i4), 4);
            checkLastTagWas(iMakeTag);
            codedOutputStream.writeUInt32NoTag(iMakeTag);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType == 5) {
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i4);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }
}
