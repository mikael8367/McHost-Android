package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zc extends ad {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f17862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17863f;

    public zc(String str, v8.j jVar, String str2) {
        super(str, jVar);
        this.f17863f = str2;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object a() {
        return this.f17863f;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object c(Object obj) {
        return (String) obj;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object d() {
        return this.f17862e;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ void e(Object obj) {
        this.f17862e = (String) obj;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* bridge */ /* synthetic */ Object b(String str) {
        return str;
    }
}
