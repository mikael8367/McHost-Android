package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s71 extends v61 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t71 f12703c;

    public s71(t71 t71Var) {
        this.f12703c = t71Var;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i4) {
        t71 t71Var = this.f12703c;
        iz.U(i4, t71Var.f13154f);
        Object[] objArr = t71Var.f13153e;
        int i10 = i4 + i4;
        Object obj = objArr[i10];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i10 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12703c.f13154f;
    }
}
