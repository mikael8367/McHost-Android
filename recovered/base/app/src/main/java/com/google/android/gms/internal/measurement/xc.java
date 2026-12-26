package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xc extends ad {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile double f17796e;

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object a() {
        return Double.valueOf(-3.0d);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.f17796e);
    }

    @Override // com.google.android.gms.internal.measurement.ad
    public final /* synthetic */ void e(Object obj) {
        this.f17796e = ((Double) obj).doubleValue();
    }
}
