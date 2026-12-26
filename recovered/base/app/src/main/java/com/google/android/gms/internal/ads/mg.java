package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mg implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final Handler I = new Handler(Looper.getMainLooper());
    public WeakReference C;
    public WeakReference D;
    public final ag E;
    public byte F = -1;
    public int G = -1;
    public long H = -3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f10597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PowerManager f10598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final KeyguardManager f10599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public lg f10600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cg f10601f;

    public mg(Context context, cg cgVar) {
        Context applicationContext = context.getApplicationContext();
        this.f10596a = applicationContext;
        this.f10601f = cgVar;
        this.f10598c = (PowerManager) applicationContext.getSystemService("power");
        this.f10599d = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f10597b = (Application) applicationContext;
            this.E = new ag((Application) applicationContext, this);
        }
        a(null);
    }

    public final void a(View view) {
        long j;
        WeakReference weakReference = this.D;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            e(view2);
        }
        this.D = new WeakReference(view);
        if (view != null) {
            if (view.getWindowToken() != null || view.getWindowVisibility() != 8) {
                d(view);
            }
            view.addOnAttachStateChangeListener(this);
            j = -2;
        } else {
            j = -3;
        }
        this.H = j;
    }

    public final void b(Activity activity, int i4) {
        Window window;
        if (this.D == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        WeakReference weakReference = this.D;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.G = i4;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0086  */
    public final void c() {
        Activity activity;
        WeakReference weakReference = this.D;
        if (weakReference == null) {
            return;
        }
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null) {
            this.H = -3L;
            this.F = (byte) -1;
            return;
        }
        int i4 = 0;
        int i10 = view.getVisibility() != 0 ? 1 : 0;
        if (!view.isShown()) {
            i10 |= 2;
        }
        PowerManager powerManager = this.f10598c;
        if (powerManager != null && !powerManager.isScreenOn()) {
            i10 |= 4;
        }
        if (!this.f10601f.f6866a) {
            KeyguardManager keyguardManager = this.f10599d;
            if (keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode()) {
                i10 |= 8;
            } else {
                char[] cArr = jg.f9393a;
                View rootView = view.getRootView();
                if (rootView == null) {
                    rootView = view;
                }
                Context context = rootView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper) || i4 >= 10) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        i4++;
                    }
                }
                if (activity != null) {
                    Window window = activity.getWindow();
                    WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
                    if (attributes == null || (attributes.flags & 524288) == 0) {
                        i10 |= 8;
                    }
                } else {
                    i10 |= 8;
                }
            }
        }
        if (!view.getGlobalVisibleRect(new Rect())) {
            i10 |= 16;
        }
        if (!view.getLocalVisibleRect(new Rect())) {
            i10 |= 32;
        }
        int windowVisibility = view.getWindowVisibility();
        int i11 = this.G;
        if (i11 != -1) {
            windowVisibility = i11;
        }
        if (windowVisibility != 0) {
            i10 |= 64;
        }
        if (this.F != i10) {
            this.F = (byte) i10;
            this.H = i10 == 0 ? SystemClock.elapsedRealtime() : (-3) - ((long) i10);
        }
    }

    public final void d(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.C = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f10600e == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            lg lgVar = new lg(this, 0);
            this.f10600e = lgVar;
            this.f10596a.registerReceiver(lgVar, intentFilter);
        }
        Application application = this.f10597b;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.E);
            } catch (Exception unused) {
            }
        }
    }

    public final void e(View view) {
        try {
            WeakReference weakReference = this.C;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.C = null;
            }
        } catch (Exception unused) {
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception unused2) {
        }
        lg lgVar = this.f10600e;
        if (lgVar != null) {
            try {
                this.f10596a.unregisterReceiver(lgVar);
            } catch (Exception unused3) {
            }
            this.f10600e = null;
        }
        Application application = this.f10597b;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.E);
            } catch (Exception unused4) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, 0);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(activity, 4);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(activity, 0);
        c();
        I.post(new g(this, 7));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity, 0);
        c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        c();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        c();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        c();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.G = -1;
        d(view);
        c();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.G = -1;
        c();
        I.post(new g(this, 7));
        e(view);
    }
}
