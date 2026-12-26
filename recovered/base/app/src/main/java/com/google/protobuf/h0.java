package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OutputStream f18478e;

    public h0(OutputStream outputStream, int i4) {
        super(i4);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f18478e = outputStream;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void flush() throws IOException {
        if (this.f18423c > 0) {
            g();
        }
    }

    public final void g() throws IOException {
        this.f18478e.write(this.f18421a, 0, this.f18423c);
        this.f18423c = 0;
    }

    public final void h(int i4) throws IOException {
        if (this.f18422b - this.f18423c < i4) {
            g();
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b10) throws IOException {
        if (this.f18423c == this.f18422b) {
            g();
        }
        a(b10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBool(int i4, boolean z2) throws IOException {
        h(11);
        d(i4, 0);
        a(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr) throws IOException {
        writeByteArray(i4, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArrayNoTag(byte[] bArr, int i4, int i10) throws IOException {
        writeUInt32NoTag(i10);
        write(bArr, i4, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteBuffer(int i4, ByteBuffer byteBuffer) throws IOException {
        writeTag(i4, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytes(int i4, ByteString byteString) throws IOException {
        writeTag(i4, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytesNoTag(ByteString byteString) throws IOException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32(int i4, int i10) throws IOException {
        h(14);
        d(i4, 5);
        b(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32NoTag(int i4) throws IOException {
        h(4);
        b(i4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i4, long j) throws IOException {
        h(18);
        d(i4, 1);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) throws IOException {
        h(8);
        c(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32(int i4, int i10) throws IOException {
        h(20);
        d(i4, 0);
        if (i10 >= 0) {
            e(i10);
        } else {
            f(i10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32NoTag(int i4) throws IOException {
        if (i4 >= 0) {
            writeUInt32NoTag(i4);
        } else {
            writeUInt64NoTag(i4);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite) throws IOException {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageSetExtension(int i4, MessageLite messageLite) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i4);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawMessageSetExtension(int i4, ByteString byteString) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i4);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeString(int i4, String str) throws IOException {
        writeTag(i4, 2);
        writeStringNoTag(str);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeStringNoTag(String str) throws IOException {
        int iE;
        try {
            int length = str.length() * 3;
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
            int i4 = iComputeUInt32SizeNoTag + length;
            int i10 = this.f18422b;
            if (i4 > i10) {
                byte[] bArr = new byte[length];
                int iF = a5.f18401a.f(str, bArr, 0, length);
                writeUInt32NoTag(iF);
                write(bArr, 0, iF);
                return;
            }
            if (i4 > i10 - this.f18423c) {
                g();
            }
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            int i11 = this.f18423c;
            byte[] bArr2 = this.f18421a;
            try {
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i12 = i11 + iComputeUInt32SizeNoTag2;
                        this.f18423c = i12;
                        int iF2 = a5.f18401a.f(str, bArr2, i12, i10 - i12);
                        this.f18423c = i11;
                        iE = (iF2 - i11) - iComputeUInt32SizeNoTag2;
                        e(iE);
                        this.f18423c = iF2;
                    } else {
                        iE = a5.e(str);
                        e(iE);
                        this.f18423c = a5.f18401a.f(str, bArr2, this.f18423c, iE);
                    }
                    this.f18424d += iE;
                } catch (y4 e10) {
                    this.f18424d -= this.f18423c - i11;
                    this.f18423c = i11;
                    throw e10;
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new CodedOutputStream.OutOfSpaceException(e11);
            }
        } catch (y4 e12) {
            inefficientWriteStringNoTag(str, e12);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeTag(int i4, int i10) throws IOException {
        writeUInt32NoTag(WireFormat.makeTag(i4, i10));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32(int i4, int i10) throws IOException {
        h(20);
        d(i4, 0);
        e(i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32NoTag(int i4) throws IOException {
        h(5);
        e(i4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i4, long j) throws IOException {
        h(20);
        d(i4, 0);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) throws IOException {
        h(10);
        f(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i4, byte[] bArr, int i10, int i11) throws IOException {
        writeTag(i4, 2);
        writeByteArrayNoTag(bArr, i10, i11);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i4, MessageLite messageLite, x3 x3Var) throws IOException {
        writeTag(i4, 2);
        writeMessageNoTag(messageLite, x3Var);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, x3 x3Var) throws IOException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(x3Var));
        x3Var.f(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f18423c;
        int i12 = this.f18422b;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f18421a;
        if (i13 >= i10) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f18423c += i10;
            this.f18424d += i10;
            return;
        }
        int i14 = i12 - i11;
        System.arraycopy(bArr, i4, bArr2, i11, i14);
        int i15 = i4 + i14;
        int i16 = i10 - i14;
        this.f18423c = i12;
        this.f18424d += i14;
        g();
        if (i16 <= i12) {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f18423c = i16;
        } else {
            this.f18478e.write(bArr, i15, i16);
        }
        this.f18424d += i16;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        int i4 = this.f18423c;
        int i10 = this.f18422b;
        int i11 = i10 - i4;
        byte[] bArr = this.f18421a;
        if (i11 >= iRemaining) {
            byteBuffer.get(bArr, i4, iRemaining);
            this.f18423c += iRemaining;
            this.f18424d += iRemaining;
            return;
        }
        int i12 = i10 - i4;
        byteBuffer.get(bArr, i4, i12);
        int i13 = iRemaining - i12;
        this.f18423c = i10;
        this.f18424d += i12;
        g();
        while (i13 > i10) {
            byteBuffer.get(bArr, 0, i10);
            this.f18478e.write(bArr, 0, i10);
            i13 -= i10;
            this.f18424d += i10;
        }
        byteBuffer.get(bArr, 0, i13);
        this.f18423c = i13;
        this.f18424d += i13;
    }
}
