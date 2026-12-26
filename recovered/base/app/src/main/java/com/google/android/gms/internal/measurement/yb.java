package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yb implements pa.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ yb f17827b = new yb(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ yb f17828c = new yb(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17829a;

    public /* synthetic */ yb(int i4) {
        this.f17829a = i4;
    }

    @Override // pa.z
    public final /* synthetic */ ListenableFuture apply(Object obj) {
        switch (this.f17829a) {
            case 0:
                com.google.android.gms.common.api.e eVar = (com.google.android.gms.common.api.e) obj;
                throw new xb(eVar.getStatusCode(), eVar.getMessage(), eVar);
            case 1:
                throw null;
            default:
                return pa.m0.d("");
        }
    }
}
