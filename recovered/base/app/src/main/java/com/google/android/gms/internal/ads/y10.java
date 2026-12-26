package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public br1 f14701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ys1 f14702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f14703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f14704e = new AtomicBoolean(false);

    public y10(ScheduledExecutorService scheduledExecutorService) {
        this.f14703d = scheduledExecutorService;
    }

    public final void a() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15202sa)).booleanValue() && !this.f14704e.getAndSet(true)) {
            b();
        }
    }

    public final void b() {
        try {
            String strB = z7.e0.l("GET_VARIATIONS_HEADER") ? p5.d.b() : null;
            if (strB != null && !strB.isEmpty()) {
                this.f14700a = strB;
                byte[] bArrDecode = Base64.decode(strB, 10);
                this.f14701b = br1.z(bArrDecode, yo1.a());
                ul ulVar = yl.f15250va;
                v7.r rVar = v7.r.f34166e;
                wl wlVar = rVar.f34169c;
                wl wlVar2 = rVar.f34169c;
                if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                    this.f14702c = ys1.z(bArrDecode, yo1.a());
                }
                if (((Boolean) wlVar2.a(yl.f15220ta)).booleanValue() && ((Boolean) wlVar2.a(yl.f15202sa)).booleanValue()) {
                    this.f14703d.schedule(new g(this, 28), ((Integer) wlVar2.a(yl.f15234ua)).intValue(), TimeUnit.MINUTES);
                }
            }
        } catch (qp1 e10) {
            e = e10;
            u7.k.C.f33314h.e("ChromeVariations", e);
        } catch (IllegalArgumentException e11) {
            e = e11;
            u7.k.C.f33314h.e("ChromeVariations", e);
        }
    }
}
