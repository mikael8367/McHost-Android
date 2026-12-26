package la;

import cf.th;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f26562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f26563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f26564e;

    public f(g gVar, int i4, int i10) {
        this.f26564e = gVar;
        this.f26562c = i4;
        this.f26563d = i10;
    }

    @Override // la.b
    public final Object[] d() {
        return this.f26564e.d();
    }

    @Override // la.b
    public final int e() {
        return this.f26564e.f() + this.f26562c + this.f26563d;
    }

    @Override // la.b
    public final int f() {
        return this.f26564e.f() + this.f26562c;
    }

    @Override // la.b
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        th.k(i4, this.f26563d);
        return this.f26564e.get(i4 + this.f26562c);
    }

    @Override // la.g, la.b, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // la.g, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // la.g, java.util.List
    /* JADX INFO: renamed from: n */
    public final g subList(int i4, int i10) {
        th.o(i4, i10, this.f26563d);
        int i11 = this.f26562c;
        return this.f26564e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26563d;
    }

    @Override // la.g, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i4) {
        return listIterator(i4);
    }
}
