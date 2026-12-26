package la;

import cf.th;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends i implements NavigableSet, b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f26572f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Comparator f26573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient k f26574e;

    public k(Comparator comparator) {
        this.f26573d = comparator;
    }

    public static z l(Comparator comparator) {
        return q.f26581a.equals(comparator) ? z.D : new z(s.f26582e, comparator);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f26573d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        k kVarL = this.f26574e;
        if (kVarL == null) {
            z zVar = (z) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(zVar.f26573d);
            kVarL = zVar.isEmpty() ? l(comparatorReverseOrder) : new z(zVar.C.m(), comparatorReverseOrder);
            this.f26574e = kVarL;
            kVarL.f26574e = this;
        }
        return kVarL;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z2) {
        obj.getClass();
        z zVar = (z) this;
        return zVar.n(0, zVar.o(obj, z2));
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final z subSet(Object obj, boolean z2, Object obj2, boolean z8) {
        obj.getClass();
        obj2.getClass();
        th.i(this.f26573d.compare(obj, obj2) <= 0);
        z zVar = (z) this;
        z zVarN = zVar.n(zVar.p(obj, z2), zVar.C.size());
        return zVarN.n(0, zVarN.o(obj2, z8));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z2) {
        obj.getClass();
        z zVar = (z) this;
        return zVar.n(zVar.p(obj, z2), zVar.C.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        z zVar = (z) this;
        return zVar.n(0, zVar.o(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        z zVar = (z) this;
        return zVar.n(zVar.p(obj, true), zVar.C.size());
    }
}
