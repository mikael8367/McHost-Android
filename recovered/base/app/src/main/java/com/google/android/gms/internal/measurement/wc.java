package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wc extends ad {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f17755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17756f;

    public wc(String str, v8.j jVar, boolean z2) {
        super(str, jVar);
        this.f17756f = z2;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object a() {
        return Boolean.valueOf(this.f17756f);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object c(Object obj) {
        return (Boolean) obj;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object d() {
        return Boolean.valueOf(this.f17755e);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ void e(Object obj) {
        this.f17755e = ((Boolean) obj).booleanValue();
    }
}
