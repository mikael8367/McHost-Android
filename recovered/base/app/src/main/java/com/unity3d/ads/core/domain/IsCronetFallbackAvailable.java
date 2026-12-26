package com.unity3d.ads.core.domain;

import cf.n5;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class IsCronetFallbackAvailable {
    public static final Companion Companion = new Companion(null);
    public static final String FALLBACK_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    private final String className;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IsCronetFallbackAvailable() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final boolean invoke() {
        Object objI;
        try {
            objI = Class.forName(this.className);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return !(objI instanceof vf.h);
    }

    public IsCronetFallbackAvailable(String className) {
        m.f(className, "className");
        this.className = className;
    }

    public /* synthetic */ IsCronetFallbackAvailable(String str, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? FALLBACK_PROVIDER_CLASS : str);
    }
}
