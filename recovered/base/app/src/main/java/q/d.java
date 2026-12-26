package q;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Collection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f30064a;

    public d(e eVar) {
        this.f30064a = eVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f30064a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f30064a.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f30064a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new a(this.f30064a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        e eVar = this.f30064a;
        int iA = eVar.a(obj);
        if (iA < 0) {
            return false;
        }
        eVar.h(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        e eVar = this.f30064a;
        int i4 = eVar.f30119c;
        int i10 = 0;
        boolean z2 = false;
        while (i10 < i4) {
            if (collection.contains(eVar.j(i10))) {
                eVar.h(i10);
                i10--;
                i4--;
                z2 = true;
            }
            i10++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        e eVar = this.f30064a;
        int i4 = eVar.f30119c;
        int i10 = 0;
        boolean z2 = false;
        while (i10 < i4) {
            if (!collection.contains(eVar.j(i10))) {
                eVar.h(i10);
                i10--;
                i4--;
                z2 = true;
            }
            i10++;
        }
        return z2;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f30064a.f30119c;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        e eVar = this.f30064a;
        int i4 = eVar.f30119c;
        Object[] objArr = new Object[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            objArr[i10] = eVar.j(i10);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        e eVar = this.f30064a;
        int i4 = eVar.f30119c;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        }
        for (int i10 = 0; i10 < i4; i10++) {
            objArr[i10] = eVar.j(i10);
        }
        if (objArr.length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
