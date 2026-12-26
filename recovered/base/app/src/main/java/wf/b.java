package wf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f35036b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i4 = this.f35035a;
        if (i4 == 0) {
            this.f35035a = 3;
            a();
            return this.f35035a == 1;
        }
        if (i4 == 1) {
            return true;
        }
        if (i4 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i4 = this.f35035a;
        if (i4 == 1) {
            this.f35035a = 0;
            return this.f35036b;
        }
        if (i4 != 2) {
            this.f35035a = 3;
            a();
            if (this.f35035a == 1) {
                this.f35035a = 0;
                return this.f35036b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
