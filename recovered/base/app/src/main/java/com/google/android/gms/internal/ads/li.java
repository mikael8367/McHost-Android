package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.ads.MobileAds;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class li implements Application.ActivityLifecycleCallbacks {
    public g D;
    public long F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f10228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f10229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10230c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f10231d = new AtomicBoolean(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10232e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f10233f = new ArrayList();
    public final ArrayList C = new ArrayList();
    public boolean E = false;

    public final void a(Activity activity) {
        synchronized (this.f10230c) {
            try {
                if (!activity.getClass().getName().startsWith(MobileAds.ERROR_DOMAIN)) {
                    this.f10228a = activity;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        synchronized (this.f10230c) {
            try {
                Activity activity2 = this.f10228a;
                if (activity2 == null) {
                    return;
                }
                if (activity2.equals(activity)) {
                    this.f10228a = null;
                }
                ArrayList arrayList = this.C;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    try {
                        ((ce0) obj).d();
                    } catch (Exception e10) {
                        u7.k.C.f33314h.d("AppActivityTracker.ActivityListener.onActivityDestroyed", e10);
                        int i10 = z7.z.f37050b;
                        a8.m.d("", e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        a(activity);
        synchronized (this.f10230c) {
            ArrayList arrayList = this.C;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                try {
                    ((ce0) obj).c();
                } catch (Exception e10) {
                    u7.k.C.f33314h.d("AppActivityTracker.ActivityListener.onActivityPaused", e10);
                    int i10 = z7.z.f37050b;
                    a8.m.d("", e10);
                }
            }
        }
        this.f10232e = true;
        g gVar = this.D;
        if (gVar != null) {
            z7.d0.f36977l.removeCallbacks(gVar);
        }
        z7.a0 a0Var = z7.d0.f36977l;
        g gVar2 = new g(this, 10);
        this.D = gVar2;
        a0Var.postDelayed(gVar2, this.F);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(activity);
        int i4 = 0;
        this.f10232e = false;
        boolean andSet = this.f10231d.getAndSet(true);
        g gVar = this.D;
        if (gVar != null) {
            z7.d0.f36977l.removeCallbacks(gVar);
        }
        synchronized (this.f10230c) {
            ArrayList arrayList = this.C;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                try {
                    ((ce0) obj).b();
                } catch (Exception e10) {
                    u7.k.C.f33314h.d("AppActivityTracker.ActivityListener.onActivityResumed", e10);
                    int i11 = z7.z.f37050b;
                    a8.m.d("", e10);
                }
            }
            if (andSet) {
                int i12 = z7.z.f37050b;
                a8.m.a("App is still foreground.");
            } else {
                ArrayList arrayList2 = this.f10233f;
                int size2 = arrayList2.size();
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    try {
                        ((mi) obj2).M(true);
                    } catch (Exception e11) {
                        int i13 = z7.z.f37050b;
                        a8.m.d("", e11);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
