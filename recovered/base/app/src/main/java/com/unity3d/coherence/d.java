package com.unity3d.coherence;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile d f18856d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f18857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f18858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18859c;

    public d(Context context) {
        long jInit = CoherenceBridge.init(new Coherence(context, context.getSharedPreferences("com.unity3d.coherence.prefs", 0)), context, "0.2.0", 2);
        if (jInit == 0) {
            throw new IllegalStateException("native initialization returned null (source=2)");
        }
        this.f18859c = jInit;
        this.f18857a = new f(this);
        this.f18858b = new f(this);
        try {
            Thread thread = new Thread(new c(jInit), "udl-warm");
            thread.setDaemon(true);
            thread.start();
        } catch (Throwable unused) {
        }
    }
}
