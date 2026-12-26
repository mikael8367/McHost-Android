package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k10 extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, u00 {

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ int f9610z0 = 0;
    public final u0.m C;
    public final DisplayMetrics D;
    public final float E;
    public hq0 F;
    public jq0 G;
    public boolean H;
    public boolean I;
    public o10 J;
    public y7.d K;
    public ti0 L;
    public si0 M;
    public y0 N;
    public final String O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Boolean T;
    public boolean U;
    public final String V;
    public m10 W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u10 f9611a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f9612a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qf f9613b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f9614b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tq0 f9615c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public wn f9616c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nm f9617d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public zc0 f9618d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.a f9619e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ui f9620e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u7.g f9621f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f9622f0;
    public int g0;
    public bm h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final bm f9623i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public bm f9624j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final oa0 f9625k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f9626l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public y7.d f9627m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f9628n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final z7.y f9629o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f9630p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f9631q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f9632r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f9633s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f9634t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public HashMap f9635u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final WindowManager f9636v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final pj f9637w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f9638x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final AtomicBoolean f9639y0;

    public k10(u10 u10Var, y0 y0Var, String str, boolean z2, qf qfVar, nm nmVar, a8.a aVar, u7.g gVar, u0.m mVar, pj pjVar, hq0 hq0Var, jq0 jq0Var, tq0 tq0Var) {
        jq0 jq0Var2;
        String str2;
        super(u10Var);
        boolean z8 = false;
        this.H = false;
        this.I = false;
        this.U = true;
        this.V = "";
        this.f9630p0 = -1;
        this.f9631q0 = -1;
        this.f9632r0 = -1;
        this.f9633s0 = -1;
        this.f9634t0 = -1;
        this.f9639y0 = new AtomicBoolean(false);
        this.f9611a = u10Var;
        this.N = y0Var;
        this.O = str;
        this.R = z2;
        this.f9613b = qfVar;
        this.f9615c = tq0Var;
        this.f9617d = nmVar;
        this.f9619e = aVar;
        this.f9621f = gVar;
        this.C = mVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f9636v0 = windowManager;
        z7.d0 d0Var = u7.k.C.f33309c;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.D = displayMetrics;
        this.E = displayMetrics.density;
        this.f9637w0 = pjVar;
        this.F = hq0Var;
        this.G = jq0Var;
        this.f9629o0 = new z7.y(u10Var.f13408a, this, this);
        this.f9638x0 = false;
        setBackgroundColor(0);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15253vd)).booleanValue()) {
            setSoundEffectsEnabled(false);
        }
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to enable Javascript.", e10);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        ul ulVar = yl.f15237ud;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        if (((Boolean) rVar.f34169c.a(yl.f15091lf)).booleanValue()) {
            settings.setGeolocationEnabled(false);
        }
        u7.k kVar = u7.k.C;
        settings.setUserAgentString(kVar.f33309c.E(u10Var, aVar.f274a));
        Context context = getContext();
        we.c.q(context, new a6.u(21, settings, context, z8));
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        z();
        addJavascriptInterface(new n10(this, new ry0(this, 13)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        oa0 oa0Var = this.f9625k0;
        if (oa0Var != null) {
            dm dmVar = (dm) oa0Var.f11259c;
            com.google.android.gms.internal.consent_sdk.d dVarA = kVar.f33314h.a();
            if (dVarA != null) {
                ((ArrayBlockingQueue) dVarA.f15907a).offer(dmVar);
            }
        }
        dm dmVar2 = new dm(this.O);
        oa0 oa0Var2 = new oa0(dmVar2);
        this.f9625k0 = oa0Var2;
        synchronized (dmVar2.f7322c) {
        }
        if (((Boolean) rVar.f34169c.a(yl.J2)).booleanValue() && (jq0Var2 = this.G) != null && (str2 = jq0Var2.f9467b) != null) {
            dmVar2.c("gqi", str2);
        }
        bm bmVarD = dm.d();
        this.f9623i0 = bmVarD;
        ((HashMap) oa0Var2.f11258b).put("native:view_create", bmVarD);
        Context contextCreatePackageContext = null;
        this.f9624j0 = null;
        this.h0 = null;
        if (b4.s.f1982b == null) {
            b4.s.f1982b = new b4.s();
        }
        b4.s sVar = b4.s.f1982b;
        sVar.getClass();
        z7.z.k("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(u10Var);
        if (!defaultUserAgent.equals(sVar.f1983a)) {
            int i10 = v8.i.f34215e;
            try {
                contextCreatePackageContext = u10Var.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (contextCreatePackageContext == null) {
                u10Var.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(u10Var)).apply();
            }
            sVar.f1983a = defaultUserAgent;
        }
        z7.z.k("User agent is updated.");
        kVar.f33314h.f7773k.incrementAndGet();
    }

    public final synchronized void A() {
        if (this.f9628n0) {
            return;
        }
        this.f9628n0 = true;
        u7.k.C.f33314h.f7773k.decrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void A0(boolean z2) {
        y7.d dVar;
        int i4 = this.f9622f0 + (true != z2 ? -1 : 1);
        this.f9622f0 = i4;
        if (i4 > 0 || (dVar = this.K) == null) {
            return;
        }
        synchronized (dVar.K) {
            try {
                dVar.N = true;
                x9.h3 h3Var = dVar.M;
                if (h3Var != null) {
                    z7.a0 a0Var = z7.d0.f36977l;
                    a0Var.removeCallbacks(h3Var);
                    a0Var.post(dVar.M);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void B0(m10 m10Var) {
        if (this.W == null) {
            this.W = m10Var;
        } else {
            int i4 = z7.z.f37050b;
            a8.m.c("Attempt to create multiple AdWebViewVideoControllers.");
        }
    }

    public final synchronized void C() {
        try {
            HashMap map = this.f9635u0;
            if (map != null) {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((yz) it.next()).a();
                }
            }
            this.f9635u0 = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void C0(String str, tp tpVar) {
        o10 o10Var = this.J;
        if (o10Var != null) {
            o10Var.c(str, tpVar);
        }
    }

    public final void D(boolean z2) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        c("onAdVisibilityChanged", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void D0(y7.e eVar, boolean z2, boolean z8, String str) {
        this.J.C(eVar, z2, z8, str);
    }

    public final void E() {
        ul ulVar = yl.f15306yg;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && this.f9639y0.compareAndSet(false, true)) {
            long jLongValue = ((Long) rVar.f34169c.a(yl.f15321zg)).longValue();
            if (jLongValue > 0) {
                z7.d0.f36977l.postDelayed(new j10(this), jLongValue);
            } else {
                c0();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void E0() {
        r41.l((dm) this.f9625k0.f11259c, this.f9623i0, "aeh2");
        HashMap map = new HashMap(1);
        map.put("version", this.f9619e.f274a);
        c("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void F0(boolean z2, int i4, String str, boolean z8, boolean z10) {
        o10 o10Var = this.J;
        f10 f10Var = o10Var.f11094a;
        boolean zW0 = f10Var.f7826a.w0();
        boolean zS = o10.s(zW0, f10Var);
        boolean z11 = true;
        if (!zS && z8) {
            z11 = false;
        }
        v7.a aVar = zS ? null : o10Var.f11102e;
        z00 z00Var = zW0 ? null : new z00(f10Var, o10Var.f11103f);
        kp kpVar = o10Var.E;
        oi0 oi0Var = null;
        lp lpVar = o10Var.F;
        boolean z12 = z11;
        z00 z00Var2 = z00Var;
        y7.c cVar = o10Var.Q;
        a8.a aVar2 = f10Var.f7826a.f9619e;
        v90 v90Var = z12 ? null : o10Var.G;
        if (o10.p(f10Var)) {
            oi0Var = o10Var.f11099c0;
        }
        o10Var.b(new AdOverlayInfoParcel(aVar, z00Var2, kpVar, lpVar, cVar, f10Var, z2, i4, str, aVar2, v90Var, oi0Var, z10));
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void G0() {
        setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final qf H0() {
        return this.f9613b;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final n8 I0() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void K0(int i4) {
        bm bmVar = this.f9623i0;
        oa0 oa0Var = this.f9625k0;
        if (i4 == 0) {
            r41.l((dm) oa0Var.f11259c, bmVar, "aebb2");
        }
        r41.l((dm) oa0Var.f11259c, bmVar, "aeh2");
        oa0Var.getClass();
        ((dm) oa0Var.f11259c).c("close_type", String.valueOf(i4));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i4));
        map.put("version", this.f9619e.f274a);
        c("onhide", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final Context L() {
        return this.f9611a.f13410c;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final boolean L0() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void M0(String str, wy0 wy0Var) {
        o10 o10Var = this.J;
        if (o10Var != null) {
            synchronized (o10Var.f11100d) {
                try {
                    List<tp> list = (List) o10Var.f11098c.get(str);
                    if (list == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (tp tpVar : list) {
                        if (tpVar instanceof cr) {
                            if (((cr) tpVar).f6976a.equals((tp) wy0Var.f14356b)) {
                                arrayList.add(tpVar);
                            }
                        }
                    }
                    list.removeAll(arrayList);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final tq0 N() {
        return this.f9615c;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void N0(boolean z2) {
        this.J.f11095a0 = z2;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized yz O(String str) {
        HashMap map = this.f9635u0;
        if (map == null) {
            return null;
        }
        return (yz) map.get(str);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized boolean O0() {
        return this.f9622f0 > 0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final /* synthetic */ o10 P() {
        return this.J;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void P0(boolean z2, long j) {
        HashMap map = new HashMap(2);
        map.put("success", true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        map.put("duration", Long.toString(j));
        c("onCacheAccessComplete", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void Q(boolean z2, int i4, String str, String str2, boolean z8) {
        o10 o10Var = this.J;
        f10 f10Var = o10Var.f11094a;
        boolean zW0 = f10Var.f7826a.w0();
        boolean zS = o10.s(zW0, f10Var);
        boolean z10 = true;
        if (!zS && z8) {
            z10 = false;
        }
        v7.a aVar = zS ? null : o10Var.f11102e;
        z00 z00Var = zW0 ? null : new z00(f10Var, o10Var.f11103f);
        kp kpVar = o10Var.E;
        oi0 oi0Var = null;
        lp lpVar = o10Var.F;
        boolean z11 = z10;
        z00 z00Var2 = z00Var;
        y7.c cVar = o10Var.Q;
        a8.a aVar2 = f10Var.f7826a.f9619e;
        v90 v90Var = z11 ? null : o10Var.G;
        if (o10.p(f10Var)) {
            oi0Var = o10Var.f11099c0;
        }
        o10Var.b(new AdOverlayInfoParcel(aVar, z00Var2, kpVar, lpVar, cVar, f10Var, z2, i4, str, str2, aVar2, v90Var, oi0Var));
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized wn Q0() {
        return this.f9616c0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void R(int i4) {
        y7.d dVar = this.K;
        if (dVar != null) {
            dVar.v(i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void R0() {
        this.f9638x0 = true;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void S(zc0 zc0Var) {
        this.f9618d0 = zc0Var;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void S0() {
        boolean z2;
        HashMap map = new HashMap(3);
        u7.k kVar = u7.k.C;
        z7.a aVar = kVar.f33315i;
        synchronized (aVar) {
            z2 = aVar.f36937a;
        }
        map.put("app_muted", String.valueOf(z2));
        map.put("app_volume", String.valueOf(kVar.f33315i.a()));
        map.put("device_volume", String.valueOf(z7.a.b(getContext())));
        c("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void T(si0 si0Var) {
        this.M = si0Var;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void T0(boolean z2) {
        try {
            boolean z8 = this.R;
            this.R = z2;
            z();
            if (z2 != z8) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.K0)).booleanValue()) {
                    if (!this.N.b()) {
                    }
                }
                try {
                    e("onStateChanged", new JSONObject().put("state", true != z2 ? BuildConfig.FLAVOR : "expanded"));
                } catch (JSONException e10) {
                    int i4 = z7.z.f37050b;
                    a8.m.d("Error occurred while dispatching state change.", e10);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void U(String str, String str2) {
        o10 o10Var = this.J;
        oi0 oi0Var = o10Var.f11099c0;
        f10 f10Var = o10Var.f11094a;
        o10Var.b(new AdOverlayInfoParcel(f10Var, f10Var.f7826a.f9619e, str, str2, oi0Var));
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized boolean U0() {
        return this.U;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized boolean V() {
        return this.Q;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void V0(boolean z2) {
        this.U = z2;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void W(y7.d dVar) {
        this.f9627m0 = dVar;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void W0(hq0 hq0Var, jq0 jq0Var) {
        this.F = hq0Var;
        this.G = jq0Var;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void X(ui uiVar) {
        this.f9620e0 = uiVar;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized boolean X0() {
        return this.P;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void Y(wn wnVar) {
        this.f9616c0 = wnVar;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final oa0 a() {
        return this.f9625k0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ArrayList a0() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void b(String str, JSONObject jSONObject) {
        zzc(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final int b0() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.ar
    public final void c(String str, Map map) {
        try {
            e(str, v7.p.f34156g.f34157a.k(map));
        } catch (JSONException unused) {
            int i4 = z7.z.f37050b;
            a8.m.f("Could not convert parameters to JSON.");
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void c0() {
        if (this.h0 == null) {
            oa0 oa0Var = this.f9625k0;
            r41.l((dm) oa0Var.f11259c, this.f9623i0, "aes2");
            bm bmVarD = dm.d();
            this.h0 = bmVarD;
            ((HashMap) oa0Var.f11258b).put("native:view_show", bmVarD);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f9619e.f274a);
        c("onshow", map);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void d() {
        zc0 zc0Var = this.f9618d0;
        if (zc0Var != null) {
            z7.d0.f36977l.post(new g40(zc0Var, 10));
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void d0(ti0 ti0Var) {
        this.L = ti0Var;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final synchronized void destroy() {
        View decorView;
        try {
            oa0 oa0Var = this.f9625k0;
            if (oa0Var != null) {
                dm dmVar = (dm) oa0Var.f11259c;
                com.google.android.gms.internal.consent_sdk.d dVarA = u7.k.C.f33314h.a();
                if (dVarA != null) {
                    ((ArrayBlockingQueue) dVarA.f15907a).offer(dmVar);
                }
            }
            z7.y yVar = this.f9629o0;
            yVar.f37048e = false;
            Activity activity = yVar.f37045b;
            if (activity != null && yVar.f37046c) {
                k10 k10Var = yVar.f37049f;
                Window window = activity.getWindow();
                ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(k10Var);
                }
                yVar.f37046c = false;
            }
            y7.d dVar = this.K;
            if (dVar != null) {
                dVar.c();
                this.K.J();
                this.K = null;
            }
            this.L = null;
            this.M = null;
            this.J.f();
            this.f9620e0 = null;
            this.f9621f = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.Q) {
                return;
            }
            u7.k.C.A.a(this);
            C();
            this.Q = true;
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15318zc)).booleanValue()) {
                z7.z.k("Destroying the WebView immediately...");
                h();
                return;
            }
            Activity activity2 = this.f9611a.f13408a;
            if (activity2 != null && activity2.isDestroyed()) {
                z7.z.k("Destroying the WebView immediately...");
                h();
            } else {
                z7.z.k("Initiating WebView self destruct sequence in 3...");
                z7.z.k("Loading blank page in WebView, 2...");
                y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ar
    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder sbL = a4.a.l("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        String string = sbL.toString();
        int i4 = z7.z.f37050b;
        a8.m.a("Dispatching AFMA event: ".concat(string));
        j(sbL.toString());
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized ui e0() {
        return this.f9620e0;
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (V()) {
            int i4 = z7.z.f37050b;
            a8.m.i("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Ac)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
            super.evaluateJavascript(str, valueCallback);
        } else {
            ky.f9968f.k(new s1(4, this, str, valueCallback));
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void f0(y0 y0Var) {
        this.N = y0Var;
        requestLayout();
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.Q) {
                        this.J.f();
                        u7.k.C.A.a(this);
                        C();
                        A();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            super.finalize();
        } catch (Throwable th3) {
            super.finalize();
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void g0(String str, yz yzVar) {
        try {
            if (this.f9635u0 == null) {
                this.f9635u0 = new HashMap();
            }
            this.f9635u0.put(str, yzVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void h() {
        z7.z.k("Destroying WebView!");
        A();
        z7.d0.f36977l.post(new g10(this, 0));
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final ListenableFuture h0() {
        nm nmVar = this.f9617d;
        return nmVar == null ? na1.f10830b : (ga1) r41.R(ga1.s(na1.f10830b), ((Long) bn.f6606c.o()).longValue(), TimeUnit.MILLISECONDS, nmVar.f10937c);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r10.f9634t0 != r9) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.k10.i():boolean");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x003a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0041 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #4 {, blocks: (B:33:0x003b, B:35:0x0041, B:40:0x0048), top: B:74:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0048 A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:33:0x003b, B:35:0x0041, B:40:0x0048), top: B:74:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0053  */
    /* JADX WARN: Code duplicated, block: B:49:0x0060 A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #2 {, blocks: (B:47:0x005a, B:49:0x0060, B:54:0x0067), top: B:69:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0067 A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:47:0x005a, B:49:0x0060, B:54:0x0067), top: B:69:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void j(String str) {
        Boolean bool;
        Boolean bool2;
        String strConcat;
        Boolean bool3;
        synchronized (this) {
            bool = this.T;
        }
        if (bool == null) {
            synchronized (this) {
                ey eyVar = u7.k.C.f33314h;
                synchronized (eyVar.f7764a) {
                    bool3 = eyVar.j;
                }
                this.T = bool3;
                if (bool3 == null) {
                    try {
                        evaluateJavascript("(function(){})()", null);
                        l(Boolean.TRUE);
                    } catch (IllegalStateException unused) {
                        l(Boolean.FALSE);
                    }
                }
            }
            if (bool2.booleanValue()) {
                synchronized (this) {
                    if (V()) {
                        int i4 = z7.z.f37050b;
                        a8.m.f("#004 The webview is destroyed. Ignoring action.");
                    } else {
                        evaluateJavascript(str, null);
                    }
                }
                return;
            }
            strConcat = "javascript:".concat(str);
            synchronized (this) {
                if (V()) {
                    int i10 = z7.z.f37050b;
                    a8.m.f("#004 The webview is destroyed. Ignoring action.");
                } else {
                    loadUrl(strConcat);
                }
            }
        }
        synchronized (this) {
            bool2 = this.T;
            if (bool2.booleanValue()) {
                synchronized (this) {
                    if (V()) {
                        evaluateJavascript(str, null);
                    } else {
                        int i11 = z7.z.f37050b;
                        a8.m.f("#004 The webview is destroyed. Ignoring action.");
                    }
                    return;
                }
            }
            strConcat = "javascript:".concat(str);
            synchronized (this) {
                if (V()) {
                    loadUrl(strConcat);
                } else {
                    int i12 = z7.z.f37050b;
                    a8.m.f("#004 The webview is destroyed. Ignoring action.");
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void j0(boolean z2) {
        boolean z8;
        y7.d dVar = this.K;
        if (dVar == null) {
            this.P = z2;
            return;
        }
        o10 o10Var = this.J;
        synchronized (o10Var.f11100d) {
            z8 = o10Var.M;
        }
        dVar.m4(z8, z2);
    }

    @Override // u7.g
    public final synchronized void k() {
        u7.g gVar = this.f9621f;
        if (gVar != null) {
            gVar.k();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void k0(int i4, boolean z2) {
        if (z2) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        y7.d dVar = this.K;
        if (dVar != null) {
            dVar.n4(i4, z2);
        }
    }

    public final void l(Boolean bool) {
        synchronized (this) {
            this.T = bool;
        }
        ey eyVar = u7.k.C.f33314h;
        synchronized (eyVar.f7764a) {
            eyVar.j = bool;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized y7.d l0() {
        return this.K;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!V()) {
            super.loadData(str, str2, str3);
        } else {
            int i4 = z7.z.f37050b;
            a8.m.f("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) throws Throwable {
        try {
            try {
                if (!V()) {
                    super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } else {
                    int i4 = z7.z.f37050b;
                    a8.m.f("#004 The webview is destroyed. Ignoring action.");
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final synchronized void loadUrl(String str) {
        if (V()) {
            int i4 = z7.z.f37050b;
            a8.m.f("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            z7.d0.f36977l.post(new ka1(14, this, str));
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("AdWebViewImpl.loadUrl", th2);
            int i10 = z7.z.f37050b;
            a8.m.g("Could not call loadUrl. ", th2);
        }
    }

    @Override // u7.g
    public final synchronized void n() {
        u7.g gVar = this.f9621f;
        if (gVar != null) {
            gVar.n();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final jq0 n0() {
        return this.G;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final int o() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void o0() {
        z7.z.k("Cannot add text view to inner AdWebView");
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            boolean z2 = true;
            if (!V()) {
                z7.y yVar = this.f9629o0;
                yVar.f37047d = true;
                if (yVar.f37048e) {
                    yVar.a();
                }
            }
            if (this.f9638x0) {
                onResume();
                this.f9638x0 = false;
            }
            boolean z8 = this.f9612a0;
            o10 o10Var = this.J;
            if (o10Var == null || !o10Var.y()) {
                z2 = z8;
            } else {
                if (!this.f9614b0) {
                    synchronized (this.J.f11100d) {
                    }
                    synchronized (this.J.f11100d) {
                    }
                    this.f9614b0 = true;
                }
                i();
            }
            D(z2);
            if (z2) {
                E();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        o10 o10Var;
        View decorView;
        synchronized (this) {
            try {
                if (!V()) {
                    z7.y yVar = this.f9629o0;
                    yVar.f37047d = false;
                    Activity activity = yVar.f37045b;
                    if (activity != null && yVar.f37046c) {
                        k10 k10Var = yVar.f37049f;
                        Window window = activity.getWindow();
                        ViewTreeObserver viewTreeObserver = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            viewTreeObserver.removeOnGlobalLayoutListener(k10Var);
                        }
                        yVar.f37046c = false;
                    }
                }
                super.onDetachedFromWindow();
                if (this.f9614b0 && (o10Var = this.J) != null && o10Var.y() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    synchronized (this.J.f11100d) {
                    }
                    synchronized (this.J.f11100d) {
                    }
                    this.f9614b0 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        D(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Rc)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            z7.d0 d0Var = u7.k.C.f33309c;
            z7.d0.s(getContext(), intent);
        } catch (ActivityNotFoundException e10) {
            String strQ = s.f0.q(new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length()), "Couldn't find an Activity to view url/mimetype: ", str, " / ", str4);
            int i4 = z7.z.f37050b;
            a8.m.a(strQ);
            u7.k.C.f33314h.d("AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)), e10);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (V()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zI = i();
        y7.d dVarL0 = l0();
        if (dVarL0 != null && zI && dVarL0.I) {
            dVarL0.I = false;
            dVarL0.f36529d.c0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0077 A[Catch: all -> 0x000d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0010, B:12:0x0016, B:14:0x001a, B:19:0x0025, B:24:0x002d, B:26:0x003f, B:29:0x0044, B:31:0x004b, B:35:0x0055, B:38:0x005a, B:41:0x006b, B:49:0x0083, B:43:0x0072, B:46:0x0077, B:54:0x0095, B:56:0x00a7, B:59:0x00ac, B:61:0x00c8, B:63:0x00d0, B:62:0x00cc, B:66:0x00d5, B:68:0x00db, B:71:0x00e6, B:80:0x010a, B:82:0x0111, B:86:0x0118, B:88:0x012a, B:90:0x0138, B:94:0x0145, B:96:0x0148, B:98:0x01bc, B:99:0x01bf, B:101:0x01c6, B:106:0x01d3, B:108:0x01d9, B:109:0x01dc, B:111:0x01e0, B:112:0x01e9, B:115:0x01f4), top: B:120:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final synchronized void onMeasure(int i4, int i10) {
        y0 y0Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 0;
        if (V()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.R && (i11 = (y0Var = this.N).f14685a) != 0) {
            if (i11 == 5) {
                super.onMeasure(i4, i10);
                return;
            }
            if (i11 == 4) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Y4)).booleanValue()) {
                    super.onMeasure(i4, i10);
                    return;
                }
                m10 m10VarZzh = zzh();
                float fZzm = m10VarZzh != null ? m10VarZzh.zzm() : 0.0f;
                if (fZzm == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    super.onMeasure(i4, i10);
                    return;
                }
                int size = View.MeasureSpec.getSize(i4);
                int size2 = View.MeasureSpec.getSize(i10);
                float f10 = size2 * fZzm;
                int i16 = (int) (size / fZzm);
                if (size2 != 0) {
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fZzm);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                } else if (i16 != 0) {
                    i14 = (int) (i16 * fZzm);
                    i15 = size;
                    i13 = i16;
                } else {
                    size2 = 0;
                    i12 = (int) f10;
                    if (size == 0) {
                        i15 = size;
                    } else if (i12 != 0) {
                        i16 = (int) (i12 / fZzm);
                        i13 = size2;
                        i14 = i12;
                        i15 = i14;
                    }
                    i13 = size2;
                    i14 = i12;
                }
                setMeasuredDimension(Math.min(i14, i15), Math.min(i16, i13));
                return;
            }
            int i17 = 8;
            if (i11 == 2) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15016h5)).booleanValue()) {
                    super.onMeasure(i4, i10);
                    return;
                }
                C0("/contentHeight", new jp(this, i17));
                j("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f11 = this.D.density;
                int size3 = View.MeasureSpec.getSize(i4);
                int i18 = this.g0;
                setMeasuredDimension(size3, i18 != -1 ? (int) (i18 * f11) : View.MeasureSpec.getSize(i10));
                return;
            }
            if (y0Var.b()) {
                DisplayMetrics displayMetrics = this.D;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i4);
            int size4 = View.MeasureSpec.getSize(i4);
            int mode2 = View.MeasureSpec.getMode(i10);
            int size5 = View.MeasureSpec.getSize(i10);
            int i19 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
            int i20 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
            y0 y0Var2 = this.N;
            boolean z2 = y0Var2.f14687c > i19 || y0Var2.f14686b > i20;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.K6)).booleanValue()) {
                y0 y0Var3 = this.N;
                float f12 = y0Var3.f14687c;
                float f13 = this.E;
                z2 &= f12 / f13 <= ((float) i19) / f13 && ((float) y0Var3.f14686b) / f13 <= ((float) i20) / f13;
            }
            if (!z2) {
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.I) {
                    this.f9637w0.b(10002);
                    this.I = true;
                }
                y0 y0Var4 = this.N;
                setMeasuredDimension(y0Var4.f14687c, y0Var4.f14686b);
                return;
            }
            y0 y0Var5 = this.N;
            float f14 = y0Var5.f14687c;
            float f15 = this.E;
            int i21 = (int) (f14 / f15);
            int i22 = (int) (y0Var5.f14686b / f15);
            int i23 = (int) (size4 / f15);
            int i24 = (int) (size5 / f15);
            StringBuilder sb2 = new StringBuilder(String.valueOf(i21).length() + 36 + String.valueOf(i22).length() + 18 + String.valueOf(i23).length() + 1 + String.valueOf(i24).length() + 4);
            sb2.append("Not enough space to show ad. Needs ");
            sb2.append(i21);
            sb2.append("x");
            sb2.append(i22);
            sb2.append(" dp, but only has ");
            sb2.append(i23);
            sb2.append("x");
            sb2.append(i24);
            sb2.append(" dp.");
            String string = sb2.toString();
            int i25 = z7.z.f37050b;
            a8.m.f(string);
            if (getVisibility() != 8) {
                setVisibility(4);
            }
            setMeasuredDimension(0, 0);
            if (this.H) {
                return;
            }
            this.f9637w0.b(10001);
            this.H = true;
            return;
        }
        super.onMeasure(i4, i10);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final void onPause() {
        if (V()) {
            return;
        }
        try {
            super.onPause();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15254ve)).booleanValue() && z7.e0.l("MUTE_AUDIO")) {
                int i4 = z7.z.f37050b;
                a8.m.a("Muting webview");
                int i10 = p5.d.f29634a;
                if (!q5.n.j.b()) {
                    throw q5.n.a();
                }
                ((WebViewProviderBoundaryInterface) p5.d.a(this).f28400a).setAudioMuted(true);
            }
        } catch (Exception e10) {
            int i11 = z7.z.f37050b;
            a8.m.d("Could not pause webview.", e10);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15304ye)).booleanValue()) {
                u7.k.C.f33314h.d("AdWebViewImpl.onPause", e10);
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final void onResume() {
        if (V()) {
            return;
        }
        try {
            super.onResume();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15254ve)).booleanValue() && z7.e0.l("MUTE_AUDIO")) {
                int i4 = z7.z.f37050b;
                a8.m.a("Unmuting webview");
                int i10 = p5.d.f29634a;
                if (!q5.n.j.b()) {
                    throw q5.n.a();
                }
                ((WebViewProviderBoundaryInterface) p5.d.a(this).f28400a).setAudioMuted(false);
            }
        } catch (Exception e10) {
            int i11 = z7.z.f37050b;
            a8.m.d("Could not resume webview.", e10);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15304ye)).booleanValue()) {
                u7.k.C.f33314h.d("AdWebViewImpl.onResume", e10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0042 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:27:0x003e, B:29:0x0042, B:32:0x0048), top: B:58:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:36:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0050  */
    /* JADX WARN: Code duplicated, block: B:41:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:58:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        qf qfVar;
        nm nmVar;
        wn wnVar;
        boolean z8;
        boolean z10;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.G4)).booleanValue()) {
            o10 o10Var = this.J;
            synchronized (o10Var.f11100d) {
                z10 = o10Var.O;
            }
            if (z10) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (this.J.y()) {
            o10 o10Var2 = this.J;
            synchronized (o10Var2.f11100d) {
                z8 = o10Var2.P;
            }
            if (!z8) {
                synchronized (this) {
                    wnVar = this.f9616c0;
                    if (wnVar != null) {
                        wnVar.a(motionEvent);
                    }
                }
            } else if (z2) {
                synchronized (this) {
                    try {
                        wnVar = this.f9616c0;
                        if (wnVar != null) {
                            wnVar.a(motionEvent);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                qfVar = this.f9613b;
                if (qfVar != null) {
                    qfVar.f12042b.b(motionEvent);
                }
                nmVar = this.f9617d;
                if (nmVar != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getEventTime() > nmVar.f10935a.getEventTime()) {
                        nmVar.f10935a = MotionEvent.obtain(motionEvent);
                    } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > nmVar.f10936b.getEventTime()) {
                        nmVar.f10936b = MotionEvent.obtain(motionEvent);
                    }
                }
            }
        } else if (z2) {
            synchronized (this) {
                wnVar = this.f9616c0;
                if (wnVar != null) {
                    wnVar.a(motionEvent);
                }
            }
        } else {
            qfVar = this.f9613b;
            if (qfVar != null) {
                qfVar.f12042b.b(motionEvent);
            }
            nmVar = this.f9617d;
            if (nmVar != null) {
                if (motionEvent.getAction() != 1) {
                    if (motionEvent.getAction() == 0) {
                        nmVar.f10936b = MotionEvent.obtain(motionEvent);
                    }
                } else if (motionEvent.getAction() == 0) {
                    nmVar.f10936b = MotionEvent.obtain(motionEvent);
                }
            }
        }
        if (V()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final /* synthetic */ void p(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void p0(String str, String str2) throws Throwable {
        Throwable th2;
        String str3;
        try {
            try {
                if (V()) {
                    int i4 = z7.z.f37050b;
                    a8.m.f("#004 The webview is destroyed. Ignoring action.");
                    return;
                }
                String str4 = (String) v7.r.f34166e.f34169c.a(yl.J0);
                JSONObject jSONObject = new JSONObject();
                try {
                    try {
                        jSONObject.put("version", str4);
                        jSONObject.put(ServiceProvider.NAMED_SDK, "Google Mobile Ads");
                        jSONObject.put("sdkVersion", "12.4.51-000");
                        str3 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } catch (JSONException e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.g("Unable to build MRAID_ENV", e10);
                    str3 = null;
                }
                super.loadDataWithBaseURL(str, p10.a(str2, str3), "text/html", "UTF-8", null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final hq0 q() {
        return this.F;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized ti0 q0() {
        return this.L;
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void r() {
        o10 o10Var = this.J;
        if (o10Var != null) {
            o10Var.r();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void r0(Context context) {
        u10 u10Var = this.f9611a;
        u10Var.setBaseContext(context);
        this.f9629o0.f37045b = u10Var.f13408a;
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        boolean z2;
        synchronized (this) {
            z2 = diVar.j;
            this.f9612a0 = z2;
        }
        D(z2);
        if (z2) {
            E();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized y7.d s0() {
        return this.f9627m0;
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.u00
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof o10) {
            this.J = (o10) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (V()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Could not stop loading webview.", e10);
        }
    }

    public final /* synthetic */ void t(String str) {
        super.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void t0(String str, tp tpVar) {
        o10 o10Var = this.J;
        if (o10Var != null) {
            synchronized (o10Var.f11100d) {
                try {
                    List list = (List) o10Var.f11098c.get(str);
                    if (list == null) {
                        return;
                    }
                    list.remove(tpVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // v7.a
    public final void u() {
        o10 o10Var = this.J;
        if (o10Var != null) {
            o10Var.u();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized si0 v0() {
        return this.M;
    }

    @Override // com.google.android.gms.internal.ads.v90
    public final void w() {
        o10 o10Var = this.J;
        if (o10Var != null) {
            o10Var.w();
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized boolean w0() {
        return this.R;
    }

    public final /* synthetic */ void x() {
        super.loadUrl(AndroidWebViewClient.BLANK_PAGE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.u00
    public final void x0(int i4, boolean z2, boolean z8) {
        v7.a aVar;
        v90 v90Var;
        o10 o10Var = this.J;
        f10 f10Var = o10Var.f11094a;
        boolean zS = o10.s(f10Var.f7826a.w0(), f10Var);
        boolean z10 = true;
        if (!zS && z8) {
            z10 = false;
        }
        if (zS) {
            aVar = null;
            v90Var = null;
        } else {
            aVar = o10Var.f11102e;
            v90Var = null;
        }
        v90 v90Var2 = v90Var;
        o10Var.b(new AdOverlayInfoParcel(aVar, o10Var.f11103f, o10Var.Q, f10Var, z2, i4, f10Var.f7826a.f9619e, z10 ? v90Var2 : o10Var.G, o10.p(f10Var) ? o10Var.f11099c0 : v90Var2));
    }

    public final synchronized void y() {
        try {
            z7.d0.f36977l.post(new g10(this, 1));
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("AdWebViewImpl.loadUrlUnsafe", th2);
            int i4 = z7.z.f37050b;
            a8.m.g("Could not call loadUrl in destroy(). ", th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void y0(y7.d dVar) {
        this.K = dVar;
    }

    public final synchronized void z() {
        try {
            hq0 hq0Var = this.F;
            if (hq0Var != null && hq0Var.f8751m0) {
                int i4 = z7.z.f37050b;
                a8.m.a("Disabling hardware acceleration on an overlay.");
                synchronized (this) {
                    try {
                        if (!this.S) {
                            setLayerType(1, null);
                        }
                        this.S = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            if (this.R || this.N.b()) {
                int i10 = z7.z.f37050b;
                a8.m.a("Enabling hardware acceleration on an overlay.");
                synchronized (this) {
                    try {
                        if (this.S) {
                            setLayerType(0, null);
                        }
                        this.S = false;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            }
            int i11 = z7.z.f37050b;
            a8.m.a("Enabling hardware acceleration on an AdView.");
            synchronized (this) {
                try {
                    if (this.S) {
                        setLayerType(0, null);
                    }
                    this.S = false;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return;
        } catch (Throwable th5) {
            throw th5;
        }
        throw th5;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized void z0(int i4) {
        this.f9626l0 = i4;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized y0 zzN() {
        return this.N;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized String zzO() {
        return this.O;
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void zza(String str) {
        j(str);
    }

    @Override // com.google.android.gms.internal.ads.gr
    public final void zzc(String str, String str2) {
        j(s.f0.q(new StringBuilder(a4.a.c(1, String.valueOf(str2).length(), str) + 2), str, "(", str2, ");"));
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized m10 zzh() {
        return this.W;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final bm zzi() {
        return this.f9623i0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final Activity zzj() {
        return this.f9611a.f13408a;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final u0.m zzk() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void zzl() {
        y7.d dVarL0 = l0();
        if (dVarL0 != null) {
            dVarL0.H.f36540b = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized String zzm() {
        return this.V;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized String zzn() {
        jq0 jq0Var = this.G;
        if (jq0Var == null) {
            return null;
        }
        return jq0Var.f9467b;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final synchronized int zzp() {
        return this.f9626l0;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final a8.a zzs() {
        return this.f9619e;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final View B() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final WebView zzD() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.u00
    public final void v(int i4) {
    }
}
