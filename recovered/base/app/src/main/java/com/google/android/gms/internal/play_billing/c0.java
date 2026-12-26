package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient e0 f17899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient d0 f17900d;

    public c0(e0 e0Var, d0 d0Var) {
        this.f17899c = e0Var;
        this.f17900d = d0Var;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int a(Object[] objArr) {
        return this.f17900d.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f17899c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.play_billing.y, com.google.android.gms.internal.play_billing.s
    public final v e() {
        return this.f17900d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f17900d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17899c.f17980f;
    }
}
