package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b81 extends a81 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f6172a).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f6172a.iterator();
        it.getClass();
        b51 b51Var = this.f6173b;
        b51Var.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (b51Var.zza(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new b81(((SortedSet) this.f6172a).headSet(obj), this.f6173b);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f6172a;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f6173b.zza(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new b81(((SortedSet) this.f6172a).subSet(obj, obj2), this.f6173b);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new b81(((SortedSet) this.f6172a).tailSet(obj), this.f6173b);
    }
}
