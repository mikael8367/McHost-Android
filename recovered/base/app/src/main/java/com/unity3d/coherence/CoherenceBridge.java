package com.unity3d.coherence;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
final class CoherenceBridge {
    static {
        System.loadLibrary("unitycoherencenative");
    }

    private CoherenceBridge() {
    }

    public static native byte[] getCommonAttributes(long j, int i4, int i10);

    public static native byte[] getVersions(long j);

    public static native long init(Coherence coherence, Context context, String str, int i4);

    public static native boolean isInitialized(long j);

    public static native void setExternalUserId(long j, String str);

    public static native void setLogHandler(LogHandler logHandler);

    public static native long vmCreate(long j, byte[] bArr);

    public static native void vmDrop(long j, long j10);

    public static native VmInvokeResult vmInvokeMain(long j, long j10, byte[] bArr);

    public static native String vmLastError(long j);

    public static native void warmPlugins(long j);
}
