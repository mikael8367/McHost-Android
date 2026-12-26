package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18550c;

    public p(byte[] bArr, int i4, int i10) {
        super(bArr);
        ByteString.checkRange(i4, i4 + i10, bArr.length);
        this.f18549b = i4;
        this.f18550c = i10;
    }

    @Override // com.google.protobuf.t
    public final int b() {
        return this.f18549b;
    }

    @Override // com.google.protobuf.t, com.google.protobuf.ByteString
    public final byte byteAt(int i4) {
        ByteString.checkIndex(i4, this.f18550c);
        return this.f18581a[this.f18549b + i4];
    }

    @Override // com.google.protobuf.t, com.google.protobuf.ByteString
    public final void copyToInternal(byte[] bArr, int i4, int i10, int i11) {
        System.arraycopy(this.f18581a, this.f18549b + i4, bArr, i10, i11);
    }

    @Override // com.google.protobuf.t, com.google.protobuf.s, com.google.protobuf.ByteString
    public final byte internalByteAt(int i4) {
        return this.f18581a[this.f18549b + i4];
    }

    @Override // com.google.protobuf.t, com.google.protobuf.ByteString
    public final int size() {
        return this.f18550c;
    }
}
