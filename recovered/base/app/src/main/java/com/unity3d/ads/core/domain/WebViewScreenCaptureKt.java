package com.unity3d.ads.core.domain;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebViewScreenCaptureKt {
    public static final double countBlackPixelRatio(int[] pixels, int i4) {
        m.f(pixels, "pixels");
        if (pixels.length == 0) {
            return 0.0d;
        }
        int i10 = 0;
        for (int i11 : pixels) {
            int i12 = (i11 >> 16) & 255;
            int i13 = (i11 >> 8) & 255;
            int i14 = i11 & 255;
            if (i12 < i4 && i13 < i4 && i14 < i4) {
                i10++;
            }
        }
        return ((double) i10) / ((double) pixels.length);
    }
}
