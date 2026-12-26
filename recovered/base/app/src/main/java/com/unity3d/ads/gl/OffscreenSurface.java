package com.unity3d.ads.gl;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OffscreenSurface extends EglSurfaceBase {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffscreenSurface(EglCore eglCore, int i4, int i10) {
        super(eglCore);
        m.f(eglCore, "eglCore");
        createOffscreenSurface(i4, i10);
    }

    public final void release() {
        releaseEglSurface();
    }
}
