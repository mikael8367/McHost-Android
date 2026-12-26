package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xo0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ey f14608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f14610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ra1 f14611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14612e;

    public xo0(ey eyVar, boolean z2, ra1 ra1Var, ScheduledExecutorService scheduledExecutorService, int i4) {
        this.f14608a = eyVar;
        this.f14609b = z2;
        this.f14611d = ra1Var;
        this.f14610c = scheduledExecutorService;
        this.f14612e = i4;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        ul ulVar = yl.f15066k8;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && this.f14609b) {
            return r41.f(new im0(null, 6));
        }
        if (!Arrays.asList(((String) rVar.f34169c.a(yl.m8)).split(",")).contains(String.valueOf(this.f14612e))) {
            return r41.f(new im0(null, 6));
        }
        na1 na1Var = na1.f10830b;
        k6 k6Var = k6.f9711r;
        ra1 ra1Var = this.f14611d;
        return r41.N(r41.R(r41.V(na1Var, k6Var, ra1Var), ((Long) qn.f12109b.o()).longValue(), TimeUnit.MILLISECONDS, this.f14610c), Exception.class, new pv(this, 6), ra1Var);
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 50;
    }
}
