package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import cc.d;
import com.google.android.gms.internal.measurement.f7;
import com.google.android.gms.internal.measurement.i7;
import com.google.android.gms.internal.measurement.j7;
import com.google.android.gms.internal.measurement.v7;
import com.google.android.gms.tasks.Tasks;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ra.e;
import ua.c;
import w8.z;
import x9.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile FirebaseAnalytics f18322b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7 f18323a;

    public FirebaseAnalytics(v7 v7Var) {
        z.h(v7Var);
        this.f18323a = v7Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f18322b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f18322b == null) {
                        f18322b = new FirebaseAnalytics(v7.e(context, null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f18322b;
    }

    public static l2 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        v7 v7VarE = v7.e(context, bundle);
        if (v7VarE == null) {
            return null;
        }
        return new c(v7VarE);
    }

    public final void a(boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        v7 v7Var = this.f18323a;
        v7Var.getClass();
        v7Var.c(new j7(v7Var, boolValueOf));
    }

    public String getFirebaseInstanceId() {
        try {
            Object obj = cc.c.f3130m;
            return (String) Tasks.await(((cc.c) e.d().b(d.class)).c(), DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        f7 f7VarE = f7.e(activity);
        v7 v7Var = this.f18323a;
        v7Var.getClass();
        v7Var.c(new i7(v7Var, f7VarE, str, str2));
    }
}
