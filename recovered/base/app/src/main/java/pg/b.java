package pg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29944d;

    public b(char c10, char c11, int i4) {
        this.f29941a = i4;
        this.f29942b = c11;
        boolean z2 = false;
        if (i4 <= 0 ? m.g(c10, c11) >= 0 : m.g(c10, c11) <= 0) {
            z2 = true;
        }
        this.f29943c = z2;
        this.f29944d = z2 ? c10 : c11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29943c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f29944d;
        if (i4 != this.f29942b) {
            this.f29944d = this.f29941a + i4;
        } else {
            if (!this.f29943c) {
                throw new NoSuchElementException();
            }
            this.f29943c = false;
        }
        return Character.valueOf((char) i4);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
