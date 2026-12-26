package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gh extends ih {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ih f17259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ih f17260d;

    public gh(ih ihVar, ih ihVar2) {
        this.f17259c = ihVar;
        this.f17260d = ihVar2;
    }

    @Override // com.google.android.gms.internal.measurement.ih
    public final void a() {
        ih ihVar = this.f17260d;
        try {
            this.f17259c.a();
        } finally {
            ihVar.a();
        }
    }
}
