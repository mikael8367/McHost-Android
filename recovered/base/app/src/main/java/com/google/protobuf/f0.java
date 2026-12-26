package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ByteOutput f18456e;

    public f0(ByteOutput byteOutput, int i4) {
        super(i4);
        if (byteOutput == null) {
            throw new NullPointerException("out");
        }
        this.f18456e = byteOutput;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void flush() {
        if (this.f18423c > 0) {
            g();
        }
    }

    public final void g() {
        this.f18456e.write(this.f18421a, 0, this.f18423c);
        this.f18423c = 0;
    }

    public final void h(int i4) {
        if (this.f18422b - this.f18423c < i4) {
            g();
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b10) {
        if (this.f18423c == this.f18422b) {
            g();
        }
        a(b10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBool(int i4, boolean z2) {
        h(11);
        d(i4, 0);
        a(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr) {
        writeByteArray(i4, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArrayNoTag(byte[] bArr, int i4, int i10) {
        writeUInt32NoTag(i10);
        write(bArr, i4, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteBuffer(int i4, ByteBuffer byteBuffer) {
        writeTag(i4, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytes(int i4, ByteString byteString) {
        writeTag(i4, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytesNoTag(ByteString byteString) {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32(int i4, int i10) {
        h(14);
        d(i4, 5);
        b(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32NoTag(int i4) {
        h(4);
        b(i4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i4, long j) {
        h(18);
        d(i4, 1);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) {
        h(8);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32(int i4, int i10) {
        h(20);
        d(i4, 0);
        if (i10 >= 0) {
            e(i10);
        } else {
            f(i10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32NoTag(int i4) {
        if (i4 >= 0) {
            writeUInt32NoTag(i4);
        } else {
            writeUInt64NoTag(i4);
        }
    }

    @Override // com.google.protobuf.d0, com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(byte[] bArr, int i4, int i10) {
        flush();
        this.f18456e.writeLazy(bArr, i4, i10);
        this.f18424d += i10;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite) {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite) {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageSetExtension(int i4, MessageLite messageLite) {
        writeTag(1, 3);
        writeUInt32(2, i4);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawBytes(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawMessageSetExtension(int i4, ByteString byteString) {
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
        int length = str.length() * 3;
        int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
        int i4 = iComputeUInt32SizeNoTag + length;
        int i10 = this.f18422b;
        if (i4 > i10) {
            byte[] bArr = new byte[length];
            int iF = a5.f18401a.f(str, bArr, 0, length);
            writeUInt32NoTag(iF);
            writeLazy(bArr, 0, iF);
            return;
        }
        if (i4 > i10 - this.f18423c) {
            g();
        }
        int i11 = this.f18423c;
        try {
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            byte[] bArr2 = this.f18421a;
            if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                int iE = a5.e(str);
                e(iE);
                this.f18423c = a5.f18401a.f(str, bArr2, this.f18423c, iE);
                this.f18424d += iE;
                return;
            }
            int i12 = i11 + iComputeUInt32SizeNoTag2;
            this.f18423c = i12;
            int iF2 = a5.f18401a.f(str, bArr2, i12, i10 - i12);
            this.f18423c = i11;
            int i13 = (iF2 - i11) - iComputeUInt32SizeNoTag2;
            e(i13);
            this.f18423c = iF2;
            this.f18424d += i13;
        } catch (y4 e10) {
            this.f18424d -= this.f18423c - i11;
            this.f18423c = i11;
            inefficientWriteStringNoTag(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new CodedOutputStream.OutOfSpaceException(e11);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeTag(int i4, int i10) {
        writeUInt32NoTag(WireFormat.makeTag(i4, i10));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32(int i4, int i10) {
        h(20);
        d(i4, 0);
        e(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32NoTag(int i4) {
        h(5);
        e(i4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i4, long j) {
        h(20);
        d(i4, 0);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) {
        h(10);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr, int i10, int i11) {
        writeTag(i4, 2);
        writeByteArrayNoTag(bArr, i10, i11);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite, x3 x3Var) {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite, x3Var);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, x3 x3Var) {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(x3Var));
        x3Var.f(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i4, int i10) {
        flush();
        this.f18456e.write(bArr, i4, i10);
        this.f18424d += i10;
    }

    @Override // com.google.protobuf.d0, com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(ByteBuffer byteBuffer) {
        flush();
        int iRemaining = byteBuffer.remaining();
        this.f18456e.writeLazy(byteBuffer);
        this.f18424d += iRemaining;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) {
        flush();
        int iRemaining = byteBuffer.remaining();
        this.f18456e.write(byteBuffer);
        this.f18424d += iRemaining;
    }
}
