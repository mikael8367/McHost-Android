package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p51 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f11527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Collection f11528b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f11529c = g71.f8209a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n71 f11530d;

    public p51(n71 n71Var) {
        this.f11530d = n71Var;
        this.f11527a = n71Var.f10797d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11527a.hasNext() || this.f11529c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f11529c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f11527a.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f11528b = collection;
            this.f11529c = collection.iterator();
        }
        return this.f11529c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11529c.remove();
        Collection collection = this.f11528b;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f11527a.remove();
        }
        this.f11530d.f10798e--;
    }
}
