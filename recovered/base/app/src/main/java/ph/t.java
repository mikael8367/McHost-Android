package ph;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f30037c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f30038d;

    public t(RandomAccessFile randomAccessFile) {
        this.f30038d = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f30037c;
        reentrantLock.lock();
        try {
            if (this.f30035a) {
                reentrantLock.unlock();
                return;
            }
            this.f30035a = true;
            if (this.f30036b != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f30038d.close();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final m k(long j) {
        ReentrantLock reentrantLock = this.f30037c;
        reentrantLock.lock();
        try {
            if (this.f30035a) {
                throw new IllegalStateException("closed");
            }
            this.f30036b++;
            reentrantLock.unlock();
            return new m(this, j);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f30037c;
        reentrantLock.lock();
        try {
            if (this.f30035a) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f30038d.length();
            }
            return length;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
