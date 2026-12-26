package com.google.android.gms.internal.play_billing;

import cf.rc;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f17878c;

    public a0(b0 b0Var) {
        this.f17878c = b0Var;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i4) {
        b0 b0Var = this.f17878c;
        rc.v(i4, b0Var.f17892e);
        Object[] objArr = b0Var.f17891d;
        int i10 = i4 + i4;
        Object obj = objArr[i10];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i10 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17878c.f17892e;
    }
}
