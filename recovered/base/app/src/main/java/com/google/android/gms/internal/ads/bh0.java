package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bh0 implements nh0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f6573h = Pattern.compile("Received error HTTP response code: (.*)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hx f6574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f6575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f6576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f6577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final di0 f6578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qs0 f6579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f6580g;

    public bh0(Context context, rq0 rq0Var, hx hxVar, ra1 ra1Var, ScheduledExecutorService scheduledExecutorService, di0 di0Var, qs0 qs0Var) {
        this.f6580g = context;
        this.f6576c = rq0Var;
        this.f6574a = hxVar;
        this.f6575b = ra1Var;
        this.f6577d = scheduledExecutorService;
        this.f6578e = di0Var;
        this.f6579f = qs0Var;
    }

    @Override // com.google.android.gms.internal.ads.nh0
    public final ListenableFuture b(qv qvVar) {
        ListenableFuture listenableFutureQ;
        hx hxVar = this.f6574a;
        ra1 ra1Var = (ra1) hxVar.f8822c;
        String str = qvVar.f12174d;
        z7.d0 d0Var = u7.k.C.f33309c;
        if (z7.d0.e(str)) {
            listenableFutureQ = r41.z(new oh0(1));
        } else {
            listenableFutureQ = r41.Q(((jy) ((ra1) hxVar.f8821b)).I(new a6.u(6, hxVar, qvVar, false)), ExecutionException.class, o30.f11155c, ra1Var);
        }
        w81 w81VarQ = r41.Q(listenableFutureQ, oh0.class, new wg0(hxVar, qvVar, Binder.getCallingUid(), 0), ra1Var);
        ms0 ms0VarC = ms0.c(this.f6580g, 11);
        yv0.w(w81VarQ, ms0VarC);
        ListenableFuture listenableFutureT = r41.T(w81VarQ, new mq(this, 5), this.f6575b);
        ul ulVar = yl.P6;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            listenableFutureT = r41.Q(r41.R(listenableFutureT, ((Integer) rVar.f34169c.a(yl.Q6)).intValue(), TimeUnit.SECONDS, this.f6577d), TimeoutException.class, o30.f11156d, ky.f9970h);
        }
        yv0.N(listenableFutureT, this.f6579f, ms0VarC, false);
        listenableFutureT.a(new ka1(0, listenableFutureT, new vf(this, 23)), ky.f9970h);
        return listenableFutureT;
    }
}
