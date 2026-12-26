package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qu0 extends bp1 implements Queue, Collection {
    public final LinkedList M = new LinkedList();

    @Override // java.util.Queue, java.util.Collection
    public final boolean add(Object obj) {
        lu0 lu0Var = (lu0) obj;
        int i4 = lu0Var.f10319f;
        LinkedList linkedList = this.M;
        if (i4 != 3) {
            linkedList.add(lu0Var);
            return true;
        }
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            lu0 lu0Var2 = (lu0) listIterator.next();
            if (lu0Var2.f10319f == 3) {
                double d10 = lu0Var2.f10318e;
                double d11 = lu0Var.f10318e;
                if (d10 < d11 || (d10 == d11 && lu0Var2.a() > lu0Var.a())) {
                    listIterator.set(lu0Var);
                    lu0Var = lu0Var2;
                }
            }
        }
        linkedList.add(lu0Var);
        return true;
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        return this.M.addAll(collection);
    }

    @Override // java.util.Collection
    public final void clear() {
        this.M.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.M.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.M.containsAll(collection);
    }

    @Override // java.util.Queue
    public final Object element() {
        return this.M.element();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.M.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.M.iterator();
    }

    @Override // java.util.Queue
    public final boolean offer(Object obj) {
        return this.M.offer(obj);
    }

    @Override // java.util.Queue
    public final Object peek() {
        return this.M.peek();
    }

    @Override // java.util.Queue
    public final Object poll() {
        return this.M.poll();
    }

    @Override // java.util.Queue
    public final Object remove() {
        return this.M.remove();
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.M.removeAll(collection);
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.M.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.M.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return this.M.toArray();
    }

    @Override // com.google.android.gms.internal.ads.bp1
    public final /* synthetic */ Object y() {
        return this.M;
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.M.remove(obj);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return this.M.toArray(objArr);
    }
}
