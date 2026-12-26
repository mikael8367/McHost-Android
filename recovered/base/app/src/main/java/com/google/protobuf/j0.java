package com.google.protobuf;

import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f18495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f18496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18501g;

    public j0(ByteBuffer byteBuffer) {
        super();
        this.f18495a = byteBuffer;
        this.f18496b = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        long jB = x4.b(byteBuffer);
        this.f18497c = jB;
        long jPosition = ((long) byteBuffer.position()) + jB;
        this.f18498d = jPosition;
        long jLimit = jB + ((long) byteBuffer.limit());
        this.f18499e = jLimit;
        this.f18500f = jLimit - 10;
        this.f18501g = jPosition;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void flush() {
        this.f18495a.position((int) (this.f18501g - this.f18497c));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return (int) (this.f18501g - this.f18498d);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        return (int) (this.f18499e - this.f18501g);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b10) throws CodedOutputStream.OutOfSpaceException {
        long j = this.f18501g;
        long j10 = this.f18499e;
        if (j >= j10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f18501g), Long.valueOf(j10), 1));
        }
        this.f18501g = 1 + j;
        x4.m(b10, j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBool(int i4, boolean z2) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 0);
        write(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr) throws CodedOutputStream.OutOfSpaceException {
        writeByteArray(i4, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArrayNoTag(byte[] bArr, int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(i10);
        write(bArr, i4, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteBuffer(int i4, ByteBuffer byteBuffer) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytes(int i4, ByteString byteString) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytesNoTag(ByteString byteString) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32(int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 5);
        writeFixed32NoTag(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32NoTag(int i4) {
        this.f18496b.putInt((int) (this.f18501g - this.f18497c), i4);
        this.f18501g += 4;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i4, long j) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 1);
        writeFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) {
        this.f18496b.putLong((int) (this.f18501g - this.f18497c), j);
        this.f18501g += 8;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32(int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 0);
        writeInt32NoTag(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32NoTag(int i4) throws CodedOutputStream.OutOfSpaceException {
        if (i4 >= 0) {
            writeUInt32NoTag(i4);
        } else {
            writeUInt64NoTag(i4);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(byte[] bArr, int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        write(bArr, i4, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageSetExtension(int i4, MessageLite messageLite) throws CodedOutputStream.OutOfSpaceException {
        writeTag(1, 3);
        writeUInt32(2, i4);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawBytes(ByteBuffer byteBuffer) throws CodedOutputStream.OutOfSpaceException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawMessageSetExtension(int i4, ByteString byteString) throws CodedOutputStream.OutOfSpaceException {
        writeTag(1, 3);
        writeUInt32(2, i4);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeString(int i4, String str) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeStringNoTag(str);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeStringNoTag(String str) throws CodedOutputStream.OutOfSpaceException {
        long j = this.f18497c;
        ByteBuffer byteBuffer = this.f18496b;
        long j10 = this.f18501g;
        try {
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                int iE = a5.e(str);
                writeUInt32NoTag(iE);
                byteBuffer.position((int) (this.f18501g - j));
                a5.d(str, byteBuffer);
                this.f18501g += (long) iE;
                return;
            }
            int i4 = ((int) (this.f18501g - j)) + iComputeUInt32SizeNoTag2;
            byteBuffer.position(i4);
            a5.d(str, byteBuffer);
            int iPosition = byteBuffer.position() - i4;
            writeUInt32NoTag(iPosition);
            this.f18501g += (long) iPosition;
        } catch (y4 e10) {
            this.f18501g = j10;
            byteBuffer.position((int) (j10 - j));
            inefficientWriteStringNoTag(str, e10);
        } catch (IllegalArgumentException e11) {
            throw new CodedOutputStream.OutOfSpaceException(e11);
        } catch (IndexOutOfBoundsException e12) {
            throw new CodedOutputStream.OutOfSpaceException(e12);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeTag(int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(WireFormat.makeTag(i4, i10));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32(int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 0);
        writeUInt32NoTag(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32NoTag(int i4) throws CodedOutputStream.OutOfSpaceException {
        if (this.f18501g <= this.f18500f) {
            while ((i4 & (-128)) != 0) {
                long j = this.f18501g;
                this.f18501g = j + 1;
                x4.m((byte) ((i4 & 127) | 128), j);
                i4 >>>= 7;
            }
            long j10 = this.f18501g;
            this.f18501g = 1 + j10;
            x4.m((byte) i4, j10);
            return;
        }
        while (true) {
            long j11 = this.f18501g;
            long j12 = this.f18499e;
            if (j11 >= j12) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f18501g), Long.valueOf(j12), 1));
            }
            if ((i4 & (-128)) == 0) {
                this.f18501g = 1 + j11;
                x4.m((byte) i4, j11);
                return;
            } else {
                this.f18501g = j11 + 1;
                x4.m((byte) ((i4 & 127) | 128), j11);
                i4 >>>= 7;
            }
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i4, long j) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 0);
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) throws CodedOutputStream.OutOfSpaceException {
        if (this.f18501g <= this.f18500f) {
            while ((j & (-128)) != 0) {
                long j10 = this.f18501g;
                this.f18501g = j10 + 1;
                x4.m((byte) ((((int) j) & 127) | 128), j10);
                j >>>= 7;
            }
            long j11 = this.f18501g;
            this.f18501g = 1 + j11;
            x4.m((byte) j, j11);
            return;
        }
        while (true) {
            long j12 = this.f18501g;
            long j13 = this.f18499e;
            if (j12 >= j13) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f18501g), Long.valueOf(j13), 1));
            }
            if ((j & (-128)) == 0) {
                this.f18501g = 1 + j12;
                x4.m((byte) j, j12);
                return;
            } else {
                this.f18501g = j12 + 1;
                x4.m((byte) ((((int) j) & 127) | 128), j12);
                j >>>= 7;
            }
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr, int i10, int i11) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeByteArrayNoTag(bArr, i10, i11);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(ByteBuffer byteBuffer) throws CodedOutputStream.OutOfSpaceException {
        write(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite, x3 x3Var) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite, x3Var);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, x3 x3Var) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(x3Var));
        x3Var.f(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        long j = this.f18499e;
        if (bArr != null && i4 >= 0 && i10 >= 0 && bArr.length - i10 >= i4) {
            long j10 = i10;
            long j11 = j - j10;
            long j12 = this.f18501g;
            if (j11 >= j12) {
                x4.f18650c.d(bArr, i4, j12, j10);
                this.f18501g += j10;
                return;
            }
        }
        if (bArr == null) {
            throw new NullPointerException("value");
        }
        throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f18501g), Long.valueOf(j), Integer.valueOf(i10)));
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) throws CodedOutputStream.OutOfSpaceException {
        ByteBuffer byteBuffer2 = this.f18496b;
        try {
            int iRemaining = byteBuffer.remaining();
            byteBuffer2.position((int) (this.f18501g - this.f18497c));
            byteBuffer2.put(byteBuffer);
            this.f18501g += (long) iRemaining;
        } catch (BufferOverflowException e10) {
            throw new CodedOutputStream.OutOfSpaceException(e10);
        }
    }
}
