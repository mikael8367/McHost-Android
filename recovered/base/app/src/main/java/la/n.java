package la;

import cf.th;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ListIterator f26578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f26579c;

    public n(o oVar, ListIterator listIterator) {
        this.f26579c = oVar;
        this.f26578b = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f26578b;
        listIterator.add(obj);
        listIterator.previous();
        this.f26577a = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f26578b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26578b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f26578b;
        if (!listIterator.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f26577a = true;
        return listIterator.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26579c.a(this.f26578b.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f26578b;
        if (!listIterator.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f26577a = true;
        return listIterator.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        th.p("no calls to next() since the last call to remove()", this.f26577a);
        this.f26578b.remove();
        this.f26577a = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        if (!this.f26577a) {
            throw new IllegalStateException();
        }
        this.f26578b.set(obj);
    }
}
