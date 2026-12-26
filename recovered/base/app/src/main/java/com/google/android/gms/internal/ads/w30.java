package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w30 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z7.b0 f14051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ui0 f14052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final be0 f14053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ra1 f14054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ra1 f14055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScheduledExecutorService f14056g;

    public w30(Context context, z7.b0 b0Var, ui0 ui0Var, be0 be0Var, ra1 ra1Var, ra1 ra1Var2, ScheduledExecutorService scheduledExecutorService) {
        this.f14050a = context;
        this.f14051b = b0Var;
        this.f14052c = ui0Var;
        this.f14053d = be0Var;
        this.f14054e = ra1Var;
        this.f14055f = ra1Var2;
        this.f14056g = scheduledExecutorService;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) v7.r.f34166e.f34169c.a(yl.Ub));
    }

    public final ListenableFuture a(String str, Random random) {
        return TextUtils.isEmpty(str) ? r41.f(str) : r41.Q(c(str, this.f14053d.f6550a, random), Throwable.class, new rp(this, str, 1), this.f14054e);
    }

    public final ListenableFuture c(String str, MotionEvent motionEvent, Random random) {
        Exception exc;
        ListenableFuture listenableFutureZ;
        try {
            ul ulVar = yl.Ub;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            try {
                if (!str.contains((CharSequence) wlVar.a(ulVar)) || this.f14051b.t()) {
                    return r41.f(str);
                }
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.appendQueryParameter((String) wlVar2.a(yl.Vb), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
                if (motionEvent != null) {
                    ui0 ui0Var = this.f14052c;
                    ui0Var.getClass();
                    try {
                        v4.a aVarB = v4.a.b(ui0Var.f13595b);
                        ui0Var.f13594a = aVarB;
                        listenableFutureZ = aVarB == null ? r41.z(new IllegalStateException("MeasurementManagerFutures is null")) : aVarB.c();
                    } catch (Exception e10) {
                        listenableFutureZ = r41.z(e10);
                    }
                    return r41.Q(r41.T(ga1.s(listenableFutureZ), new zr((Object) this, (Object) builderBuildUpon, str, (Object) motionEvent, 1), this.f14055f), Throwable.class, new bs(2, this, builderBuildUpon), this.f14054e);
                }
                try {
                    builderBuildUpon.appendQueryParameter((String) wlVar2.a(yl.Wb), "11");
                    return r41.f(builderBuildUpon.toString());
                } catch (Exception e11) {
                    exc = e11;
                }
            } catch (Exception e12) {
                e = e12;
                exc = e;
            }
        } catch (Exception e13) {
            e = e13;
        }
        exc = e;
        return r41.z(exc);
    }
}
