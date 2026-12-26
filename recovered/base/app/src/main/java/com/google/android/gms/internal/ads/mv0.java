package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class mv0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10696d;

    public boolean b() {
        return false;
    }

    public boolean m() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance == 100 || n();
    }

    public boolean n() {
        return false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i4 = this.f10693a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i4 = this.f10693a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i4 = this.f10693a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i4 = this.f10693a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i4 = this.f10693a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f10693a) {
            case 0:
                p(true);
                break;
            default:
                if (!this.f10695c) {
                    this.f10695c = true;
                    if (this.f10694b) {
                        a(true);
                        le.d dVar = (le.d) this.f10696d;
                        if (dVar != null) {
                            dVar.a(true);
                        }
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f10693a) {
            case 0:
                p(m());
                break;
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                boolean z2 = runningAppProcessInfo.importance == 100 || b();
                if (this.f10695c != z2) {
                    this.f10695c = z2;
                    if (this.f10694b) {
                        a(z2);
                        le.d dVar = (le.d) this.f10696d;
                        if (dVar != null) {
                            dVar.a(z2);
                        }
                    }
                }
                break;
        }
    }

    public void p(boolean z2) {
        if (this.f10695c != z2) {
            this.f10695c = z2;
            if (this.f10694b) {
                o(z2);
                lv0 lv0Var = (lv0) this.f10696d;
                if (lv0Var != null) {
                    lv0Var.a(z2);
                }
            }
        }
    }

    private final void e(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    private final void j(Activity activity) {
    }

    public void a(boolean z2) {
    }

    public void o(boolean z2) {
    }

    private final void c(Activity activity, Bundle bundle) {
    }

    private final void d(Activity activity, Bundle bundle) {
    }

    private final void k(Activity activity, Bundle bundle) {
    }

    private final void l(Activity activity, Bundle bundle) {
    }
}
