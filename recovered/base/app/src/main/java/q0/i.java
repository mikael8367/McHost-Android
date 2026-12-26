package q0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, lg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30148b;

    public /* synthetic */ i(Object obj, int i4) {
        this.f30147a = i4;
        this.f30148b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f30147a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        switch (this.f30147a) {
            case 1:
                kotlin.jvm.internal.m.f(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f30147a) {
            case 0:
                ((e) this.f30148b).clear();
                break;
            default:
                ((xf.e) this.f30148b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f30147a) {
            case 0:
                return ((e) this.f30148b).containsValue(obj);
            default:
                return ((xf.e) this.f30148b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f30147a) {
            case 1:
                return ((xf.e) this.f30148b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f30147a) {
            case 0:
                e eVar = (e) this.f30148b;
                n[] nVarArr = new n[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    nVarArr[i4] = new o(2);
                }
                return new h(eVar, nVarArr);
            default:
                xf.e eVar2 = (xf.e) this.f30148b;
                eVar2.getClass();
                return new xf.c(eVar2, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f30147a) {
            case 1:
                xf.e eVar = (xf.e) this.f30148b;
                eVar.d();
                int iJ = eVar.j(obj);
                if (iJ < 0) {
                    return false;
                }
                eVar.m(iJ);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        switch (this.f30147a) {
            case 1:
                kotlin.jvm.internal.m.f(elements, "elements");
                ((xf.e) this.f30148b).d();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        switch (this.f30147a) {
            case 1:
                kotlin.jvm.internal.m.f(elements, "elements");
                ((xf.e) this.f30148b).d();
                break;
        }
        return super.retainAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f30147a) {
            case 0:
                e eVar = (e) this.f30148b;
                eVar.getClass();
                return eVar.f30141f;
            default:
                return ((xf.e) this.f30148b).E;
        }
    }
}
