package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class a61 extends AbstractCollection implements List {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Collection f6146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a61 f6147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Collection f6148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n71 f6149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n71 f6150f;

    public a61(n71 n71Var, Object obj, List list, a61 a61Var) {
        this.f6150f = n71Var;
        this.f6149e = n71Var;
        this.f6145a = obj;
        this.f6146b = list;
        this.f6147c = a61Var;
        this.f6148d = a61Var == null ? null : a61Var.f6146b;
    }

    public final void a() {
        a61 a61Var = this.f6147c;
        if (a61Var != null) {
            a61Var.a();
            if (a61Var.f6146b != this.f6148d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f6146b.isEmpty()) {
            Collection collection = (Collection) this.f6149e.f10797d.get(this.f6145a);
            if (collection != null) {
                this.f6146b = collection;
            }
        }
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        a();
        boolean zIsEmpty = this.f6146b.isEmpty();
        ((List) this.f6146b).add(i4, obj);
        this.f6150f.f10798e++;
        if (zIsEmpty) {
            b();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f6146b).addAll(i4, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        this.f6150f.f10798e += this.f6146b.size() - size;
        if (size != 0) {
            return zAddAll;
        }
        b();
        return true;
    }

    public final void b() {
        a61 a61Var = this.f6147c;
        if (a61Var != null) {
            a61Var.b();
        } else {
            this.f6149e.f10797d.put(this.f6145a, this.f6146b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f6146b.clear();
        this.f6149e.f10798e -= size;
        zzb();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        a();
        return this.f6146b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        a();
        return this.f6146b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        a();
        return this.f6146b.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a();
        return ((List) this.f6146b).get(i4);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        a();
        return this.f6146b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        return ((List) this.f6146b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        a();
        return new r51(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        return ((List) this.f6146b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        a();
        return new z51(this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        a();
        Object objRemove = ((List) this.f6146b).remove(i4);
        this.f6150f.f10798e--;
        zzb();
        return objRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f6146b.removeAll(collection);
        if (zRemoveAll) {
            this.f6149e.f10798e += this.f6146b.size() - size;
            zzb();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f6146b.retainAll(collection);
        if (zRetainAll) {
            this.f6149e.f10798e += this.f6146b.size() - size;
            zzb();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        a();
        return ((List) this.f6146b).set(i4, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        a();
        return this.f6146b.size();
    }

    @Override // java.util.List
    public final List subList(int i4, int i10) {
        a();
        List listSubList = ((List) this.f6146b).subList(i4, i10);
        a61 a61Var = this.f6147c;
        if (a61Var == null) {
            a61Var = this;
        }
        n71 n71Var = this.f6150f;
        n71Var.getClass();
        boolean z2 = listSubList instanceof RandomAccess;
        Object obj = this.f6145a;
        return z2 ? new w51(n71Var, obj, listSubList, a61Var) : new a61(n71Var, obj, listSubList, a61Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        a();
        return this.f6146b.toString();
    }

    public final void zzb() {
        a61 a61Var = this.f6147c;
        if (a61Var != null) {
            a61Var.zzb();
        } else if (this.f6146b.isEmpty()) {
            this.f6149e.f10797d.remove(this.f6145a);
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        a();
        return new z51(this, i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        boolean zRemove = this.f6146b.remove(obj);
        if (zRemove) {
            this.f6149e.f10798e--;
            zzb();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        boolean zIsEmpty = this.f6146b.isEmpty();
        boolean zAdd = this.f6146b.add(obj);
        if (zAdd) {
            this.f6149e.f10798e++;
            if (zIsEmpty) {
                b();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f6146b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        this.f6149e.f10798e += this.f6146b.size() - size;
        if (size != 0) {
            return zAddAll;
        }
        b();
        return true;
    }
}
