package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends InputStream {
    public byte[] C;
    public int D;
    public long E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f18516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f18517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18518c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18521f;

    public k2(Iterable iterable) {
        this.f18516a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f18518c++;
        }
        this.f18519d = -1;
        if (k()) {
            return;
        }
        this.f18517b = Internal.EMPTY_BYTE_BUFFER;
        this.f18519d = 0;
        this.f18520e = 0;
        this.E = 0L;
    }

    public final void I(int i4) {
        int i10 = this.f18520e + i4;
        this.f18520e = i10;
        if (i10 == this.f18517b.limit()) {
            k();
        }
    }

    public final boolean k() {
        this.f18519d++;
        Iterator it = this.f18516a;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f18517b = byteBuffer;
        this.f18520e = byteBuffer.position();
        if (this.f18517b.hasArray()) {
            this.f18521f = true;
            this.C = this.f18517b.array();
            this.D = this.f18517b.arrayOffset();
        } else {
            this.f18521f = false;
            this.E = x4.b(this.f18517b);
            this.C = null;
        }
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f18519d == this.f18518c) {
            return -1;
        }
        if (this.f18521f) {
            int i4 = this.C[this.f18520e + this.D] & 255;
            I(1);
            return i4;
        }
        int iF = x4.f18650c.f(((long) this.f18520e) + this.E) & 255;
        I(1);
        return iF;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) {
        if (this.f18519d == this.f18518c) {
            return -1;
        }
        int iLimit = this.f18517b.limit();
        int i11 = this.f18520e;
        int i12 = iLimit - i11;
        if (i10 > i12) {
            i10 = i12;
        }
        if (this.f18521f) {
            System.arraycopy(this.C, i11 + this.D, bArr, i4, i10);
            I(i10);
            return i10;
        }
        int iPosition = this.f18517b.position();
        this.f18517b.position(this.f18520e);
        this.f18517b.get(bArr, i4, i10);
        this.f18517b.position(iPosition);
        I(i10);
        return i10;
    }
}
