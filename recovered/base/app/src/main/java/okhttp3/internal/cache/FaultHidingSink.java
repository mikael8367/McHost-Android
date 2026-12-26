package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.m;
import ph.h;
import ph.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class FaultHidingSink extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29082b;

    @Override // ph.o, ph.f0
    public final void Y(long j, h source) throws EOFException {
        m.f(source, "source");
        if (this.f29082b) {
            source.skip(j);
            return;
        }
        try {
            super.Y(j, source);
        } catch (IOException unused) {
            this.f29082b = true;
            throw null;
        }
    }

    @Override // ph.o, ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f29082b) {
            return;
        }
        try {
            super.close();
        } catch (IOException unused) {
            this.f29082b = true;
            throw null;
        }
    }

    @Override // ph.o, ph.f0, java.io.Flushable
    public final void flush() {
        if (this.f29082b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException unused) {
            this.f29082b = true;
            throw null;
        }
    }
}
