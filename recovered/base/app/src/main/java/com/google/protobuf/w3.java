package com.google.protobuf;

import com.google.android.gms.internal.ads.hq1;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w3 extends ByteString {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f18617f = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f18619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteString f18620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18622e;

    public w3(ByteString byteString, ByteString byteString2) {
        this.f18619b = byteString;
        this.f18620c = byteString2;
        int size = byteString.size();
        this.f18621d = size;
        this.f18618a = byteString2.size() + size;
        this.f18622e = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    public static int a(int i4) {
        if (i4 >= 47) {
            return Integer.MAX_VALUE;
        }
        return f18617f[i4];
    }

    @Override // com.google.protobuf.ByteString
    public final ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public final List asReadOnlyByteBufferList() {
        s sVar;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f18622e);
        arrayDeque.push(this);
        ByteString byteString = this.f18619b;
        while (byteString instanceof w3) {
            w3 w3Var = (w3) byteString;
            arrayDeque.push(w3Var);
            byteString = w3Var.f18619b;
        }
        s sVar2 = (s) byteString;
        while (true) {
            if (!(sVar2 != null)) {
                return arrayList;
            }
            if (sVar2 == null) {
                throw new NoSuchElementException();
            }
            do {
                if (arrayDeque.isEmpty()) {
                    sVar = null;
                    break;
                }
                ByteString byteString2 = ((w3) arrayDeque.pop()).f18620c;
                while (byteString2 instanceof w3) {
                    w3 w3Var2 = (w3) byteString2;
                    arrayDeque.push(w3Var2);
                    byteString2 = w3Var2.f18619b;
                }
                sVar = (s) byteString2;
            } while (sVar.isEmpty());
            arrayList.add(sVar2.asReadOnlyByteBuffer());
            sVar2 = sVar;
        }
    }

    @Override // com.google.protobuf.ByteString
    public final byte byteAt(int i4) {
        ByteString.checkIndex(i4, this.f18618a);
        return internalByteAt(i4);
    }

    @Override // com.google.protobuf.ByteString
    public final void copyTo(ByteBuffer byteBuffer) {
        this.f18619b.copyTo(byteBuffer);
        this.f18620c.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    public final void copyToInternal(byte[] bArr, int i4, int i10, int i11) {
        int i12 = i4 + i11;
        ByteString byteString = this.f18619b;
        int i13 = this.f18621d;
        if (i12 <= i13) {
            byteString.copyToInternal(bArr, i4, i10, i11);
            return;
        }
        ByteString byteString2 = this.f18620c;
        if (i4 >= i13) {
            byteString2.copyToInternal(bArr, i4 - i13, i10, i11);
            return;
        }
        int i14 = i13 - i4;
        byteString.copyToInternal(bArr, i4, i10, i14);
        byteString2.copyToInternal(bArr, 0, i10 + i14, i11 - i14);
    }

    @Override // com.google.protobuf.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int size = byteString.size();
            int i4 = this.f18618a;
            if (i4 == size) {
                if (i4 == 0) {
                    return true;
                }
                int iPeekCachedHashCode = peekCachedHashCode();
                int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
                if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
                    hq1 hq1Var = new hq1(this);
                    s sVarA = hq1Var.a();
                    hq1 hq1Var2 = new hq1(byteString);
                    s sVarA2 = hq1Var2.a();
                    int i10 = 0;
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int size2 = sVarA.size() - i10;
                        int size3 = sVarA2.size() - i11;
                        int iMin = Math.min(size2, size3);
                        if (!(i10 == 0 ? sVarA.a(sVarA2, i11, iMin) : sVarA2.a(sVarA, i10, iMin))) {
                            break;
                        }
                        i12 += iMin;
                        if (i12 >= i4) {
                            if (i12 == i4) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == size2) {
                            sVarA = hq1Var.a();
                            i10 = 0;
                        } else {
                            i10 += iMin;
                        }
                        if (iMin == size3) {
                            sVarA2 = hq1Var2.a();
                            i11 = 0;
                        } else {
                            i11 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    public final int getTreeDepth() {
        return this.f18622e;
    }

    @Override // com.google.protobuf.ByteString
    public final byte internalByteAt(int i4) {
        int i10 = this.f18621d;
        return i4 < i10 ? this.f18619b.internalByteAt(i4) : this.f18620c.internalByteAt(i4 - i10);
    }

    @Override // com.google.protobuf.ByteString
    public final boolean isBalanced() {
        return this.f18618a >= a(this.f18622e);
    }

    @Override // com.google.protobuf.ByteString
    public final boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.f18619b.partialIsValidUtf8(0, 0, this.f18621d);
        ByteString byteString = this.f18620c;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public final Iterator<Byte> iterator2() {
        return new u3(this);
    }

    @Override // com.google.protobuf.ByteString
    public final CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance((Iterable<ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public final InputStream newInput() {
        return new v3(this);
    }

    @Override // com.google.protobuf.ByteString
    public final int partialHash(int i4, int i10, int i11) {
        int i12 = i10 + i11;
        ByteString byteString = this.f18619b;
        int i13 = this.f18621d;
        if (i12 <= i13) {
            return byteString.partialHash(i4, i10, i11);
        }
        ByteString byteString2 = this.f18620c;
        if (i10 >= i13) {
            return byteString2.partialHash(i4, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return byteString2.partialHash(byteString.partialHash(i4, i10, i14), 0, i11 - i14);
    }

    @Override // com.google.protobuf.ByteString
    public final int partialIsValidUtf8(int i4, int i10, int i11) {
        int i12 = i10 + i11;
        ByteString byteString = this.f18619b;
        int i13 = this.f18621d;
        if (i12 <= i13) {
            return byteString.partialIsValidUtf8(i4, i10, i11);
        }
        ByteString byteString2 = this.f18620c;
        if (i10 >= i13) {
            return byteString2.partialIsValidUtf8(i4, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return byteString2.partialIsValidUtf8(byteString.partialIsValidUtf8(i4, i10, i14), 0, i11 - i14);
    }

    @Override // com.google.protobuf.ByteString
    public final int size() {
        return this.f18618a;
    }

    @Override // com.google.protobuf.ByteString
    public final ByteString substring(int i4, int i10) {
        int i11 = this.f18618a;
        int iCheckRange = ByteString.checkRange(i4, i10, i11);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == i11) {
            return this;
        }
        ByteString byteString = this.f18619b;
        int i12 = this.f18621d;
        if (i10 <= i12) {
            return byteString.substring(i4, i10);
        }
        ByteString byteString2 = this.f18620c;
        return i4 >= i12 ? byteString2.substring(i4 - i12, i10 - i12) : new w3(byteString.substring(i4), byteString2.substring(0, i10 - i12));
    }

    @Override // com.google.protobuf.ByteString
    public final String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeTo(OutputStream outputStream) {
        this.f18619b.writeTo(outputStream);
        this.f18620c.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeToInternal(OutputStream outputStream, int i4, int i10) {
        int i11 = i4 + i10;
        ByteString byteString = this.f18619b;
        int i12 = this.f18621d;
        if (i11 <= i12) {
            byteString.writeToInternal(outputStream, i4, i10);
            return;
        }
        ByteString byteString2 = this.f18620c;
        if (i4 >= i12) {
            byteString2.writeToInternal(outputStream, i4 - i12, i10);
            return;
        }
        int i13 = i12 - i4;
        byteString.writeToInternal(outputStream, i4, i13);
        byteString2.writeToInternal(outputStream, 0, i10 - i13);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeToReverse(ByteOutput byteOutput) {
        this.f18620c.writeToReverse(byteOutput);
        this.f18619b.writeToReverse(byteOutput);
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator, reason: avoid collision after fix types in other method */
    public final Iterator<Byte> iterator2() {
        return new u3(this);
    }

    @Override // com.google.protobuf.ByteString
    public final void writeTo(ByteOutput byteOutput) {
        this.f18619b.writeTo(byteOutput);
        this.f18620c.writeTo(byteOutput);
    }
}
