package q9;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends z implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f30398c;

    public f(i iVar, int i4) {
        int size = iVar.size();
        if (i4 < 0 || i4 > size) {
            throw new IndexOutOfBoundsException(a.n(i4, size, "index"));
        }
        this.f30396a = size;
        this.f30397b = i4;
        this.f30398c = iVar;
    }

    public final Object a(int i4) {
        return this.f30398c.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f30397b < this.f30396a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f30397b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f30397b;
        this.f30397b = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f30397b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f30397b - 1;
        this.f30397b = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f30397b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
