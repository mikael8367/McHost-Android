package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f17376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f17377b;

    public k0(j1 j1Var, Iterator it, Iterator it2) {
        this.f17376a = it;
        this.f17377b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f17376a.hasNext()) {
            return true;
        }
        return this.f17377b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f17376a;
        if (it.hasNext()) {
            return new a6(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f17377b;
        if (it2.hasNext()) {
            return new a6((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
