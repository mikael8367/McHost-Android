package com.mcdroid;

import af.t0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.a1;
import androidx.lifecycle.c1;
import b7.b;
import bf.c2;
import bf.e2;
import cf.n5;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.d;
import com.google.android.gms.internal.consent_sdk.z2;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.services.core.di.ServiceProvider;
import d.o;
import dagger.hilt.android.AndroidEntryPoint;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import ea.z;
import f0.r0;
import g.c;
import g4.x;
import gf.l1;
import gf.l2;
import gf.m1;
import gf.t1;
import gf.w1;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import l0.i1;
import lb.a;
import qf.c5;
import qf.c6;
import qf.e;
import qf.h5;
import qf.k0;
import s5.l;
import sg.i;
import t0.f;
import t1.b1;
import t1.n0;
import ue.c0;
import ue.e0;
import ue.k;
import ue.s;
import ue.t;
import ug.b2;
import vf.g;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@AndroidEntryPoint
public final class MainActivity extends o implements GeneratedComponentManagerHolder {
    public static final /* synthetic */ int F = 0;
    public c0 C;
    public final c D;
    public final c E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile ActivityComponentManager f18715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18716b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18717c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f18718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c2 f18719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h5 f18720f;

    public MainActivity() {
        addOnContextAvailableListener(new k(this));
        this.f18718d = new a1(d0.a(l2.class), new e0(this, 1), new e0(this, 0), new e0(this, 2));
        this.D = registerForActivityResult(new x(5), new l(this));
        this.E = registerForActivityResult(new x(4), new a(15));
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // d.o, androidx.lifecycle.j
    public final c1 getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.getActivityFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void h(int i4, l0.o oVar) throws Throwable {
        l0.o oVar2;
        oVar.X(763860031);
        if ((((oVar.i(this) ? 4 : 2) | i4) & 3) == 2 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            z.a(androidx.compose.foundation.layout.c.f1153a, null, f.b(oVar, -658145623, new t0(15, this, (Context) oVar.l(n0.f32617b))), oVar2, 3078, 6);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t(this, i4);
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManagerHolder
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ActivityComponentManager componentManager() {
        if (this.f18715a == null) {
            synchronized (this.f18716b) {
                try {
                    if (this.f18715a == null) {
                        this.f18715a = new ActivityComponentManager(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f18715a;
    }

    public final l2 j() {
        return (l2) this.f18718d.getValue();
    }

    public final void k(Bundle bundle) {
        super.onCreate(bundle);
        componentManager().initSavedStateHandleHolders();
    }

    public final void l() {
        super.onDestroy();
        componentManager().clearSavedStateHandleHolders();
    }

    public final void m(Intent intent) {
        String stringExtra;
        ag.c cVar = null;
        if (intent != null && (stringExtra = intent.getStringExtra("mchost_start_server_id")) != null) {
            intent.removeExtra("mchost_start_server_id");
            l2 l2VarJ = j();
            ug.e0.D(androidx.lifecycle.t0.j(l2VarJ), null, null, new w1(l2VarJ, stringExtra, cVar, 1), 3);
        }
        if (intent != null && intent.getBooleanExtra("mchost_open_time_offer", false)) {
            intent.removeExtra("mchost_open_time_offer");
            h1 h1Var = j().f22596o0;
            Boolean bool = Boolean.TRUE;
            h1Var.getClass();
            h1Var.k(null, bool);
        }
        if (intent == null || !intent.getBooleanExtra("mchost_open_shop", false)) {
            return;
        }
        intent.removeExtra("mchost_open_shop");
        h1 h1Var2 = c6.f30573a;
        Boolean bool2 = Boolean.TRUE;
        h1Var2.getClass();
        h1Var2.k(null, bool2);
    }

    @Override // d.o, t2.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        String strB;
        k(bundle);
        h1 h1Var = e2.f2422a;
        Intent intent = getIntent();
        ag.c cVar = null;
        Uri data = intent != null ? intent.getData() : null;
        if (data != null && (string = data.toString()) != null && (strB = e2.b(string)) != null) {
            h1 h1Var2 = e2.f2422a;
            h1Var2.getClass();
            h1Var2.k(null, strB);
        }
        i iVar = k0.f30762a;
        byte b10 = 0;
        String string2 = getApplicationContext().getSharedPreferences("invite_referrer", 0).getString(ServiceProvider.NAMED_REMOTE, null);
        if (string2 != null) {
            getApplicationContext().getSharedPreferences("invite_referrer", 0).edit().remove(ServiceProvider.NAMED_REMOTE).apply();
        } else {
            string2 = null;
        }
        if (string2 != null) {
            h1 h1Var3 = e2.f2422a;
            h1Var3.getClass();
            h1Var3.k(null, string2);
        }
        int i4 = 3;
        ug.e0.D(androidx.lifecycle.t0.h(this), null, null, new ue.d0(this, cVar, 1), 3);
        int i10 = 2;
        ug.e0.D(androidx.lifecycle.t0.h(this), null, null, new ue.d0(this, cVar, i10), 3);
        l2 l2VarJ = j();
        Context context = l2VarJ.f22556a;
        if (!l2VarJ.B) {
            context.bindService(new Intent(context, (Class<?>) ServerService.class), l2VarJ.G1, 1);
        }
        m(getIntent());
        j().D1 = new s(this, b10);
        ug.e0.D(androidx.lifecycle.t0.h(this), null, null, new ue.d0(this, cVar, i4), 3);
        b1 b1Var = new b1(this);
        setContentView(b1Var);
        if (((Boolean) ff.f.f21757f.f36175a.getValue()).booleanValue() && !e.f30601f && !e.f30600e) {
            e.f30601f = true;
            z2 z2Var = (z2) ((b7) d.f(this).f15914h).zzb();
            z2Var.c(this, new zb.d(24), new b(z2Var, 26), new a(4));
        }
        b1Var.setContent(new t0.a(557791520, new t(this, i10, b10), true));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        c0 c0Var = this.C;
        if (c0Var != null) {
            c0Var.a();
        }
        this.C = null;
        l();
        l2 l2VarJ = j();
        if (l2VarJ.B) {
            l2VarJ.f22556a.unbindService(l2VarJ.G1);
            l2VarJ.B = false;
            l2VarJ.A = null;
            b2 b2Var = l2VarJ.f22620w1;
            if (b2Var != null) {
                b2Var.cancel(null);
            }
        }
    }

    @Override // d.o, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String string;
        String strB;
        m.f(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        h1 h1Var = e2.f2422a;
        Uri data = intent.getData();
        if (data != null && (string = data.toString()) != null && (strB = e2.b(string)) != null) {
            h1 h1Var2 = e2.f2422a;
            h1Var2.getClass();
            h1Var2.k(null, strB);
        }
        m(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        h5 h5Var = this.f18720f;
        if (h5Var == null) {
            m.l("rewardedAdHelper");
            throw null;
        }
        h5Var.e(new c5(h5Var, 0));
        c2 c2Var = this.f18719e;
        if (c2Var == null) {
            m.l("remoteHost");
            throw null;
        }
        c2Var.f2376l = false;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            qf.t.s(this);
        } catch (Throwable th2) {
            n5.i(th2);
        }
        c2 c2Var = this.f18719e;
        ag.c cVar = null;
        if (c2Var == null) {
            m.l("remoteHost");
            throw null;
        }
        c2Var.f2376l = true;
        c2Var.l();
        c2Var.p(false);
        h5 h5Var = this.f18720f;
        if (h5Var == null) {
            m.l("rewardedAdHelper");
            throw null;
        }
        h5Var.e(new c5(h5Var, 1));
        l2 l2VarJ = j();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        g gVar = l2VarJ.f22629z1;
        if (gVar != null) {
            xe.g gVar2 = (xe.g) gVar.f34445a;
            long jLongValue = ((Number) gVar.f34446b).longValue();
            l2VarJ.f22629z1 = null;
            if (jElapsedRealtime - jLongValue < 600000) {
                ug.e0.D(androidx.lifecycle.t0.j(l2VarJ), null, null, new l1(l2VarJ, gVar2, cVar, 2), 3);
            }
        }
        long j = l2VarJ.f22604r;
        if (jElapsedRealtime - j > DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS || j == 0) {
            l2VarJ.f22604r = jElapsedRealtime;
            ug.e0.D(androidx.lifecycle.t0.j(l2VarJ), null, null, new m1(l2VarJ, cVar, 3), 3);
        }
        long j10 = l2VarJ.V0;
        if (j10 > 0) {
            ug.e0.D(androidx.lifecycle.t0.j(l2VarJ), null, null, new r0(l2VarJ, j10, cVar, 1), 3);
        }
        int i4 = l2VarJ.E1;
        long j11 = l2VarJ.F1;
        if (!((Boolean) l2VarJ.C0.getValue()).booleanValue() || j11 <= 0) {
            return;
        }
        ug.e0.D(androidx.lifecycle.t0.j(l2VarJ), null, null, new t1(l2VarJ, i4, j11, null), 3);
    }
}
