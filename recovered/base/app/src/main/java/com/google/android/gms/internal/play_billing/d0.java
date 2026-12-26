package com.google.android.gms.internal.play_billing;

import cf.rc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f17965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f17966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f17967e;

    public d0(Object[] objArr, int i4, int i10) {
        this.f17965c = objArr;
        this.f17966d = i4;
        this.f17967e = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        rc.v(i4, this.f17967e);
        Object obj = this.f17965c[i4 + i4 + this.f17966d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17967e;
    }
}
