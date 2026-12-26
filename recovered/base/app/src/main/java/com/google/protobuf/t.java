package com.google.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class t extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f18581a;

    public t(byte[] bArr) {
        bArr.getClass();
        this.f18581a = bArr;
    }

    @Override // com.google.protobuf.s
    public final boolean a(s sVar, int i4, int i10) {
        if (i10 > sVar.size()) {
            throw new IllegalArgumentException("Length too large: " + i10 + size());
        }
        int i11 = i4 + i10;
        if (i11 > sVar.size()) {
            throw new IllegalArgumentException("Ran off end of other: " + i4 + ", " + i10 + ", " + sVar.size());
        }
        if (!(sVar instanceof t)) {
            return sVar.substring(i4, i11).equals(substring(0, i10));
        }
        t tVar = (t) sVar;
        byte[] bArr = tVar.f18581a;
        int iB = b() + i10;
        int iB2 = b();
        int iB3 = tVar.b() + i4;
        while (iB2 < iB) {
            if (this.f18581a[iB2] != bArr[iB3]) {
                return false;
            }
            iB2++;
            iB3++;
        }
        return true;
    }

    @Override // com.google.protobuf.ByteString
    public final ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(this.f18581a, b(), size()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public final List asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    public int b() {
        return 0;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i4) {
        return this.f18581a[i4];
    }

    @Override // com.google.protobuf.ByteString
    public final void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f18581a, b(), size());
    }

    @Override // com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i4, int i10, int i11) {
        System.arraycopy(this.f18581a, i4, bArr, i10, i11);
    }

    @Override // com.google.protobuf.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ByteString) && size() == ((ByteString) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof t)) {
                return obj.equals(this);
            }
            t tVar = (t) obj;
            int iPeekCachedHashCode = peekCachedHashCode();
            int iPeekCachedHashCode2 = tVar.peekCachedHashCode();
            if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
                return a(tVar, 0, size());
            }
        }
        return false;
    }

    @Override // com.google.protobuf.s, com.google.protobuf.ByteString
    public byte internalByteAt(int i4) {
        return this.f18581a[i4];
    }

    @Override // com.google.protobuf.ByteString
    public final boolean isValidUtf8() {
        int iB = b();
        return a5.f18401a.j(this.f18581a, iB, size() + iB);
    }

    @Override // com.google.protobuf.ByteString
    public final CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(this.f18581a, b(), size(), true);
    }

    @Override // com.google.protobuf.ByteString
    public final InputStream newInput() {
        return new ByteArrayInputStream(this.f18581a, b(), size());
    }

    @Override // com.google.protobuf.ByteString
    public final int partialHash(int i4, int i10, int i11) {
        return Internal.partialHash(i4, this.f18581a, b() + i10, i11);
    }

    @Override // com.google.protobuf.ByteString
    public final int partialIsValidUtf8(int i4, int i10, int i11) {
        int iB = b() + i10;
        return a5.f18401a.l(i4, this.f18581a, iB, i11 + iB);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.f18581a.length;
    }

    @Override // com.google.protobuf.ByteString
    public final ByteString substring(int i4, int i10) {
        int iCheckRange = ByteString.checkRange(i4, i10, size());
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        return new p(this.f18581a, b() + i4, iCheckRange);
    }

    @Override // com.google.protobuf.ByteString
    public final String toStringInternal(Charset charset) {
        return new String(this.f18581a, b(), size(), charset);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public final void writeToInternal(OutputStream outputStream, int i4, int i10) throws IOException {
        outputStream.write(this.f18581a, b() + i4, i10);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeTo(ByteOutput byteOutput) {
        byteOutput.writeLazy(this.f18581a, b(), size());
    }
}
