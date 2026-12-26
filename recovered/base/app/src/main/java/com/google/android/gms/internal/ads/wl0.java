package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wl0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f14236a;

    static {
        ClassLoader classLoader;
        char[] cArr = bn0.f6613d;
        boolean z2 = true;
        if (!r41.J(Build.FINGERPRINT, "robolectric") && (((classLoader = bn0.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z2 = false;
        }
        f14236a = z2;
    }
}
