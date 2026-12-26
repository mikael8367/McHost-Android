package com.google.android.gms.internal.play_billing;

import cf.rc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f18156e = new z(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f18157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18158d;

    public z(Object[] objArr, int i4) {
        this.f18157c = objArr;
        this.f18158d = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.v, com.google.android.gms.internal.play_billing.s
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f18157c;
        int i4 = this.f18158d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int b() {
        return this.f18158d;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final Object[] g() {
        return this.f18157c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        rc.v(i4, this.f18158d);
        Object obj = this.f18157c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18158d;
    }
}
