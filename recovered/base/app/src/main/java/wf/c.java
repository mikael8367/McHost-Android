package wf;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends kotlin.jvm.internal.b implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f35040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i4) {
        super(eVar, 3);
        this.f35040d = eVar;
        int iA = eVar.a();
        if (i4 < 0 || i4 > iA) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("index: ", i4, iA, ", size: "));
        }
        this.f26122b = i4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f26122b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f26122b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f26122b - 1;
        this.f26122b = i4;
        return this.f35040d.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f26122b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
