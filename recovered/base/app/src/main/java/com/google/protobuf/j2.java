package com.google.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j2 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f18503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Internal.MapAdapter f18504b;

    public j2(Internal.MapAdapter mapAdapter, Set set) {
        this.f18504b = mapAdapter;
        this.f18503a = set;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new i2(this.f18504b, this.f18503a.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18503a.size();
    }
}
