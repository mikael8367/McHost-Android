package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class az {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6383b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6382a = TimeUnit.MILLISECONDS.toNanos(((Long) v7.r.f34166e.f34169c.a(yl.f15275x0)).longValue());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6384c = true;

    public final void a(SurfaceTexture surfaceTexture, yy yyVar) {
        if (yyVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (!this.f6384c) {
            long j = timestamp - this.f6383b;
            if (Math.abs(j) < this.f6382a) {
                return;
            }
        }
        this.f6384c = false;
        this.f6383b = timestamp;
        z7.d0.f36977l.post(new g(yyVar, 21));
    }
}
