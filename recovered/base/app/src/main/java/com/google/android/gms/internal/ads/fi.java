package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fi implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Application.ActivityLifecycleCallbacks {
    public static final long K = ((Long) v7.r.f34166e.f34169c.a(yl.f14997g2)).longValue();
    public final WeakReference C;
    public final ag D;
    public final ta E;
    public boolean F;
    public int G;
    public final HashSet H;
    public final DisplayMetrics I;
    public final Rect J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f8010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PowerManager f8011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final KeyguardManager f8012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public lg f8013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f8014f;

    public fi(Context context, View view) {
        ta taVar = new ta();
        taVar.f13183b = Long.MIN_VALUE;
        taVar.f13184c = new Object();
        taVar.f13182a = K;
        this.E = taVar;
        this.F = false;
        this.G = -1;
        this.H = new HashSet();
        Context applicationContext = context.getApplicationContext();
        this.f8009a = applicationContext;
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        this.f8011c = (PowerManager) applicationContext.getSystemService("power");
        this.f8012d = (KeyguardManager) applicationContext.getSystemService("keyguard");
        if (applicationContext instanceof Application) {
            this.f8010b = (Application) applicationContext;
            this.D = new ag((Application) applicationContext, this);
        }
        this.I = context.getResources().getDisplayMetrics();
        Rect rect = new Rect();
        this.J = rect;
        rect.right = windowManager.getDefaultDisplay().getWidth();
        rect.bottom = windowManager.getDefaultDisplay().getHeight();
        WeakReference weakReference = this.C;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this);
            f(view2);
        }
        this.C = new WeakReference(view);
        if (view != null) {
            if (view.isAttachedToWindow()) {
                e(view);
            }
            view.addOnAttachStateChangeListener(this);
        }
    }

    public final Rect a(Rect rect) {
        float f10 = rect.left;
        float f11 = this.I.density;
        return new Rect((int) (f10 / f11), (int) (rect.top / f11), (int) (rect.right / f11), (int) (rect.bottom / f11));
    }

    public final void b() {
        z7.d0.f36977l.post(new g(this, 9));
    }

    public final void c(Activity activity, int i4) {
        Window window;
        WeakReference weakReference = this.C;
        if (weakReference == null || (window = activity.getWindow()) == null) {
            return;
        }
        View viewPeekDecorView = window.peekDecorView();
        View view = (View) weakReference.get();
        if (view == null || viewPeekDecorView == null || view.getRootView() != viewPeekDecorView.getRootView()) {
            return;
        }
        this.G = i4;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x013f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r24v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.util.List] */
    public final void d(int i4) {
        WeakReference weakReference;
        int i10;
        View view;
        boolean z2;
        boolean localVisibleRect;
        ?? arrayList;
        int i11;
        int i12;
        int i13;
        boolean z8;
        KeyguardManager keyguardManager = this.f8012d;
        PowerManager powerManager = this.f8011c;
        HashSet hashSet = this.H;
        if (hashSet.isEmpty() || (weakReference = this.C) == null) {
            return;
        }
        View view2 = (View) weakReference.get();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        if (view2 != null) {
            boolean globalVisibleRect = view2.getGlobalVisibleRect(rect2);
            localVisibleRect = view2.getLocalVisibleRect(rect3);
            view2.getHitRect(rect4);
            try {
                view2.getLocationOnScreen(iArr);
                view2.getLocationInWindow(iArr2);
                i10 = 0;
            } catch (Exception e10) {
                int i14 = z7.z.f37050b;
                i10 = 0;
                a8.m.d("Failure getting view location.", e10);
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15149p6)).booleanValue()) {
                rect.left = iArr2[i10];
                rect.top = iArr2[1];
            } else {
                rect.left = iArr[i10];
                rect.top = iArr[1];
            }
            rect.right = view2.getWidth() + rect.left;
            rect.bottom = view2.getHeight() + rect.top;
            view = view2;
            z2 = globalVisibleRect;
        } else {
            i10 = 0;
            view = null;
            z2 = false;
            localVisibleRect = false;
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15043j2)).booleanValue() || view == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            try {
                arrayList = new ArrayList();
                ViewParent parent = view.getParent();
                while (parent instanceof View) {
                    View view3 = (View) parent;
                    Rect rect5 = new Rect();
                    if (view3.isScrollContainer() && view3.getGlobalVisibleRect(rect5)) {
                        arrayList.add(a(rect5));
                    }
                    parent = parent.getParent();
                }
            } catch (Exception e11) {
                u7.k.C.f33314h.d("PositionWatcher.getParentScrollViewRects", e11);
                arrayList = Collections.EMPTY_LIST;
            }
        }
        ?? r29 = arrayList;
        int windowVisibility = view != null ? view.getWindowVisibility() : 8;
        int i15 = this.G;
        if (i15 != -1) {
            windowVisibility = i15;
        }
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        long jQ = z7.d0.Q(view);
        ul ulVar = yl.f15137oc;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (view2 == null || !z7.d0.r(view, powerManager, keyguardManager)) {
                i11 = localVisibleRect;
                i12 = i10;
                i13 = z2;
            } else if (z2) {
                if (!localVisibleRect) {
                    i11 = i10;
                    i12 = i11;
                } else if (jQ < ((Integer) rVar.f34169c.a(yl.f15188rc)).intValue() || windowVisibility != 0) {
                    i12 = i10;
                    i11 = 1;
                } else {
                    windowVisibility = i10;
                    i11 = 1;
                    i12 = 1;
                }
                i13 = 1;
            } else {
                i11 = localVisibleRect;
                i12 = i10;
                i13 = i12;
            }
        } else if (view2 == null || !z7.d0.r(view, powerManager, keyguardManager)) {
            i11 = localVisibleRect;
            i12 = i10;
            i13 = z2;
        } else if (z2) {
            if (!localVisibleRect) {
                i11 = i10;
                i12 = i11;
            } else if (windowVisibility == 0) {
                windowVisibility = i10;
                i11 = 1;
                i12 = 1;
            } else {
                i12 = i10;
                i11 = 1;
            }
            i13 = 1;
        } else {
            i11 = localVisibleRect;
            i12 = i10;
            i13 = i12;
        }
        int i16 = windowVisibility;
        if (((Boolean) rVar.f34169c.a(yl.f15221tc)).booleanValue()) {
            int i17 = true != z7.d0.r(view, powerManager, keyguardManager) ? i10 : 64;
            int i18 = 1 != i13 ? i10 : 8;
            z7.d0.j(view, (jQ >= ((long) ((Integer) rVar.f34169c.a(yl.f15188rc)).intValue()) ? 32 : i10) | i17 | i18 | (1 != i11 ? i10 : 16) | (i16 == 0 ? 128 : i10) | i12);
        }
        if (i4 == 1) {
            ta taVar = this.E;
            synchronized (taVar.f13184c) {
                kVar.f33316k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (taVar.f13183b + taVar.f13182a <= jElapsedRealtime) {
                    taVar.f13183b = jElapsedRealtime;
                } else if (i12 == this.F) {
                    return;
                }
            }
        }
        if (i12 != 0 || this.F) {
            z8 = true;
        } else {
            z8 = true;
            if (i4 == 1) {
                return;
            }
        }
        kVar.f33316k.getClass();
        SystemClock.elapsedRealtime();
        powerManager.isScreenOn();
        ?? r19 = (view == 0 || !view.isAttachedToWindow()) ? i10 : z8;
        int windowVisibility2 = view != 0 ? view.getWindowVisibility() : 8;
        Rect rectA = a(this.J);
        Rect rectA2 = a(rect);
        Rect rectA3 = a(rect2);
        Rect rectA4 = a(rect3);
        Rect rectA5 = a(rect4);
        float f10 = this.I.density;
        ?? r28 = i12;
        di diVar = new di(r19, windowVisibility2, rectA, rectA2, rectA3, i13, rectA4, i11, rectA5, r28, r29);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ei) it.next()).s(diVar);
        }
        this.F = r28;
    }

    public final void e(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.f8014f = new WeakReference(viewTreeObserver);
            viewTreeObserver.addOnScrollChangedListener(this);
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        if (this.f8013e == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            lg lgVar = new lg(this, 1);
            this.f8013e = lgVar;
            Context context = this.f8009a;
            ru0 ru0Var = u7.k.C.f33331z;
            synchronized (ru0Var) {
                if (ru0Var.f12520c) {
                    ((WeakHashMap) ru0Var.f12522e).put(lgVar, intentFilter);
                } else {
                    yl.a(context);
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Nc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                        context.registerReceiver(lgVar, intentFilter);
                    } else {
                        context.registerReceiver(lgVar, intentFilter, 4);
                    }
                }
            }
        }
        Application application = this.f8010b;
        if (application != null) {
            try {
                application.registerActivityLifecycleCallbacks(this.D);
            } catch (Exception e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Error registering activity lifecycle callbacks.", e10);
            }
        }
    }

    public final void f(View view) {
        try {
            WeakReference weakReference = this.f8014f;
            if (weakReference != null) {
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) weakReference.get();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this);
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
                this.f8014f = null;
            }
        } catch (Exception e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error while unregistering listeners from the last ViewTreeObserver.", e10);
        }
        try {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.removeOnScrollChangedListener(this);
                viewTreeObserver2.removeGlobalOnLayoutListener(this);
            }
        } catch (Exception e11) {
            int i10 = z7.z.f37050b;
            a8.m.d("Error while unregistering listeners from the ViewTreeObserver.", e11);
        }
        lg lgVar = this.f8013e;
        if (lgVar != null) {
            try {
                u7.k.C.f33331z.d(this.f8009a, lgVar);
            } catch (IllegalStateException e12) {
                int i11 = z7.z.f37050b;
                a8.m.d("Failed trying to unregister the receiver", e12);
            } catch (Exception e13) {
                u7.k.C.f33314h.d("ActiveViewUnit.stopScreenStatusMonitoring", e13);
            }
            this.f8013e = null;
        }
        Application application = this.f8010b;
        if (application != null) {
            try {
                application.unregisterActivityLifecycleCallbacks(this.D);
            } catch (Exception e14) {
                int i12 = z7.z.f37050b;
                a8.m.d("Error registering activity lifecycle callbacks.", e14);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        c(activity, 0);
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(activity, 4);
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        c(activity, 0);
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        c(activity, 0);
        d(3);
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        d(3);
        b();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        d(2);
        b();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        d(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.G = -1;
        e(view);
        d(3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.G = -1;
        d(3);
        b();
        f(view);
    }
}
