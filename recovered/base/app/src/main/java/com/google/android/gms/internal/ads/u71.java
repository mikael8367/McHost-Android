package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u71 extends b71 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient w71 f13503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient v71 f13504e;

    public u71(w71 w71Var, v71 v71Var) {
        this.f13503d = w71Var;
        this.f13504e = v71Var;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        return this.f13504e.listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f13503d.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.ads.b71, com.google.android.gms.internal.ads.q61
    public final v61 f() {
        return this.f13504e;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int h(Object[] objArr, int i4) {
        return this.f13504e.h(objArr, i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f13504e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13503d.f14132c;
    }
}
