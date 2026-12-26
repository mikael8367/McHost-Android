package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vy0 extends ty0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static vy0 f14008i;

    public static final vy0 f(Context context) {
        vy0 vy0Var;
        synchronized (vy0.class) {
            try {
                if (f14008i == null) {
                    f14008i = new vy0(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
                }
                vy0Var = f14008i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vy0Var;
    }

    public final void g() {
        synchronized (vy0.class) {
            try {
                u50 u50Var = this.f13375f;
                if (((SharedPreferences) u50Var.f13492c).contains(this.f13370a)) {
                    c(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
