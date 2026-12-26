package com.mcdroid;

import a8.g;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import bh.d;
import bh.e;
import cf.l5;
import cf.n5;
import cf.w;
import com.mcdroid.MCDroidApp;
import com.unity3d.services.core.di.ServiceProvider;
import dagger.hilt.android.HiltAndroidApp;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;
import oj.a;
import qf.c;
import qf.k0;
import qf.q0;
import qf.w4;
import s5.r;
import sg.i;
import ue.f;
import ue.m;
import ug.e0;
import ug.p0;
import vf.h;
import w6.b;
import xg.h1;
import ze.m0;
import ze.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@HiltAndroidApp
public class MCDroidApp extends Application implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f18711d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18712a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ApplicationComponentManager f18713b = new ApplicationComponentManager(new a(this, 12));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f18714c;

    public final void a() {
        if (!this.f18712a) {
            this.f18712a = true;
            m mVar = (m) this.f18713b.generatedComponent();
            ((MCDroidApp) UnsafeCasts.unsafeCast(this)).f18714c = (u) ((f) mVar).f33448d.get();
        }
        super.onCreate();
    }

    @Override // dagger.hilt.internal.GeneratedComponentManagerHolder
    public final GeneratedComponentManager componentManager() {
        return this.f18713b;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return this.f18713b.generatedComponent();
    }

    @Override // android.app.Application
    public final void onCreate() {
        Object objI;
        a();
        c.f30553c = getApplicationContext();
        i iVar = k0.f30762a;
        final int i4 = 0;
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("invite_referrer", 0);
        ag.c cVar = null;
        if (!sharedPreferences.getBoolean("checked", false)) {
            try {
                Context applicationContext = getApplicationContext();
                if (applicationContext == null) {
                    throw new IllegalArgumentException("Please provide a valid Context.");
                }
                objI = new b(applicationContext);
                if (objI instanceof h) {
                    objI = null;
                }
                w6.a aVar = (w6.a) objI;
                if (aVar != null) {
                    try {
                        aVar.c(new com.google.android.gms.internal.p000firebaseauthapi.f(aVar, sharedPreferences));
                    } catch (Throwable th2) {
                        n5.i(th2);
                    }
                }
            } catch (Throwable th3) {
                objI = n5.i(th3);
            }
        }
        g gVar = ff.f.f21752a;
        Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.m.e(applicationContext2, "getApplicationContext(...)");
        ff.f.f21753b = applicationContext2;
        h1 h1Var = ff.f.f21756e;
        final int i10 = 1;
        Boolean boolValueOf = Boolean.valueOf((ff.f.i().contains("usage") || ff.f.i().contains(ServiceProvider.DIAGNOSTICS_EVENT_SENDER)) ? false : true);
        h1Var.getClass();
        h1Var.k(null, boolValueOf);
        ff.f.c(new ff.h(ff.f.i().getBoolean("usage", false), ff.f.i().getBoolean(ServiceProvider.DIAGNOSTICS_EVENT_SENDER, false)), false);
        r.p("run-marker", new kg.a(this) { // from class: ue.l

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MCDroidApp f33491b;

            {
                this.f33491b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                int i11 = i4;
                vf.r rVar = vf.r.f34459a;
                MCDroidApp mCDroidApp = this.f33491b;
                switch (i11) {
                    case 0:
                        int i12 = MCDroidApp.f18711d;
                        try {
                            ze.k0 k0VarE = m0.f37386a.e(mCDroidApp);
                            if (k0VarE != null) {
                                w4.a(w4.f31098a, mCDroidApp, k0VarE);
                            }
                        } catch (Throwable th4) {
                            n5.i(th4);
                        }
                        break;
                    default:
                        int i13 = MCDroidApp.f18711d;
                        try {
                            qf.t.q(mCDroidApp);
                        } catch (Throwable th5) {
                            n5.i(th5);
                        }
                        break;
                }
                return rVar;
                return rVar;
            }
        });
        try {
            u uVar = this.f18714c;
            if (uVar == null) {
                kotlin.jvm.internal.m.l(ServiceProvider.DIAGNOSTICS_EVENT_SENDER);
                throw null;
            }
            uVar.q();
            l5.c(this, w.JRE25);
            r.p("eula-migration", new kg.a(this) { // from class: ue.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MCDroidApp f33491b;

                {
                    this.f33491b = this;
                }

                @Override // kg.a
                public final Object invoke() {
                    int i11 = i10;
                    vf.r rVar = vf.r.f34459a;
                    MCDroidApp mCDroidApp = this.f33491b;
                    switch (i11) {
                        case 0:
                            int i12 = MCDroidApp.f18711d;
                            try {
                                ze.k0 k0VarE = m0.f37386a.e(mCDroidApp);
                                if (k0VarE != null) {
                                    w4.a(w4.f31098a, mCDroidApp, k0VarE);
                                }
                            } catch (Throwable th4) {
                                n5.i(th4);
                            }
                            break;
                        default:
                            int i13 = MCDroidApp.f18711d;
                            try {
                                qf.t.q(mCDroidApp);
                            } catch (Throwable th5) {
                                n5.i(th5);
                            }
                            break;
                    }
                    return rVar;
                    return rVar;
                }
            });
            e eVar = p0.f33590a;
            e0.D(e0.b(d.f2868b.plus(e0.e())), null, null, new q0(this, cVar, 8), 3);
        } catch (Throwable th4) {
            n5.i(th4);
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        Log.e("McHost", "CRITICAL: System is running out of memory!");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        if (i4 >= 60) {
            Log.w("McHost", "System memory pressure: level " + i4 + '.');
        }
    }
}
