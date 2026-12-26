package r4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31394a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31396c;

    public w(x xVar) {
        this.f31396c = xVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31394a + 1 < this.f31396c.E.g();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f31395b = true;
        q.v vVar = this.f31396c.E;
        int i4 = this.f31394a + 1;
        this.f31394a = i4;
        Object objH = vVar.h(i4);
        kotlin.jvm.internal.m.e(objH, "nodes.valueAt(++index)");
        return (v) objH;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f31395b) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        q.v vVar = this.f31396c.E;
        ((v) vVar.h(this.f31394a)).f31389b = null;
        int i4 = this.f31394a;
        Object[] objArr = vVar.f30122c;
        Object obj = objArr[i4];
        Object obj2 = q.k.f30079b;
        if (obj != obj2) {
            objArr[i4] = obj2;
            vVar.f30120a = true;
        }
        this.f31394a = i4 - 1;
        this.f31395b = false;
    }
}
