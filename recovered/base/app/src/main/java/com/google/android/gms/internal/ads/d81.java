package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d81 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f7182a;

    public d81(Iterator it) {
        it.getClass();
        this.f7182a = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7182a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f7182a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f7182a.remove();
    }
}
