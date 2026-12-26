package com.unity3d.ads;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UnityAdsError {
    private final int code;
    private final String message;

    public UnityAdsError(int i4, String message) {
        m.f(message, "message");
        this.code = i4;
        this.message = message;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }
}
