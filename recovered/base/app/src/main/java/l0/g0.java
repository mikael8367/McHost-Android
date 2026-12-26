package l0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f26277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26280d;

    public g0(t1 t1Var, int i4, int i10) {
        this.f26277a = t1Var;
        this.f26278b = i10;
        this.f26279c = i4;
        this.f26280d = t1Var.C;
        if (t1Var.f26433f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26279c < this.f26278b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        t1 t1Var = this.f26277a;
        int i4 = t1Var.C;
        int i10 = this.f26280d;
        if (i4 != i10) {
            throw new ConcurrentModificationException();
        }
        int i11 = this.f26279c;
        this.f26279c = p.m(t1Var.f26428a, i11) + i11;
        return new u1(t1Var, i11, i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
