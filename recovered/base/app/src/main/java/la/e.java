package la;

import cf.th;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient g f26561c;

    public e(g gVar) {
        this.f26561c = gVar;
    }

    @Override // la.g, la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26561c.contains(obj);
    }

    @Override // la.b
    public final boolean g() {
        return this.f26561c.g();
    }

    @Override // java.util.List
    public final Object get(int i4) {
        g gVar = this.f26561c;
        th.k(i4, gVar.size());
        return gVar.get((gVar.size() - 1) - i4);
    }

    @Override // la.g, java.util.List
    public final int indexOf(Object obj) {
        g gVar = this.f26561c;
        int iLastIndexOf = gVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (gVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // la.g, la.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // la.g, java.util.List
    public final int lastIndexOf(Object obj) {
        g gVar = this.f26561c;
        int iIndexOf = gVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (gVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // la.g, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // la.g
    public final g m() {
        return this.f26561c;
    }

    @Override // la.g, java.util.List
    /* JADX INFO: renamed from: n */
    public final g subList(int i4, int i10) {
        g gVar = this.f26561c;
        th.o(i4, i10, gVar.size());
        return gVar.subList(gVar.size() - i10, gVar.size() - i4).m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26561c.size();
    }

    @Override // la.g, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i4) {
        return listIterator(i4);
    }
}
