package com.unity3d.coherence;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18855a;

    public c(long j) {
        this.f18855a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            CoherenceBridge.warmPlugins(this.f18855a);
        } catch (Throwable unused) {
        }
    }
}
