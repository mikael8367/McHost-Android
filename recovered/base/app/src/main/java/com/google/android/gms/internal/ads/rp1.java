package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rp1 extends InputStream {
    public byte[] C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f12481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f12482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12486f;

    public final void I(int i4) {
        int i10 = this.f12485e + i4;
        this.f12485e = i10;
        if (i10 == this.f12482b.limit()) {
            k();
        }
    }

    public final boolean k() {
        ByteBuffer byteBuffer;
        Iterator it = this.f12481a;
        do {
            this.f12484d++;
            if (!it.hasNext()) {
                return false;
            }
            byteBuffer = (ByteBuffer) it.next();
            this.f12482b = byteBuffer;
        } while (!byteBuffer.hasRemaining());
        this.f12485e = this.f12482b.position();
        if (this.f12482b.hasArray()) {
            this.f12486f = true;
            this.C = this.f12482b.array();
            this.D = this.f12482b.arrayOffset();
        } else {
            this.f12486f = false;
            this.C = null;
        }
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f12484d == this.f12483c) {
            return -1;
        }
        if (this.f12486f) {
            int i4 = this.C[this.f12485e + this.D] & 255;
            I(1);
            return i4;
        }
        int i10 = this.f12482b.get(this.f12485e) & 255;
        I(1);
        return i10;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) {
        if (this.f12484d == this.f12483c) {
            return -1;
        }
        int iLimit = this.f12482b.limit();
        int i11 = this.f12485e;
        int i12 = iLimit - i11;
        if (i10 > i12) {
            i10 = i12;
        }
        if (this.f12486f) {
            System.arraycopy(this.C, i11 + this.D, bArr, i4, i10);
            I(i10);
            return i10;
        }
        int iPosition = this.f12482b.position();
        this.f12482b.position(this.f12485e);
        this.f12482b.get(bArr, i4, i10);
        this.f12482b.position(iPosition);
        I(i10);
        return i10;
    }
}
