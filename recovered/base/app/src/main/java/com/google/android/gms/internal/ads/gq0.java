package com.google.android.gms.internal.ads;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b9.a f8343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se0 f8344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8345c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f8347e = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f8346d = 0;

    public gq0(b9.a aVar, se0 se0Var) {
        this.f8343a = aVar;
        this.f8344b = se0Var;
    }

    public final void a(boolean z2) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14976ef)).booleanValue()) {
            bc0 bc0VarA = this.f8344b.a();
            bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "mbs_state");
            bc0VarA.v("mbs_state", true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            bc0VarA.w();
        }
        if (z2) {
            c(1, 2);
        } else {
            c(2, 1);
        }
    }

    public final void b() {
        this.f8343a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f8345c) {
            try {
                if (this.f8347e == 3) {
                    if (this.f8346d + ((Long) v7.r.f34166e.f34169c.a(yl.h7)).longValue() <= jCurrentTimeMillis) {
                        this.f8347e = 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(int i4, int i10) {
        b();
        Object obj = this.f8345c;
        this.f8343a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (obj) {
            try {
                if (this.f8347e != i4) {
                    return;
                }
                this.f8347e = i10;
                if (this.f8347e == 3) {
                    this.f8346d = jCurrentTimeMillis;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
