package q9;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends k implements NavigableSet, y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Comparator f30428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient o f30429e;

    public o(Comparator comparator) {
        this.f30428d = comparator;
    }

    public static v k(Comparator comparator) {
        if (r.f30435b.equals(comparator)) {
            return v.C;
        }
        f fVar = i.f30407b;
        return new v(t.f30439e, comparator);
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f30428d;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        v vVar = (v) this;
        return vVar.n(0, vVar.l(obj, false));
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final o descendingSet() {
        o oVarK = this.f30429e;
        if (oVarK == null) {
            v vVar = (v) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(vVar.f30428d);
            oVarK = vVar.isEmpty() ? k(comparatorReverseOrder) : new v(vVar.f30447f.g(), comparatorReverseOrder);
            this.f30429e = oVarK;
            oVarK.f30429e = this;
        }
        return oVarK;
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final v subSet(Object obj, boolean z2, Object obj2, boolean z8) {
        obj.getClass();
        obj2.getClass();
        if (this.f30428d.compare(obj, obj2) > 0) {
            throw new IllegalArgumentException();
        }
        v vVar = (v) this;
        v vVarN = vVar.n(vVar.m(obj, z2), vVar.f30447f.size());
        return vVarN.n(0, vVarN.l(obj2, z8));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        v vVar = (v) this;
        return vVar.n(vVar.m(obj, true), vVar.f30447f.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z2) {
        obj.getClass();
        v vVar = (v) this;
        return vVar.n(0, vVar.l(obj, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z2) {
        obj.getClass();
        v vVar = (v) this;
        return vVar.n(vVar.m(obj, z2), vVar.f30447f.size());
    }
}
