package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v51 extends y51 implements NavigableSet {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n71 f13802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v51(n71 n71Var, NavigableMap navigableMap) {
        super(n71Var, navigableMap);
        Objects.requireNonNull(n71Var);
        this.f13802d = n71Var;
    }

    @Override // com.google.android.gms.internal.ads.y51
    public final /* synthetic */ SortedMap a() {
        return (NavigableMap) ((SortedMap) this.f13116a);
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f13116a)).ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((t51) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new v51(this.f13802d, ((NavigableMap) ((SortedMap) this.f13116a)).descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f13116a)).floorKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.y51, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f13116a)).higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f13116a)).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        r51 r51Var = (r51) iterator();
        if (!r51Var.hasNext()) {
            return null;
        }
        Object next = r51Var.next();
        r51Var.remove();
        return next;
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        Iterator itDescendingIterator = descendingIterator();
        if (!itDescendingIterator.hasNext()) {
            return null;
        }
        Object next = itDescendingIterator.next();
        itDescendingIterator.remove();
        return next;
    }

    @Override // com.google.android.gms.internal.ads.y51, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.y51, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z2) {
        return new v51(this.f13802d, ((NavigableMap) ((SortedMap) this.f13116a)).headMap(obj, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z8) {
        return new v51(this.f13802d, ((NavigableMap) ((SortedMap) this.f13116a)).subMap(obj, z2, obj2, z8));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z2) {
        return new v51(this.f13802d, ((NavigableMap) ((SortedMap) this.f13116a)).tailMap(obj, z2));
    }
}
