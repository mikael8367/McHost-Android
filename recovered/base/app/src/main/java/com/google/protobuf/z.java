package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends CodedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f18671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18679i;
    public int j;

    public z(ByteBuffer byteBuffer, boolean z2) {
        super();
        this.j = Integer.MAX_VALUE;
        this.f18671a = byteBuffer;
        long jB = x4.b(byteBuffer);
        this.f18673c = jB;
        this.f18674d = ((long) byteBuffer.limit()) + jB;
        long jPosition = jB + ((long) byteBuffer.position());
        this.f18675e = jPosition;
        this.f18676f = jPosition;
        this.f18672b = z2;
    }

    public final void a() {
        long j = this.f18674d + ((long) this.f18677g);
        this.f18674d = j;
        int i4 = (int) (j - this.f18676f);
        int i10 = this.j;
        if (i4 <= i10) {
            this.f18677g = 0;
            return;
        }
        int i11 = i4 - i10;
        this.f18677g = i11;
        this.f18674d = j - ((long) i11);
    }

    public final int b() {
        return (int) (this.f18674d - this.f18675e);
    }

    public final ByteBuffer c(long j, long j10) {
        long j11 = this.f18673c;
        ByteBuffer byteBuffer = this.f18671a;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        try {
            try {
                byteBuffer.position((int) (j - j11));
                byteBuffer.limit((int) (j10 - j11));
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
                return byteBufferSlice;
            } catch (IllegalArgumentException e10) {
                InvalidProtocolBufferException invalidProtocolBufferExceptionTruncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                invalidProtocolBufferExceptionTruncatedMessage.initCause(e10);
                throw invalidProtocolBufferExceptionTruncatedMessage;
            }
        } catch (Throwable th2) {
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            throw th2;
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void checkLastTagWas(int i4) throws InvalidProtocolBufferException {
        if (this.f18678h != i4) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void enableAliasing(boolean z2) {
        this.f18679i = z2;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getBytesUntilLimit() {
        int i4 = this.j;
        if (i4 == Integer.MAX_VALUE) {
            return -1;
        }
        return i4 - getTotalBytesRead();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getLastTag() {
        return this.f18678h;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int getTotalBytesRead() {
        return (int) (this.f18675e - this.f18676f);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean isAtEnd() {
        return this.f18675e == this.f18674d;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final void popLimit(int i4) {
        this.j = i4;
        a();
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int pushLimit(int i4) throws InvalidProtocolBufferException {
        if (i4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int totalBytesRead = getTotalBytesRead() + i4;
        int i10 = this.j;
        if (totalBytesRead > i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.j = totalBytesRead;
        a();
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
        if (rawVarint32 <= 0 || rawVarint32 > b()) {
            if (rawVarint32 == 0) {
                return Internal.EMPTY_BYTE_BUFFER;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (this.f18672b || !this.f18679i) {
            byte[] bArr = new byte[rawVarint32];
            long j = rawVarint32;
            x4.g(this.f18675e, bArr, 0L, j);
            this.f18675e += j;
            return ByteBuffer.wrap(bArr);
        }
        long j10 = this.f18675e;
        long j11 = rawVarint32;
        ByteBuffer byteBufferC = c(j10, j10 + j11);
        this.f18675e += j11;
        return byteBufferC;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final ByteString readBytes() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 <= 0 || rawVarint32 > b()) {
            if (rawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (this.f18672b && this.f18679i) {
            long j = this.f18675e;
            long j10 = rawVarint32;
            ByteBuffer byteBufferC = c(j, j + j10);
            this.f18675e += j10;
            return ByteString.wrap(byteBufferC);
        }
        byte[] bArr = new byte[rawVarint32];
        long j11 = rawVarint32;
        x4.g(this.f18675e, bArr, 0L, j11);
        this.f18675e += j11;
        return ByteString.wrap(bArr);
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
        long j = this.f18675e;
        if (j == this.f18674d) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f18675e = 1 + j;
        return x4.f18650c.f(j);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final byte[] readRawBytes(int i4) throws InvalidProtocolBufferException {
        if (i4 < 0 || i4 > b()) {
            if (i4 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i4 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] bArr = new byte[i4];
        long j = this.f18675e;
        long j10 = i4;
        c(j, j + j10).get(bArr);
        this.f18675e += j10;
        return bArr;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final int readRawLittleEndian32() throws InvalidProtocolBufferException {
        long j = this.f18675e;
        if (this.f18674d - j < 4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f18675e = 4 + j;
        w4 w4Var = x4.f18650c;
        return ((w4Var.f(j + 3) & 255) << 24) | (w4Var.f(j) & 255) | ((w4Var.f(1 + j) & 255) << 8) | ((w4Var.f(2 + j) & 255) << 16);
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawLittleEndian64() throws InvalidProtocolBufferException {
        long j = this.f18675e;
        if (this.f18674d - j < 8) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.f18675e = 8 + j;
        w4 w4Var = x4.f18650c;
        return ((((long) w4Var.f(j + 7)) & 255) << 56) | (((long) w4Var.f(j)) & 255) | ((((long) w4Var.f(1 + j)) & 255) << 8) | ((((long) w4Var.f(2 + j)) & 255) << 16) | ((((long) w4Var.f(3 + j)) & 255) << 24) | ((((long) w4Var.f(4 + j)) & 255) << 32) | ((((long) w4Var.f(5 + j)) & 255) << 40) | ((((long) w4Var.f(6 + j)) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
      0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.f(r8) < 0) goto L34;
     */
    @Override // com.google.protobuf.CodedInputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int readRawVarint32() {
        /*
            r12 = this;
            long r0 = r12.f18675e
            long r2 = r12.f18674d
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            com.google.protobuf.w4 r4 = com.google.protobuf.x4.f18650c
            byte r5 = r4.f(r0)
            if (r5 < 0) goto L18
            r12.f18675e = r2
            return r5
        L18:
            long r6 = r12.f18674d
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.f(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.f(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.f(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.f(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.f(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.f(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.f(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.f(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.f(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.readRawVarint64SlowPath()
            int r0 = (int) r0
            return r0
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f18675e = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.z.readRawVarint32():int");
    }

    @Override // com.google.protobuf.CodedInputStream
    public final long readRawVarint64() {
        long j;
        long j10;
        long j11;
        int i4;
        long j12 = this.f18675e;
        if (this.f18674d != j12) {
            long j13 = 1 + j12;
            w4 w4Var = x4.f18650c;
            byte bF = w4Var.f(j12);
            if (bF >= 0) {
                this.f18675e = j13;
                return bF;
            }
            if (this.f18674d - j13 >= 9) {
                long j14 = 2 + j12;
                int iF = (w4Var.f(j13) << 7) ^ bF;
                if (iF >= 0) {
                    long j15 = 3 + j12;
                    int iF2 = iF ^ (w4Var.f(j14) << 14);
                    if (iF2 < 0) {
                        j14 = j12 + 4;
                        int iF3 = iF2 ^ (w4Var.f(j15) << 21);
                        if (iF3 < 0) {
                            i4 = (-2080896) ^ iF3;
                        } else {
                            j15 = 5 + j12;
                            long jF = ((long) iF3) ^ (((long) w4Var.f(j14)) << 28);
                            if (jF >= 0) {
                                j11 = 266354560;
                            } else {
                                long j16 = 6 + j12;
                                long jF2 = jF ^ (((long) w4Var.f(j15)) << 35);
                                if (jF2 < 0) {
                                    j10 = -34093383808L;
                                } else {
                                    j15 = 7 + j12;
                                    jF = jF2 ^ (((long) w4Var.f(j16)) << 42);
                                    if (jF >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        j16 = 8 + j12;
                                        jF2 = jF ^ (((long) w4Var.f(j15)) << 49);
                                        if (jF2 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            long j17 = j12 + 9;
                                            long jF3 = (jF2 ^ (((long) w4Var.f(j16)) << 56)) ^ 71499008037633920L;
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
                                j14 = j16;
                            }
                            j = j11 ^ jF;
                        }
                        this.f18675e = j14;
                        return j;
                    }
                    j = iF2 ^ 16256;
                    j14 = j15;
                    this.f18675e = j14;
                    return j;
                }
                i4 = iF ^ (-128);
                j = i4;
                this.f18675e = j14;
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
        if (rawVarint32 <= 0 || rawVarint32 > b()) {
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        byte[] bArr = new byte[rawVarint32];
        long j = rawVarint32;
        x4.g(this.f18675e, bArr, 0L, j);
        String str = new String(bArr, Internal.UTF_8);
        this.f18675e += j;
        return str;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final String readStringRequireUtf8() throws InvalidProtocolBufferException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0 && rawVarint32 <= b()) {
            String strC = a5.c(this.f18671a, (int) (this.f18675e - this.f18673c), rawVarint32);
            this.f18675e += (long) rawVarint32;
            return strC;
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
            this.f18678h = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.f18678h = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.f18678h;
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
        this.f18676f = this.f18675e;
    }

    @Override // com.google.protobuf.CodedInputStream
    public final boolean skipField(int i4) throws InvalidProtocolBufferException {
        int tagWireType = WireFormat.getTagWireType(i4);
        int i10 = 0;
        if (tagWireType == 0) {
            if (b() < 10) {
                while (i10 < 10) {
                    if (readRawByte() < 0) {
                        i10++;
                    }
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            while (i10 < 10) {
                long j = this.f18675e;
                this.f18675e = 1 + j;
                if (x4.f18650c.f(j) < 0) {
                    i10++;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
            return true;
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
        if (i4 >= 0 && i4 <= b()) {
            this.f18675e += (long) i4;
        } else {
            if (i4 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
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
