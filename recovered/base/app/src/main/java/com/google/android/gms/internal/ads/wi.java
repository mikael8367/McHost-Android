package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zi f14216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xi f14217b = new xi("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");

    public wi(zi ziVar, String str) {
        new AtomicLong();
        this.f14216a = ziVar;
        new AtomicReference(str);
    }

    public static void a(Context context, String str, p7.f fVar, jg0 jg0Var) {
        w8.z.i(context, "Context cannot be null.");
        w8.z.i(str, "adUnitId cannot be null.");
        w8.z.d("#008 Must be called on the main UI thread.");
        yl.a(context);
        if (((Boolean) an.f6281d.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new b8.c(context, str, fVar, jg0Var, 7));
                return;
            }
        }
        new y7(context, str, fVar.f29738a, jg0Var).b();
    }
}
