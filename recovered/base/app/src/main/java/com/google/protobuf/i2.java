package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f18489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Internal.MapAdapter f18490b;

    public i2(Internal.MapAdapter mapAdapter, Iterator it) {
        this.f18490b = mapAdapter;
        this.f18489a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18489a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return new h2(this.f18490b, (Map.Entry) this.f18489a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f18489a.remove();
    }
}
