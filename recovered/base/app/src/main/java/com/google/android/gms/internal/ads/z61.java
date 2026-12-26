package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z61 extends q61 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient d71 f15579b;

    public z61(d71 d71Var) {
        this.f15579b = d71Var;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        return new y61(this.f15579b);
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f15579b.c(obj);
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int h(Object[] objArr, int i4) {
        w71 w71Var = this.f15579b.f7178d;
        s61 s61VarListIterator = new v71(w71Var.f14131b, 1, w71Var.f14132c).listIterator(0);
        while (s61VarListIterator.hasNext()) {
            i4 = ((q61) s61VarListIterator.next()).h(objArr, i4);
        }
        return i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new y61(this.f15579b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f15579b.f7179e;
    }
}
