package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f16002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f16003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f16004e;

    public l0(m0 m0Var, int i4, int i10) {
        this.f16004e = m0Var;
        this.f16002c = i4;
        this.f16003d = i10;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int b() {
        return this.f16004e.d() + this.f16002c + this.f16003d;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int d() {
        return this.f16004e.d() + this.f16002c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final Object[] e() {
        return this.f16004e.e();
    }

    @Override // com.google.android.gms.internal.consent_sdk.m0, java.util.List
    /* JADX INFO: renamed from: f */
    public final m0 subList(int i4, int i10) {
        h0.e(i4, i10, this.f16003d);
        int i11 = this.f16002c;
        return this.f16004e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.List
    public final Object get(int i4) {
        h0.b(i4, this.f16003d);
        return this.f16004e.get(i4 + this.f16002c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16003d;
    }
}
