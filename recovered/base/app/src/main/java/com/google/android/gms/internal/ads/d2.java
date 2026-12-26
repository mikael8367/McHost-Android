package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f7110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7115f;

    public d2(f2 f2Var, long j, long j10, long j11, long j12, long j13) {
        this.f7110a = f2Var;
        this.f7111b = j;
        this.f7112c = j10;
        this.f7113d = j11;
        this.f7114e = j12;
        this.f7115f = j13;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        d3 d3Var = new d3(j, e2.a(this.f7110a.a(j), 0L, this.f7112c, this.f7113d, this.f7114e, this.f7115f));
        return new b3(d3Var, d3Var);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f7111b;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
