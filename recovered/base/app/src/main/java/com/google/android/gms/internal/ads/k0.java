package com.google.android.gms.internal.ads;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Spatializer$OnSpatializerStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f9585a;

    public k0(com.google.android.gms.common.api.internal.z zVar, Runnable runnable) {
        this.f9585a = runnable;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z2) {
        this.f9585a.run();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z2) {
        this.f9585a.run();
    }
}
