package p0;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29545b;

    public a(int i4, int i10) {
        this.f29544a = i4;
        this.f29545b = i10;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f29544a < this.f29545b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29544a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29544a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29544a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
