package com.google.android.gms.internal.ads;

import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends m1 implements Choreographer.FrameCallback {
    @Override // com.google.android.gms.internal.ads.m1
    public final void a() {
        long refreshRate;
        this.f10426b.registerDisplayListener(this, zr0.p());
        Choreographer choreographer = this.f10425a;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallback(this);
        Display display = this.f10426b.getDisplay(0);
        if (display != null) {
            refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
        } else {
            yv0.A("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        this.f10428d = refreshRate;
    }

    @Override // com.google.android.gms.internal.ads.m1
    public final void b() {
        this.f10426b.unregisterDisplayListener(this);
        this.f10425a.removeFrameCallback(this);
        this.f10427c = -9223372036854775807L;
        this.f10428d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f10427c = j;
        Choreographer choreographer = this.f10425a;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        long refreshRate;
        if (i4 == 0) {
            Choreographer choreographer = this.f10425a;
            choreographer.removeFrameCallback(this);
            choreographer.postFrameCallback(this);
            Display display = this.f10426b.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                yv0.A("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            this.f10428d = refreshRate;
        }
    }
}
