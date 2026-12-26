package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jw f15420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f15421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xw f15422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15423d = System.currentTimeMillis();

    public yw(Context context, String str) {
        new AtomicLong();
        this.f15421b = context.getApplicationContext();
        v7.n nVar = v7.p.f34156g.f34158b;
        is isVar = new is();
        nVar.getClass();
        this.f15420a = (jw) new v7.b(nVar, context, str, isVar).d(context, false);
        this.f15422c = new xw();
    }

    public static void a(Context context, String str, p7.f fVar, jg0 jg0Var) {
        w8.z.i(context, "Context cannot be null.");
        w8.z.i(str, "AdUnitId cannot be null.");
        w8.z.d("#008 Must be called on the main UI thread.");
        yl.a(context);
        if (((Boolean) an.f6287k.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new b8.c(context, str, fVar, jg0Var, 6));
                return;
            }
        }
        new yw(context, str).b(fVar.f29738a, jg0Var);
    }

    public final void b(v7.e2 e2Var, jg0 jg0Var) {
        try {
            jw jwVar = this.f15420a;
            if (jwVar != null) {
                e2Var.f34064n = this.f15423d;
                jwVar.r1(v7.d3.a(this.f15421b, e2Var), new tw(jg0Var, this, 1));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}
