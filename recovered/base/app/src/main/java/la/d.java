package la;

import cf.th;
import com.google.android.gms.internal.play_billing.f0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends f0 implements ListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f26560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, int i4) {
        super(1);
        int size = gVar.size();
        th.n(i4, size);
        this.f26558b = size;
        this.f26559c = i4;
        this.f26560d = gVar;
    }

    public final Object a(int i4) {
        return this.f26560d.get(i4);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f26559c < this.f26558b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26559c > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f26559c;
        this.f26559c = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26559c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f26559c - 1;
        this.f26559c = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26559c - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
