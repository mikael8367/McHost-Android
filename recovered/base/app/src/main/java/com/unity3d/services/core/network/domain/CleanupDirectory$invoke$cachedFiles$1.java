package com.unity3d.services.core.network.domain;

import java.io.File;
import kg.c;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class CleanupDirectory$invoke$cachedFiles$1 extends k implements c {
    public static final CleanupDirectory$invoke$cachedFiles$1 INSTANCE = new CleanupDirectory$invoke$cachedFiles$1();

    public CleanupDirectory$invoke$cachedFiles$1() {
        super(1, File.class, "isFile", "isFile()Z", 0);
    }

    @Override // kg.c
    public final Boolean invoke(File p10) {
        m.f(p10, "p0");
        return Boolean.valueOf(p10.isFile());
    }
}
