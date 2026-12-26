package ph;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29972c;

    public /* synthetic */ c(int i4, Object obj, Object obj2) {
        this.f29970a = i4;
        this.f29971b = obj;
        this.f29972c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e A[LOOP:1: B:12:0x0065->B:25:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0 A[SYNTHETIC] */
    @Override // ph.f0
    public final void Y(long j, h source) throws IOException {
        g0 g0Var;
        switch (this.f29970a) {
            case 0:
                kotlin.jvm.internal.m.f(source, "source");
                b.e(source.f30003b, 0L, j);
                long j10 = j;
                while (true) {
                    long j11 = 0;
                    if (j10 <= 0) {
                        return;
                    }
                    c0 c0Var = source.f30002a;
                    kotlin.jvm.internal.m.c(c0Var);
                    try {
                        try {
                            while (j11 < 65536) {
                                j11 += (long) (c0Var.f29975c - c0Var.f29974b);
                                if (j11 >= j10) {
                                    j11 = j10;
                                    g0Var = (g0) this.f29971b;
                                    c cVar = (c) this.f29972c;
                                    g0Var.i();
                                    cVar.Y(j11, source);
                                    if (!g0Var.j()) {
                                        throw g0Var.l(null);
                                    }
                                    j10 -= j11;
                                } else {
                                    c0Var = c0Var.f29978f;
                                    kotlin.jvm.internal.m.c(c0Var);
                                }
                            }
                            cVar.Y(j11, source);
                            if (!g0Var.j()) {
                                throw g0Var.l(null);
                            }
                            j10 -= j11;
                        } catch (IOException e10) {
                            if (!g0Var.j()) {
                                throw e10;
                            }
                            throw g0Var.l(e10);
                        }
                    } catch (Throwable th2) {
                        g0Var.j();
                        throw th2;
                    }
                    g0Var = (g0) this.f29971b;
                    c cVar2 = (c) this.f29972c;
                    g0Var.i();
                }
                break;
            default:
                kotlin.jvm.internal.m.f(source, "source");
                b.e(source.f30003b, 0L, j);
                while (j > 0) {
                    ((j0) this.f29972c).f();
                    c0 c0Var2 = source.f30002a;
                    kotlin.jvm.internal.m.c(c0Var2);
                    int iMin = (int) Math.min(j, c0Var2.f29975c - c0Var2.f29974b);
                    ((OutputStream) this.f29971b).write(c0Var2.f29973a, c0Var2.f29974b, iMin);
                    int i4 = c0Var2.f29974b + iMin;
                    c0Var2.f29974b = i4;
                    long j12 = iMin;
                    j -= j12;
                    source.f30003b -= j12;
                    if (i4 == c0Var2.f29975c) {
                        source.f30002a = c0Var2.a();
                        d0.a(c0Var2);
                    }
                }
                return;
        }
    }

    @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f29970a) {
            case 0:
                g0 g0Var = (g0) this.f29971b;
                c cVar = (c) this.f29972c;
                g0Var.i();
                try {
                    try {
                        cVar.close();
                        if (g0Var.j()) {
                            throw g0Var.l(null);
                        }
                        return;
                    } catch (IOException e10) {
                        if (!g0Var.j()) {
                            throw e10;
                        }
                        throw g0Var.l(e10);
                    }
                } catch (Throwable th2) {
                    g0Var.j();
                    throw th2;
                }
            default:
                ((OutputStream) this.f29971b).close();
                return;
        }
    }

    @Override // ph.f0
    public final j0 d() {
        switch (this.f29970a) {
            case 0:
                return (g0) this.f29971b;
            default:
                return (j0) this.f29972c;
        }
    }

    @Override // ph.f0, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f29970a) {
            case 0:
                g0 g0Var = (g0) this.f29971b;
                c cVar = (c) this.f29972c;
                g0Var.i();
                try {
                    try {
                        cVar.flush();
                        if (g0Var.j()) {
                            throw g0Var.l(null);
                        }
                        return;
                    } catch (IOException e10) {
                        if (!g0Var.j()) {
                            throw e10;
                        }
                        throw g0Var.l(e10);
                    }
                } catch (Throwable th2) {
                    g0Var.j();
                    throw th2;
                }
            default:
                ((OutputStream) this.f29971b).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f29970a) {
            case 0:
                return "AsyncTimeout.sink(" + ((c) this.f29972c) + ')';
            default:
                return "sink(" + ((OutputStream) this.f29971b) + ')';
        }
    }
}
