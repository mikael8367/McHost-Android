package l0;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26442a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f26445d;

    public v1(int i4, int i10, w1 w1Var) {
        this.f26444c = i10;
        this.f26445d = w1Var;
        this.f26443b = i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f26442a) {
            case 0:
                return this.f26443b < this.f26444c;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f26442a) {
            case 0:
                if (!hasNext()) {
                    return null;
                }
                w1 w1Var = (w1) this.f26445d;
                Object[] objArr = w1Var.f26450c;
                int i4 = this.f26443b;
                this.f26443b = i4 + 1;
                return objArr[w1Var.g(i4)];
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f26442a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v1(t1 t1Var, h0 h0Var) {
        this.f26445d = t1Var;
        this.f26443b = t1Var.C;
    }
}
