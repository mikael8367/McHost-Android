package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j71 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y41 f9313b;

    public j71(List list, y41 y41Var) {
        list.getClass();
        this.f9312a = list;
        this.f9313b = y41Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return this.f9313b.apply(this.f9312a.get(i4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f9312a.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new i71(this, this.f9312a.listIterator(i4), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        return this.f9313b.apply(this.f9312a.remove(i4));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        this.f9312a.subList(i4, i10).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9312a.size();
    }
}
