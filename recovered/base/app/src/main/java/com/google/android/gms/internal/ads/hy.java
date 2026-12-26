package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ra1 f8832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public se0 f8833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f8835d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8836e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8837f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8838g = -1;

    public final void a(ra1 ra1Var, se0 se0Var, Context context) {
        if (this.f8835d.getAndSet(true)) {
            return;
        }
        this.f8832a = ra1Var;
        this.f8833b = se0Var;
        ul ulVar = yl.Pf;
        v7.r rVar = v7.r.f34166e;
        this.f8837f = ((Long) rVar.f34169c.a(ulVar)).longValue();
        this.f8838g = ((Long) rVar.f34169c.a(yl.Qf)).longValue();
        this.f8834c = context;
    }
}
