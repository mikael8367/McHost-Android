package rg;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31619a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31620b;

    public n(String str) {
        this.f31620b = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31619a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f31619a) {
            throw new NoSuchElementException();
        }
        this.f31619a = false;
        return this.f31620b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
