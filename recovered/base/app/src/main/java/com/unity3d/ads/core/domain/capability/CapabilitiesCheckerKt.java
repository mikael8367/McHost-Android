package com.unity3d.ads.core.domain.capability;

import cf.n5;
import kotlin.jvm.internal.m;
import vf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CapabilitiesCheckerKt {
    public static final boolean isClassResolvable(String className) {
        Object objI;
        m.f(className, "className");
        try {
            objI = Class.forName(className, false, CapabilitiesChecker.class.getClassLoader());
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        return !(objI instanceof h);
    }
}
