package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CodedOutputStream f18559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18560b;

    public r(int i4) {
        byte[] bArr = new byte[i4];
        this.f18560b = bArr;
        this.f18559a = CodedOutputStream.newInstance(bArr);
    }
}
