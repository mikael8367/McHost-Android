package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u61 extends v61 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f13496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f13497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v61 f13498e;

    public u61(v61 v61Var, int i4, int i10) {
        this.f13498e = v61Var;
        this.f13496c = i4;
        this.f13497d = i10;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final Object[] b() {
        return this.f13498e.b();
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int d() {
        return this.f13498e.d() + this.f13496c;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int e() {
        return this.f13498e.d() + this.f13496c + this.f13497d;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        iz.U(i4, this.f13497d);
        return this.f13498e.get(i4 + this.f13496c);
    }

    @Override // com.google.android.gms.internal.ads.v61, java.util.List
    /* JADX INFO: renamed from: i */
    public final v61 subList(int i4, int i10) {
        iz.X(i4, i10, this.f13497d);
        int i11 = this.f13496c;
        return this.f13498e.subList(i4 + i11, i10 + i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13497d;
    }
}
