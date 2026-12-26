package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ub extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ob f13561a;

    public ub(ob obVar, int i4) {
        this.f13561a = obVar;
        ((ByteArrayOutputStream) this).buf = obVar.g(Math.max(i4, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13561a.l(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f13561a.l(((ByteArrayOutputStream) this).buf);
    }

    public final void k(int i4) {
        int i10 = ((ByteArrayOutputStream) this).count;
        if (i10 + i4 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i11 = i10 + i4;
        ob obVar = this.f13561a;
        byte[] bArrG = obVar.g(i11 + i11);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrG, 0, ((ByteArrayOutputStream) this).count);
        obVar.l(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrG;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i4) {
        k(1);
        super.write(i4);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i4, int i10) {
        k(i10);
        super.write(bArr, i4, i10);
    }
}
