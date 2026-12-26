package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jw f12950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xw f12952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12953d;

    public sw(Context context, String str) {
        v7.n nVar = v7.p.f34156g.f34158b;
        is isVar = new is();
        nVar.getClass();
        jw jwVar = (jw) new v7.b(nVar, context, str, isVar).d(context, false);
        this.f12953d = System.currentTimeMillis();
        new AtomicLong();
        this.f12951b = context.getApplicationContext();
        new AtomicReference(str);
        this.f12950a = jwVar;
        this.f12952c = new xw();
    }

    public static void a(Context context, String str, p7.f fVar, b8.b bVar) {
        w8.z.i(context, "Context cannot be null.");
        w8.z.i(str, "AdUnitId cannot be null.");
        w8.z.d("#008 Must be called on the main UI thread.");
        yl.a(context);
        if (((Boolean) an.f6287k.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new b8.c(context, str, fVar, bVar, 5));
                return;
            }
        }
        a8.m.a("Loading on UI thread");
        new sw(context, str).c(fVar.f29738a, bVar);
    }

    public final void b(Activity activity, p7.o oVar) {
        xw xwVar = this.f12952c;
        xwVar.f14654b = oVar;
        try {
            jw jwVar = this.f12950a;
            if (jwVar != null) {
                jwVar.l0(xwVar);
                jwVar.v0(new e9.b(activity));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public final void c(v7.e2 e2Var, b8.b bVar) {
        try {
            jw jwVar = this.f12950a;
            if (jwVar != null) {
                e2Var.f34064n = this.f12953d;
                jwVar.c2(v7.d3.a(this.f12951b, e2Var), new tw(bVar, this, 0));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}
