package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import cf.x5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import com.google.android.gms.internal.ads.yz;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.n> extends x5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f0 f5960o = new f0(0);
    public com.google.android.gms.common.api.n j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Status f5965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f5966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5967m;
    private g0 resultGuardian;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5961f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CountDownLatch f5962g = new CountDownLatch(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f5963h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f5964i = new AtomicReference();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5968n = false;

    public BasePendingResult(com.google.android.gms.common.api.l lVar) {
        new d(lVar != null ? ((s) lVar).f6038b.C : Looper.getMainLooper(), 3);
        new WeakReference(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void u(com.google.android.gms.common.api.n nVar) {
        if (nVar instanceof yz) {
            try {
                ((yz) nVar).a();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(nVar)), e10);
            }
        }
    }

    public final void o(h0 h0Var) {
        synchronized (this.f5961f) {
            try {
                if (r()) {
                    h0Var.a(this.f5965k);
                } else {
                    this.f5963h.add(h0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract com.google.android.gms.common.api.n p(Status status);

    public final void q(Status status) {
        synchronized (this.f5961f) {
            try {
                if (!r()) {
                    s(p(status));
                    this.f5967m = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean r() {
        return this.f5962g.getCount() == 0;
    }

    public final void s(com.google.android.gms.common.api.n nVar) {
        synchronized (this.f5961f) {
            try {
                if (this.f5967m) {
                    u(nVar);
                    return;
                }
                r();
                w8.z.j("Results have already been set", !r());
                w8.z.j("Result has already been consumed", !this.f5966l);
                t(nVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void t(com.google.android.gms.common.api.n nVar) {
        this.j = nVar;
        this.f5965k = nVar.b();
        this.f5962g.countDown();
        if (this.j instanceof yz) {
            this.resultGuardian = new g0(this);
        }
        ArrayList arrayList = this.f5963h;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((h0) arrayList.get(i4)).a(this.f5965k);
        }
        arrayList.clear();
    }
}
