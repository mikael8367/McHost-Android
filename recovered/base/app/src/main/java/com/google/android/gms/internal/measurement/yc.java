package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yc extends ad {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f17830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17831f;

    public yc(String str, v8.j jVar, long j) {
        super(str, jVar);
        this.f17831f = j;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object a() {
        return Long.valueOf(this.f17831f);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object c(Object obj) {
        return (Long) obj;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object d() {
        return Long.valueOf(this.f17830e);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ void e(Object obj) {
        this.f17830e = ((Long) obj).longValue();
    }
}
