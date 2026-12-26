package hg;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f23457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f23459c;

    public m(n nVar) {
        this.f23459c = nVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.f23457a == null && !this.f23458b) {
            String line = ((BufferedReader) this.f23459c.f23461b).readLine();
            this.f23457a = line;
            if (line == null) {
                this.f23458b = true;
            }
        }
        return this.f23457a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.f23457a;
        this.f23457a = null;
        kotlin.jvm.internal.m.c(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
