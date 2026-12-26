package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18393a;

    public a(InputStream inputStream, int i4) {
        super(inputStream);
        this.f18393a = i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return Math.min(super.available(), this.f18393a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f18393a <= 0) {
            return -1;
        }
        int i4 = super.read();
        if (i4 >= 0) {
            this.f18393a--;
        }
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        int iSkip = (int) super.skip(Math.min(j, this.f18393a));
        if (iSkip >= 0) {
            this.f18393a -= iSkip;
        }
        return iSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = this.f18393a;
        if (i11 <= 0) {
            return -1;
        }
        int i12 = super.read(bArr, i4, Math.min(i10, i11));
        if (i12 >= 0) {
            this.f18393a -= i12;
        }
        return i12;
    }
}
