package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.zip.DataFormatException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cc extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17098b;

    public /* synthetic */ cc(Closeable closeable, int i4) {
        this.f17097a = i4;
        this.f17098b = closeable;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        switch (this.f17097a) {
            case 2:
                return ((ByteBuffer) this.f17098b).remaining();
            case 3:
                return (int) Math.min(((ph.h) this.f17098b).f30003b, Integer.MAX_VALUE);
            case 4:
                ph.b0 b0Var = (ph.b0) this.f17098b;
                if (b0Var.f29969c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(b0Var.f29968b.f30003b, Integer.MAX_VALUE);
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f17097a) {
            case 3:
                break;
            case 4:
                ((ph.b0) this.f17098b).close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i4) {
        switch (this.f17097a) {
            case 2:
                ((ByteBuffer) this.f17098b).mark();
                break;
            default:
                super.mark(i4);
                break;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.f17097a) {
            case 2:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f17097a) {
            case 0:
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) == -1) {
                    return -1;
                }
                return bArr[0];
            case 1:
                byte[] bArr2 = new byte[1];
                if (((uo1) this.f17098b).k(bArr2, 0, 1) == -1) {
                    return -1;
                }
                return bArr2[0];
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) this.f17098b;
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer.get() & 255;
                }
                return -1;
            case 3:
                ph.h hVar = (ph.h) this.f17098b;
                if (hVar.f30003b > 0) {
                    return hVar.readByte() & 255;
                }
                return -1;
            default:
                ph.b0 b0Var = (ph.b0) this.f17098b;
                ph.h hVar2 = b0Var.f29968b;
                if (b0Var.f29969c) {
                    throw new IOException("closed");
                }
                if (hVar2.f30003b == 0 && b0Var.f29967a.y(8192L, hVar2) == -1) {
                    return -1;
                }
                return hVar2.readByte() & 255;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        switch (this.f17097a) {
            case 2:
                try {
                    ((ByteBuffer) this.f17098b).reset();
                    return;
                } catch (InvalidMarkException e10) {
                    throw new IOException(e10);
                }
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        switch (this.f17097a) {
            case 1:
                if (j <= 0) {
                    return 0L;
                }
                int i4 = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
                ((uo1) this.f17098b).m(i4);
                return i4;
            default:
                return super.skip(j);
        }
    }

    public String toString() {
        switch (this.f17097a) {
            case 3:
                return ((ph.h) this.f17098b) + ".inputStream()";
            case 4:
                return ((ph.b0) this.f17098b) + ".inputStream()";
            default:
                return super.toString();
        }
    }

    public cc(dc dcVar, uo1 uo1Var) {
        this.f17097a = 1;
        this.f17098b = uo1Var;
    }

    public cc(com.google.protobuf.k3 k3Var) {
        this.f17097a = 2;
        this.f17098b = k3Var.f18522a.slice();
    }

    @Override // java.io.InputStream
    public final int read(byte[] sink, int i4, int i10) throws IOException {
        switch (this.f17097a) {
            case 0:
                dc dcVar = (dc) this.f17098b;
                try {
                    int iInflate = dcVar.f17121a.inflate(sink, i4, i10);
                    if (iInflate > 0) {
                        return iInflate;
                    }
                    if (i10 == 0) {
                        return 0;
                    }
                    if (dcVar.f17121a.getRemaining() == 0) {
                        return -1;
                    }
                    int remaining = dcVar.f17121a.getRemaining();
                    throw new IOException(x8.b.b(new StringBuilder(String.valueOf(i10).length() + 70 + String.valueOf(remaining).length()), "Read no bytes (requested up to ", i10, ") but did not reach end of stream, had ", remaining));
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            case 1:
                return ((uo1) this.f17098b).k(sink, i4, i10);
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) this.f17098b;
                if (!byteBuffer.hasRemaining()) {
                    return -1;
                }
                int iMin = Math.min(i10, byteBuffer.remaining());
                byteBuffer.get(sink, i4, iMin);
                return iMin;
            case 3:
                kotlin.jvm.internal.m.f(sink, "sink");
                return ((ph.h) this.f17098b).read(sink, i4, i10);
            default:
                kotlin.jvm.internal.m.f(sink, "data");
                ph.b0 b0Var = (ph.b0) this.f17098b;
                ph.h hVar = b0Var.f29968b;
                if (!b0Var.f29969c) {
                    ph.b.e(sink.length, i4, i10);
                    if (hVar.f30003b == 0 && b0Var.f29967a.y(8192L, hVar) == -1) {
                        return -1;
                    }
                    return hVar.read(sink, i4, i10);
                }
                throw new IOException("closed");
        }
    }

    private final void k() {
    }
}
