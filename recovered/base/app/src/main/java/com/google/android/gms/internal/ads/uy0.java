package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uy0 extends ty0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static uy0 f13709i;

    public static final uy0 f(Context context) {
        uy0 uy0Var;
        synchronized (uy0.class) {
            try {
                if (f13709i == null) {
                    f13709i = new uy0(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
                }
                uy0Var = f13709i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uy0Var;
    }
}
