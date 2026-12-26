package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f16065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f16066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f16067c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f16068d = new AtomicReference();

    public q(c cVar, Executor executor) {
        this.f16065a = cVar;
        this.f16066b = executor;
    }

    public final void a() {
        r rVar = (r) this.f16067c.get();
        if (rVar == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        c cVar = (c) this.f16065a.zzb();
        cVar.getClass();
        d dVar = cVar.f15901a;
        b7 b7VarA = b7.a(new y5((y5) dVar.f15908b, 4));
        y5 y5Var = new y5(rVar, 8);
        y5 y5Var2 = new y5(7);
        y5 y5Var3 = (y5) dVar.f15908b;
        b7 b7Var = (b7) dVar.f15912f;
        g gVar = (g) dVar.f15915i;
        b7 b7Var2 = (b7) dVar.f15909c;
        b7 b7VarA2 = b7.a(new nb.c(y5Var3, (b7) dVar.f15910d, b7VarA, b7Var2, y5Var, new p(b7VarA, new v7.n(y5Var3, b7VarA, b7Var, gVar, y5Var2, b7Var2)), (b7) dVar.f15913g));
        if (((b7) y5Var2.f16148b) != null) {
            throw new IllegalStateException();
        }
        y5Var2.f16148b = b7VarA2;
        m mVar = (m) y5Var2.zzb();
        mVar.f16017m = true;
        f0.f15944a.post(new n(0, this, mVar));
    }
}
