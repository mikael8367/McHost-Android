package com.unity3d.ads.core.domain;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import cf.n5;
import com.unity3d.ads.core.log.Logger;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.m;
import vf.r;
import wg.t;
import wg.u;
import xg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetLifecycleFlow {
    private final Context applicationContext;
    private final Logger logger;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2", f = "AndroidGetLifecycleFlow.kt", l = {77}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$emit(u uVar, AndroidGetLifecycleFlow androidGetLifecycleFlow, LifecycleEvent lifecycleEvent) {
            try {
                ((t) uVar).f(lifecycleEvent);
            } catch (Throwable th2) {
                Logger.DefaultImpls.error$default(androidGetLifecycleFlow.logger, "Unity Ads failed to observe the activity lifecycle: ".concat(th2.getClass().getName()), null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r invokeSuspend$lambda$0(AndroidGetLifecycleFlow androidGetLifecycleFlow, AndroidGetLifecycleFlow$invoke$2$listener$1 androidGetLifecycleFlow$invoke$2$listener$1) {
            ((Application) androidGetLifecycleFlow.applicationContext).unregisterActivityLifecycleCallbacks(androidGetLifecycleFlow$invoke$2$listener$1);
            return r.f34459a;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = AndroidGetLifecycleFlow.this.new AnonymousClass2(cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                final u uVar = (u) this.L$0;
                final AndroidGetLifecycleFlow androidGetLifecycleFlow = AndroidGetLifecycleFlow.this;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.unity3d.ads.core.domain.AndroidGetLifecycleFlow$invoke$2$listener$1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Created(new WeakReference(activity), bundle));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Destroyed(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Paused(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Resumed(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        m.f(activity, "activity");
                        m.f(bundle, "bundle");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.SaveInstanceState(new WeakReference(activity), bundle));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Started(new WeakReference(activity)));
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                        m.f(activity, "activity");
                        AndroidGetLifecycleFlow.AnonymousClass2.invokeSuspend$emit(uVar, androidGetLifecycleFlow, new LifecycleEvent.Stopped(new WeakReference(activity)));
                    }
                };
                ((Application) AndroidGetLifecycleFlow.this.applicationContext).registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                b bVar = new b(0, AndroidGetLifecycleFlow.this, activityLifecycleCallbacks);
                this.label = 1;
                if (d9.a.d(uVar, bVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(u uVar, ag.c cVar) {
            return ((AnonymousClass2) create(uVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidGetLifecycleFlow(Context applicationContext, Logger logger) {
        m.f(applicationContext, "applicationContext");
        m.f(logger, "logger");
        this.applicationContext = applicationContext;
        this.logger = logger;
    }

    public final xg.g invoke() {
        if (this.applicationContext instanceof Application) {
            return k.g(k.j(new AnonymousClass2(null)), Integer.MAX_VALUE);
        }
        throw new IllegalArgumentException("Application context is required");
    }
}
