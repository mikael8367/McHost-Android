package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f15988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f15989b;

    public k(m mVar, Activity activity) {
        Objects.requireNonNull(mVar);
        this.f15989b = mVar;
        this.f15988a = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m mVar = this.f15989b;
        Dialog dialog = mVar.f16012g;
        AtomicReference atomicReference = mVar.f16016l;
        if (dialog == null || !mVar.f16017m) {
            return;
        }
        dialog.setOwnerActivity(activity);
        u uVar = mVar.f16007b;
        if (uVar != null) {
            uVar.f16090a = activity;
        }
        k kVar = (k) atomicReference.getAndSet(null);
        if (kVar != null) {
            kVar.f15989b.f16006a.unregisterActivityLifecycleCallbacks(kVar);
            k kVar2 = new k(mVar, activity);
            mVar.f16006a.registerActivityLifecycleCallbacks(kVar2);
            atomicReference.set(kVar2);
        }
        Dialog dialog2 = mVar.f16012g;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Dialog dialog;
        if (activity != this.f15988a) {
            return;
        }
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        m mVar = this.f15989b;
        if (zIsChangingConfigurations && mVar.f16017m && (dialog = mVar.f16012g) != null) {
            dialog.dismiss();
            return;
        }
        n1 n1Var = new n1(3, "Activity is destroyed.");
        Dialog dialog2 = mVar.f16012g;
        if (dialog2 != null) {
            dialog2.dismiss();
            mVar.f16012g = null;
        }
        mVar.f16007b.f16090a = null;
        k kVar = (k) mVar.f16016l.getAndSet(null);
        if (kVar != null) {
            kVar.f15989b.f16006a.unregisterActivityLifecycleCallbacks(kVar);
        }
        qf.d dVar = (qf.d) mVar.f16015k.getAndSet(null);
        if (dVar == null) {
            return;
        }
        mVar.d(n1Var);
        dVar.a(n1Var.a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
