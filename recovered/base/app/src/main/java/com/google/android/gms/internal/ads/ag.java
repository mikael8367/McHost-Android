package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ag implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f6213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f6214c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6212a = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6215d = false;

    public ag(Application application, mg mgVar) {
        this.f6214c = new WeakReference(mgVar);
        this.f6213b = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityCreated(activity, bundle);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityDestroyed(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityDestroyed(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityPaused(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityPaused(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityResumed(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityResumed(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivitySaveInstanceState(activity, bundle);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStarted(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStarted(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i4 = this.f6212a;
        Application application = this.f6213b;
        WeakReference weakReference = this.f6214c;
        switch (i4) {
            case 0:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks != null) {
                        activityLifecycleCallbacks.onActivityStopped(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                try {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = (Application.ActivityLifecycleCallbacks) weakReference.get();
                    if (activityLifecycleCallbacks2 != null) {
                        activityLifecycleCallbacks2.onActivityStopped(activity);
                    } else if (!this.f6215d) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        this.f6215d = true;
                    }
                } catch (Exception e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error while dispatching lifecycle callback.", e10);
                    return;
                }
                break;
        }
    }

    public ag(Application application, fi fiVar) {
        this.f6214c = new WeakReference(fiVar);
        this.f6213b = application;
    }
}
