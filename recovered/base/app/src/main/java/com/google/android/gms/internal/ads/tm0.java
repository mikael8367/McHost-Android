package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ey f13276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f13277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f13278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ra1 f13279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f13280e;

    public tm0(Context context, ey eyVar, ScheduledExecutorService scheduledExecutorService, ra1 ra1Var) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f14983f4)).booleanValue()) {
            this.f13277b = new com.google.android.gms.internal.p000firebaseauthapi.f(context);
        }
        this.f13280e = context;
        this.f13276a = eyVar;
        this.f13278c = scheduledExecutorService;
        this.f13279d = ra1Var;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        Task taskA;
        ul ulVar = yl.f14911b4;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (!((Boolean) rVar.f34169c.a(yl.f14998g4)).booleanValue()) {
                if (!((Boolean) rVar.f34169c.a(yl.f14929c4)).booleanValue()) {
                    return r41.V(tt.g(this.f13277b.a()), k6.f9708o, ky.f9970h);
                }
                if (((Boolean) rVar.f34169c.a(yl.f14983f4)).booleanValue()) {
                    hf1.h(this.f13280e, false);
                    synchronized (hf1.H) {
                        taskA = hf1.F;
                    }
                } else {
                    taskA = this.f13277b.a();
                }
                if (taskA == null) {
                    return r41.f(new um0(null, -1, 0));
                }
                ListenableFuture listenableFutureT = r41.T(tt.g(taskA), o30.j, ky.f9970h);
                if (((Boolean) rVar.f34169c.a(yl.f14947d4)).booleanValue()) {
                    listenableFutureT = r41.R(listenableFutureT, ((Long) rVar.f34169c.a(yl.f14965e4)).longValue(), TimeUnit.MILLISECONDS, this.f13278c);
                }
                return r41.N(listenableFutureT, Exception.class, new pv(this, 4), this.f13279d);
            }
        }
        return r41.f(new um0(null, -1, 0));
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 11;
    }
}
