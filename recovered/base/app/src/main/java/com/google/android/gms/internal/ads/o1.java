package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends m1 implements Choreographer$VsyncCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f11092e;

    public /* synthetic */ o1(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.f11092e = zr0.p();
    }

    @Override // com.google.android.gms.internal.ads.m1
    public final void a() {
        this.f10426b.registerDisplayListener(this, zr0.p());
        Choreographer choreographer = this.f10425a;
        choreographer.removeVsyncCallback(this);
        choreographer.postVsyncCallback(this);
    }

    @Override // com.google.android.gms.internal.ads.m1
    public final void b() {
        this.f10426b.unregisterDisplayListener(this);
        this.f11092e.removeCallbacksAndMessages(null);
        this.f10425a.removeVsyncCallback(this);
        this.f10427c = -9223372036854775807L;
        this.f10428d = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        if (i4 == 0) {
            this.f11092e.removeCallbacksAndMessages(null);
            Choreographer choreographer = this.f10425a;
            choreographer.removeVsyncCallback(this);
            choreographer.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f10427c = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.f10428d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.f10428d = -9223372036854775807L;
        }
        Handler handler = this.f11092e;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new g(this, 4), 500L);
    }
}
