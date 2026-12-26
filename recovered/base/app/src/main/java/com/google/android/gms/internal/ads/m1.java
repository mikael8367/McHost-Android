package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m1 implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f10425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayManager f10426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f10427c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f10428d = -9223372036854775807L;

    public /* synthetic */ m1(Choreographer choreographer, DisplayManager displayManager) {
        this.f10425a = choreographer;
        this.f10426b = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
    }
}
