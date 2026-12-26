package p9;

import com.google.android.gms.internal.play_billing.f0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f0 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f29812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, int i4) {
        super(2);
        int size = eVar.size();
        if (i4 < 0 || i4 > size) {
            throw new IndexOutOfBoundsException(a.a.q(i4, size, "index"));
        }
        this.f29810b = size;
        this.f29811c = i4;
        this.f29812d = eVar;
    }

    public final Object a(int i4) {
        return this.f29812d.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f29811c < this.f29810b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f29811c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f29811c;
        this.f29811c = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f29811c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f29811c - 1;
        this.f29811c = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f29811c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
