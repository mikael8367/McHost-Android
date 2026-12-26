package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class b implements Iterator, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26123c;

    public /* synthetic */ b(Object obj, int i4) {
        this.f26121a = i4;
        this.f26123c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f26121a) {
            case 0:
                return this.f26122b < ((Object[]) this.f26123c).length;
            case 1:
                return this.f26122b < ((n0.b) this.f26123c).f28273a;
            case 2:
                return this.f26122b < ((q.v) this.f26123c).g();
            default:
                return this.f26122b < ((wf.e) this.f26123c).a();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f26121a) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f26123c;
                    int i4 = this.f26122b;
                    this.f26122b = i4 + 1;
                    return objArr[i4];
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.f26122b--;
                    throw new NoSuchElementException(e10.getMessage());
                }
            case 1:
                Object[] objArr2 = ((n0.b) this.f26123c).f28274b;
                int i10 = this.f26122b;
                this.f26122b = i10 + 1;
                Object obj = objArr2[i10];
                m.d(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                return obj;
            case 2:
                q.v vVar = (q.v) this.f26123c;
                int i11 = this.f26122b;
                this.f26122b = i11 + 1;
                return vVar.h(i11);
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                wf.e eVar = (wf.e) this.f26123c;
                int i12 = this.f26122b;
                this.f26122b = i12 + 1;
                return eVar.get(i12);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f26121a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(Object[] array) {
        this.f26121a = 0;
        m.f(array, "array");
        this.f26123c = array;
    }
}
