package n0;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ListIterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28280b;

    public e(int i4, List list) {
        this.f28279a = list;
        this.f28280b = i4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f28279a.add(this.f28280b, obj);
        this.f28280b++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f28280b < this.f28279a.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f28280b > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i4 = this.f28280b;
        this.f28280b = i4 + 1;
        return this.f28279a.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f28280b;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i4 = this.f28280b - 1;
        this.f28280b = i4;
        return this.f28279a.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f28280b - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i4 = this.f28280b - 1;
        this.f28280b = i4;
        this.f28279a.remove(i4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f28279a.set(this.f28280b, obj);
    }
}
