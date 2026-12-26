package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.MobileAds;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zq extends b8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.d3 f15746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v7.k0 f15747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f15748d;

    public zq(Context context, String str) {
        is isVar = new is();
        this.f15748d = System.currentTimeMillis();
        new AtomicLong();
        this.f15745a = context;
        new AtomicReference(str);
        this.f15746b = v7.d3.f34049a;
        v7.n nVar = v7.p.f34156g.f34158b;
        v7.e3 e3Var = new v7.e3();
        nVar.getClass();
        this.f15747c = (v7.k0) new v7.i(nVar, context, e3Var, str, isVar).d(context, false);
    }

    @Override // b8.a
    public final void b(Activity activity) {
        if (activity == null) {
            a8.m.f("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            v7.k0 k0Var = this.f15747c;
            if (k0Var != null) {
                k0Var.h0(new e9.b(activity));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public final void c(v7.e2 e2Var, p7.u uVar) {
        try {
            v7.k0 k0Var = this.f15747c;
            if (k0Var != null) {
                e2Var.f34064n = this.f15748d;
                v7.d3 d3Var = this.f15746b;
                Context context = this.f15745a;
                d3Var.getClass();
                k0Var.R3(v7.d3.a(context, e2Var), new v7.a3(uVar, this));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
            uVar.a(new p7.k(0, "Internal Error.", MobileAds.ERROR_DOMAIN, null, null));
        }
    }
}
