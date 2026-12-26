package com.unity3d.ads.adplayer;

import cf.j3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum HandlerType {
    CALLBACK("handleCallback"),
    INVOCATION("handleInvocation"),
    EVENT("handleEvent");

    private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());
    private final String jsPath;

    HandlerType(String str) {
        this.jsPath = str;
    }

    public static dg.a getEntries() {
        return $ENTRIES;
    }

    public final String getJsPath() {
        return this.jsPath;
    }
}
