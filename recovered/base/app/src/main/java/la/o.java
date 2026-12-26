package la;

import cf.th;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class o extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26580a;

    public o(List list) {
        list.getClass();
        this.f26580a = list;
    }

    public final int a(int i4) {
        int size = this.f26580a.size();
        th.n(i4, size);
        return size - i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        this.f26580a.add(a(i4), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f26580a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        List list = this.f26580a;
        int size = list.size();
        th.k(i4, size);
        return list.get((size - 1) - i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new n(this, this.f26580a.listIterator(a(i4)));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        List list = this.f26580a;
        int size = list.size();
        th.k(i4, size);
        return list.remove((size - 1) - i4);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        subList(i4, i10).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        List list = this.f26580a;
        int size = list.size();
        th.k(i4, size);
        return list.set((size - 1) - i4, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26580a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i10) {
        List list = this.f26580a;
        th.o(i4, i10, list.size());
        return we.c.m(list.subList(a(i10), a(i4)));
    }
}
