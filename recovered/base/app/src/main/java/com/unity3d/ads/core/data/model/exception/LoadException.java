package com.unity3d.ads.core.data.model.exception;

import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadException extends Exception {
    private final int errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadException(int i4, String message) {
        super(message);
        m.f(message, "message");
        this.errorCode = i4;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
