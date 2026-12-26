package ph;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f30031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inflater f30032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30034d;

    public s(b0 b0Var, Inflater inflater) {
        this.f30031a = b0Var;
        this.f30032b = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f30034d) {
            return;
        }
        this.f30032b.end();
        this.f30034d = true;
        this.f30031a.close();
    }

    @Override // ph.h0
    public final j0 d() {
        return this.f30031a.f29967a.d();
    }

    public final long k(long j, h sink) throws IOException {
        Inflater inflater = this.f30032b;
        kotlin.jvm.internal.m.f(sink, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        if (this.f30034d) {
            throw new IllegalStateException("closed");
        }
        if (j != 0) {
            try {
                c0 c0VarW0 = sink.w0(1);
                int iMin = (int) Math.min(j, 8192 - c0VarW0.f29975c);
                boolean zNeedsInput = inflater.needsInput();
                b0 b0Var = this.f30031a;
                if (zNeedsInput && !b0Var.k()) {
                    c0 c0Var = b0Var.f29968b.f30002a;
                    kotlin.jvm.internal.m.c(c0Var);
                    int i4 = c0Var.f29975c;
                    int i10 = c0Var.f29974b;
                    int i11 = i4 - i10;
                    this.f30033c = i11;
                    inflater.setInput(c0Var.f29973a, i10, i11);
                }
                int iInflate = inflater.inflate(c0VarW0.f29973a, c0VarW0.f29975c, iMin);
                int i12 = this.f30033c;
                if (i12 != 0) {
                    int remaining = i12 - inflater.getRemaining();
                    this.f30033c -= remaining;
                    b0Var.skip(remaining);
                }
                if (iInflate > 0) {
                    c0VarW0.f29975c += iInflate;
                    long j10 = iInflate;
                    sink.f30003b += j10;
                    return j10;
                }
                if (c0VarW0.f29974b == c0VarW0.f29975c) {
                    sink.f30002a = c0VarW0.a();
                    d0.a(c0VarW0);
                }
            } catch (DataFormatException e10) {
                throw new IOException(e10);
            }
        }
        return 0L;
    }

    @Override // ph.h0
    public final long y(long j, h sink) throws IOException {
        kotlin.jvm.internal.m.f(sink, "sink");
        do {
            long jK = k(j, sink);
            if (jK > 0) {
                return jK;
            }
            Inflater inflater = this.f30032b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f30031a.k());
        throw new EOFException("source exhausted prematurely");
    }
}
