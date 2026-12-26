package com.google.android.gms.internal.play_billing;

import cf.rc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f18099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f18101e;

    public u(v vVar, int i4, int i10) {
        this.f18101e = vVar;
        this.f18099c = i4;
        this.f18100d = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int b() {
        return this.f18101e.d() + this.f18099c + this.f18100d;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int d() {
        return this.f18101e.d() + this.f18099c;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final Object[] g() {
        return this.f18101e.g();
    }

    @Override // java.util.List
    public final Object get(int i4) {
        rc.v(i4, this.f18100d);
        return this.f18101e.get(i4 + this.f18099c);
    }

    @Override // com.google.android.gms.internal.play_billing.v, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final v subList(int i4, int i10) {
        rc.x(i4, i10, this.f18100d);
        int i11 = this.f18099c;
        return this.f18101e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18100d;
    }
}
