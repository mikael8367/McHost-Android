package ph;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f30019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30021c;

    public m(t tVar, long j) {
        this.f30019a = tVar;
        this.f30020b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        t tVar = this.f30019a;
        if (this.f30021c) {
            return;
        }
        this.f30021c = true;
        ReentrantLock reentrantLock = tVar.f30037c;
        reentrantLock.lock();
        try {
            int i4 = tVar.f30036b - 1;
            tVar.f30036b = i4;
            if (i4 == 0 && tVar.f30035a) {
                reentrantLock.unlock();
                synchronized (tVar) {
                    tVar.f30038d.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ph.h0
    public final j0 d() {
        return j0.f30004d;
    }

    @Override // ph.h0
    public final long y(long j, h sink) {
        long j10;
        long j11;
        int i4;
        kotlin.jvm.internal.m.f(sink, "sink");
        if (this.f30021c) {
            throw new IllegalStateException("closed");
        }
        t tVar = this.f30019a;
        long j12 = this.f30020b;
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
        }
        long j13 = j + j12;
        long j14 = j12;
        while (true) {
            if (j14 < j13) {
                c0 c0VarW0 = sink.w0(1);
                byte[] array = c0VarW0.f29973a;
                int i10 = c0VarW0.f29975c;
                j10 = -1;
                int iMin = (int) Math.min(j13 - j14, 8192 - i10);
                synchronized (tVar) {
                    kotlin.jvm.internal.m.f(array, "array");
                    tVar.f30038d.seek(j14);
                    i4 = 0;
                    while (true) {
                        if (i4 < iMin) {
                            int i11 = tVar.f30038d.read(array, i10, iMin - i4);
                            if (i11 != -1) {
                                i4 += i11;
                            } else if (i4 == 0) {
                                i4 = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i4 == -1) {
                    if (c0VarW0.f29974b == c0VarW0.f29975c) {
                        sink.f30002a = c0VarW0.a();
                        d0.a(c0VarW0);
                    }
                    if (j12 == j14) {
                        j11 = -1;
                        break;
                    }
                } else {
                    c0VarW0.f29975c += i4;
                    long j15 = i4;
                    j14 += j15;
                    sink.f30003b += j15;
                }
            } else {
                j10 = -1;
            }
            j11 = j14 - j12;
            break;
        }
        if (j11 != j10) {
            this.f30020b += j11;
        }
        return j11;
    }
}
