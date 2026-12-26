package w3;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f34533a;

    public a1(FileOutputStream fileOutputStream) {
        this.f34533a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.f34533a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i4) throws IOException {
        this.f34533a.write(i4);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] b10) throws IOException {
        kotlin.jvm.internal.m.f(b10, "b");
        this.f34533a.write(b10);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bytes, int i4, int i10) throws IOException {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        this.f34533a.write(bytes, i4, i10);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
