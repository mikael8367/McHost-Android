package q0;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f30157a = m.f30152e.f30156d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30159c;

    public final void a(Object[] objArr, int i4, int i10) {
        this.f30157a = objArr;
        this.f30158b = i4;
        this.f30159c = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30159c < this.f30158b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
