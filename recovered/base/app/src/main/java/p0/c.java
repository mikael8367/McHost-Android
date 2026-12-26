package p0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends wf.e implements List, Collection, lg.a {
    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c d(int i4, Object obj);

    public abstract c e(Object obj);

    public c f(Collection collection) {
        f fVarG = g();
        fVarG.addAll(collection);
        return fVarG.e();
    }

    public abstract f g();

    public abstract c h(b bVar);

    public abstract c i(int i4);

    @Override // wf.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract c j(int i4, Object obj);

    @Override // wf.e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // wf.e, java.util.List
    public final List subList(int i4, int i10) {
        return new o0.a(this, i4, i10);
    }
}
