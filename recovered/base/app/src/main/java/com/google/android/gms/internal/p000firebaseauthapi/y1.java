package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f16965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f16966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f16967e;

    public y1(h0 h0Var, int i4, int i10) {
        this.f16967e = h0Var;
        this.f16965c = i4;
        this.f16966d = i10;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final int a() {
        return this.f16967e.d() + this.f16965c + this.f16966d;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final int d() {
        return this.f16967e.d() + this.f16965c;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b0
    public final Object[] e() {
        return this.f16967e.e();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h0, java.util.List
    /* JADX INFO: renamed from: f */
    public final h0 subList(int i4, int i10) {
        b8.G(i4, i10, this.f16966d);
        int i11 = this.f16965c;
        return (h0) this.f16967e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        b8.F(i4, this.f16966d);
        return this.f16967e.get(i4 + this.f16965c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16966d;
    }
}
