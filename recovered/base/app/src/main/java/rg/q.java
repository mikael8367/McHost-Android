package rg;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f31629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f31630b;

    public q(r rVar) {
        this.f31630b = rVar;
        this.f31629a = rVar.f31631a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31629a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f31630b.f31632b.invoke(this.f31629a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
