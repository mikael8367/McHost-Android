package ph;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f30016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Deflater f30017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30018c;

    public l(h hVar, Deflater deflater) {
        this.f30016a = b.b(hVar);
        this.f30017b = deflater;
    }

    @Override // ph.f0
    public final void Y(long j, h source) throws IOException {
        kotlin.jvm.internal.m.f(source, "source");
        b.e(source.f30003b, 0L, j);
        while (j > 0) {
            c0 c0Var = source.f30002a;
            kotlin.jvm.internal.m.c(c0Var);
            int iMin = (int) Math.min(j, c0Var.f29975c - c0Var.f29974b);
            this.f30017b.setInput(c0Var.f29973a, c0Var.f29974b, iMin);
            k(false);
            long j10 = iMin;
            source.f30003b -= j10;
            int i4 = c0Var.f29974b + iMin;
            c0Var.f29974b = i4;
            if (i4 == c0Var.f29975c) {
                source.f30002a = c0Var.a();
                d0.a(c0Var);
            }
            j -= j10;
        }
    }

    @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f30017b;
        if (this.f30018c) {
            return;
        }
        deflater.finish();
        k(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f30016a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f30018c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // ph.f0
    public final j0 d() {
        return this.f30016a.f29963a.d();
    }

    @Override // ph.f0, java.io.Flushable
    public final void flush() throws IOException {
        k(true);
        this.f30016a.flush();
    }

    public final void k(boolean z2) throws IOException {
        c0 c0VarW0;
        int iDeflate;
        a0 a0Var = this.f30016a;
        h hVar = a0Var.f29964b;
        while (true) {
            c0VarW0 = hVar.w0(1);
            byte[] bArr = c0VarW0.f29973a;
            Deflater deflater = this.f30017b;
            if (z2) {
                try {
                    int i4 = c0VarW0.f29975c;
                    iDeflate = deflater.deflate(bArr, i4, 8192 - i4, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                int i10 = c0VarW0.f29975c;
                iDeflate = deflater.deflate(bArr, i10, 8192 - i10);
            }
            if (iDeflate > 0) {
                c0VarW0.f29975c += iDeflate;
                hVar.f30003b += (long) iDeflate;
                a0Var.k();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (c0VarW0.f29974b == c0VarW0.f29975c) {
            hVar.f30002a = c0VarW0.a();
            d0.a(c0VarW0);
        }
    }

    public final String toString() {
        return "DeflaterSink(" + this.f30016a + ')';
    }
}
