package com.unity3d.ads;

import cf.j3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum LogLevel {
    DISABLED(0),
    ERROR(1),
    INFO(2),
    DEBUG(3),
    TRACE(4);

    private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());
    private final int level;

    LogLevel(int i4) {
        this.level = i4;
    }

    public static dg.a getEntries() {
        return $ENTRIES;
    }

    public final int getLevel$unity_ads_defaultRelease() {
        return this.level;
    }
}
