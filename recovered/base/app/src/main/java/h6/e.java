package h6;

import java.io.EOFException;
import java.io.IOException;
import ph.f0;
import ph.h;
import ph.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0.d f23122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23123c;

    public e(f0 f0Var, b0.d dVar) {
        super(f0Var);
        this.f23122b = dVar;
    }

    @Override // ph.o, ph.f0
    public final void Y(long j, h hVar) throws EOFException {
        if (this.f23123c) {
            hVar.skip(j);
            return;
        }
        try {
            super.Y(j, hVar);
        } catch (IOException e10) {
            this.f23123c = true;
            this.f23122b.invoke(e10);
        }
    }

    @Override // ph.o, ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f23123c = true;
            this.f23122b.invoke(e10);
        }
    }

    @Override // ph.o, ph.f0, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f23123c = true;
            this.f23122b.invoke(e10);
        }
    }
}
