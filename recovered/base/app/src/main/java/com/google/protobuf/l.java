package com.google.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18526a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ByteString f18528c;

    public l(ByteString byteString) {
        this.f18528c = byteString;
        this.f18527b = byteString.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18526a < this.f18527b;
    }

    @Override // com.google.protobuf.ByteString.ByteIterator
    public final byte nextByte() {
        int i4 = this.f18526a;
        if (i4 >= this.f18527b) {
            throw new NoSuchElementException();
        }
        this.f18526a = i4 + 1;
        return this.f18528c.internalByteAt(i4);
    }
}
