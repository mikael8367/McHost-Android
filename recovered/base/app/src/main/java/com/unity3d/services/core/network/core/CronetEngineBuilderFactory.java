package com.unity3d.services.core.network.core;

import android.content.Context;
import kotlin.jvm.internal.m;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CronetEngineBuilderFactory {
    public final CronetEngine.Builder createCronetEngineBuilder(Context context) {
        m.f(context, "context");
        return new CronetEngine.Builder(context);
    }
}
