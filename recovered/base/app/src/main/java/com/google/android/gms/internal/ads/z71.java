package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z71 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f15589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f15590b;

    public z71(Set set, Set set2) {
        this.f15589a = set;
        this.f15590b = set2;
    }

    public final int a() {
        Set set = this.f15589a;
        int iA = set instanceof z71 ? ((z71) set).a() : set.size();
        Set set2 = this.f15590b;
        return Math.min(iA, set2 instanceof z71 ? ((z71) set2).a() : set2.size());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f15589a.contains(obj) && this.f15590b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f15589a.containsAll(collection) && this.f15590b.containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        int size;
        if (obj != this) {
            if (obj instanceof Set) {
                Set set = (Set) obj;
                boolean z2 = set instanceof z71;
                int iA = z2 ? ((z71) set).a() : set.size();
                if (iA >= 0) {
                    if (z2) {
                        size = 0;
                    } else {
                        size = set.size();
                    }
                    if (a() >= size) {
                        e71 e71Var = new e71(this, this.f15589a, this.f15590b);
                        int i4 = 0;
                        while (e71Var.hasNext()) {
                            try {
                                if (set.contains(e71Var.next())) {
                                    i4++;
                                }
                            } catch (ClassCastException | NullPointerException unused) {
                            }
                        }
                        if (i4 != iA) {
                            if (i4 >= size) {
                                Iterator it = set.iterator();
                                int i10 = 0;
                                while (it.hasNext()) {
                                    it.next();
                                    i10++;
                                    if (i10 > i4) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f15590b, this.f15589a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new e71(this, this.f15589a, this.f15590b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f15589a.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            if (this.f15590b.contains(it.next())) {
                i4++;
            }
        }
        return i4;
    }
}
