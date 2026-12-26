package com.mcdroid.util;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class NativeProcess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NativeProcess f18789a = new NativeProcess();

    static {
        try {
            System.loadLibrary("javaexec");
        } catch (Exception e10) {
            Log.e("MCDroidNative", "Failed to load javaexec", e10);
        }
    }

    public final native int[] nativeForkExec(String str, String[] strArr, String[] strArr2, String str2, boolean z2);

    public final native boolean nativeSetProcessAffinity(int i4, long j);

    public final native int nativeWaitpid(int i4);
}
