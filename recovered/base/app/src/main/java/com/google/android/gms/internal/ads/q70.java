package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q70 extends xo1 implements o70 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f11945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture f11946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11947d;

    public q70(p70 p70Var, Set set, jy jyVar, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f11947d = false;
        this.f11945b = scheduledExecutorService;
        r1(p70Var, jyVar);
    }

    public final void A1() {
        this.f11946c = this.f11945b.schedule(new g40(this, 7), ((Integer) v7.r.f34166e.f34169c.a(yl.f15252vc)).intValue(), TimeUnit.MILLISECONDS);
    }

    @Override // com.google.android.gms.internal.ads.o70
    public final void i(ia0 ia0Var) {
        if (this.f11947d) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f11946c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        v1(new ry0(ia0Var, 16));
    }

    @Override // com.google.android.gms.internal.ads.o70
    public final void j(v7.z1 z1Var) {
        v1(new l70(1, z1Var));
    }

    @Override // com.google.android.gms.internal.ads.o70
    public final void zze() {
        v1(mr.C);
    }
}
