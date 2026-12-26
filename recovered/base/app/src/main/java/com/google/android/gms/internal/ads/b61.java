package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b61 extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6485b;

    public /* synthetic */ b61(int i4, Serializable serializable) {
        this.f6484a = i4;
        this.f6485b = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f6484a) {
            case 0:
                ((n71) this.f6485b).e();
                break;
            case 1:
                ((j61) this.f6485b).clear();
                break;
            default:
                ((s51) this.f6485b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f6484a) {
            case 0:
                return ((n71) this.f6485b).c(obj);
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((s51) this.f6485b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f6484a) {
            case 2:
                return ((s51) this.f6485b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6484a) {
            case 0:
                n71 n71Var = (n71) this.f6485b;
                n71Var.getClass();
                return new p51(n71Var);
            case 1:
                j61 j61Var = (j61) this.f6485b;
                Map mapF = j61Var.f();
                return mapF != null ? mapF.values().iterator() : new g61(j61Var, 2);
            default:
                return new m71(((s51) this.f6485b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f6484a) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    s51 s51Var = (s51) this.f6485b;
                    for (Map.Entry entry : s51Var.entrySet()) {
                        if (Objects.equals(obj, entry.getValue())) {
                            s51Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f6484a) {
            case 2:
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    s51 s51Var = (s51) this.f6485b;
                    for (Map.Entry entry : s51Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return s51Var.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f6484a) {
            case 2:
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    s51 s51Var = (s51) this.f6485b;
                    for (Map.Entry entry : s51Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return s51Var.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f6484a) {
            case 0:
                return ((n71) this.f6485b).f10798e;
            case 1:
                return ((j61) this.f6485b).size();
            default:
                return ((s51) this.f6485b).f12664c.size();
        }
    }

    public b61(s51 s51Var) {
        this.f6484a = 2;
        this.f6485b = s51Var;
    }
}
