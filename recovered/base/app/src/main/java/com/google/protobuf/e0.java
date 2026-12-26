package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class e0 extends CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18432d;

    public e0(byte[] bArr, int i4, int i10) {
        super();
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i11 = i4 + i10;
        if ((i4 | i10 | (bArr.length - i11)) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i10)));
        }
        this.f18429a = bArr;
        this.f18430b = i4;
        this.f18432d = i4;
        this.f18431c = i11;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return this.f18432d - this.f18430b;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        return this.f18431c - this.f18432d;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b10) throws CodedOutputStream.OutOfSpaceException {
        try {
            byte[] bArr = this.f18429a;
            int i4 = this.f18432d;
            this.f18432d = i4 + 1;
            bArr[i4] = b10;
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
        }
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
    public final void writeFixed32NoTag(int i4) throws CodedOutputStream.OutOfSpaceException {
        try {
            byte[] bArr = this.f18429a;
            int i10 = this.f18432d;
            int i11 = i10 + 1;
            this.f18432d = i11;
            bArr[i10] = (byte) (i4 & 255);
            int i12 = i10 + 2;
            this.f18432d = i12;
            bArr[i11] = (byte) ((i4 >> 8) & 255);
            int i13 = i10 + 3;
            this.f18432d = i13;
            bArr[i12] = (byte) ((i4 >> 16) & 255);
            this.f18432d = i10 + 4;
            bArr[i13] = (byte) ((i4 >> 24) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i4, long j) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 1);
        writeFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) throws CodedOutputStream.OutOfSpaceException {
        try {
            byte[] bArr = this.f18429a;
            int i4 = this.f18432d;
            int i10 = i4 + 1;
            this.f18432d = i10;
            bArr[i4] = (byte) (((int) j) & 255);
            int i11 = i4 + 2;
            this.f18432d = i11;
            bArr[i10] = (byte) (((int) (j >> 8)) & 255);
            int i12 = i4 + 3;
            this.f18432d = i12;
            bArr[i11] = (byte) (((int) (j >> 16)) & 255);
            int i13 = i4 + 4;
            this.f18432d = i13;
            bArr[i12] = (byte) (((int) (j >> 24)) & 255);
            int i14 = i4 + 5;
            this.f18432d = i14;
            bArr[i13] = (byte) (((int) (j >> 32)) & 255);
            int i15 = i4 + 6;
            this.f18432d = i15;
            bArr[i14] = (byte) (((int) (j >> 40)) & 255);
            int i16 = i4 + 7;
            this.f18432d = i16;
            bArr[i15] = (byte) (((int) (j >> 48)) & 255);
            this.f18432d = i4 + 8;
            bArr[i16] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
        }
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
        int i4 = this.f18432d;
        try {
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            byte[] bArr = this.f18429a;
            if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                writeUInt32NoTag(a5.e(str));
                this.f18432d = a5.f18401a.f(str, bArr, this.f18432d, spaceLeft());
                return;
            }
            int i10 = i4 + iComputeUInt32SizeNoTag2;
            this.f18432d = i10;
            int iF = a5.f18401a.f(str, bArr, i10, spaceLeft());
            this.f18432d = i4;
            writeUInt32NoTag((iF - i4) - iComputeUInt32SizeNoTag2);
            this.f18432d = iF;
        } catch (y4 e10) {
            this.f18432d = i4;
            inefficientWriteStringNoTag(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new CodedOutputStream.OutOfSpaceException(e11);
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
        while (true) {
            int i10 = i4 & (-128);
            byte[] bArr = this.f18429a;
            if (i10 == 0) {
                int i11 = this.f18432d;
                this.f18432d = i11 + 1;
                bArr[i11] = (byte) i4;
                return;
            } else {
                try {
                    int i12 = this.f18432d;
                    this.f18432d = i12 + 1;
                    bArr[i12] = (byte) ((i4 & 127) | 128);
                    i4 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
                }
            }
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i4, long j) throws CodedOutputStream.OutOfSpaceException {
        writeTag(i4, 0);
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) throws CodedOutputStream.OutOfSpaceException {
        boolean z2 = CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS;
        byte[] bArr = this.f18429a;
        if (z2 && spaceLeft() >= 10) {
            while ((j & (-128)) != 0) {
                int i4 = this.f18432d;
                this.f18432d = i4 + 1;
                x4.n(bArr, i4, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i10 = this.f18432d;
            this.f18432d = i10 + 1;
            x4.n(bArr, i10, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                int i11 = this.f18432d;
                this.f18432d = i11 + 1;
                bArr[i11] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), 1), e10);
            }
        }
        int i12 = this.f18432d;
        this.f18432d = i12 + 1;
        bArr[i12] = (byte) j;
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
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(x3Var));
        x3Var.f(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, x3 x3Var) throws CodedOutputStream.OutOfSpaceException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(x3Var));
        x3Var.f(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i4, int i10) throws CodedOutputStream.OutOfSpaceException {
        try {
            System.arraycopy(bArr, i4, this.f18429a, this.f18432d, i10);
            this.f18432d += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), Integer.valueOf(i10)), e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) throws CodedOutputStream.OutOfSpaceException {
        int iRemaining = byteBuffer.remaining();
        try {
            byteBuffer.get(this.f18429a, this.f18432d, iRemaining);
            this.f18432d += iRemaining;
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f18432d), Integer.valueOf(this.f18431c), Integer.valueOf(iRemaining)), e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void flush() {
    }
}
