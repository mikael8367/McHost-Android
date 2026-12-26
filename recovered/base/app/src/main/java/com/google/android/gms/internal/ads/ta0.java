package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ta0 implements lb0 {
    public final s70 C;
    public final i70 D;
    public final u90 E;
    public final hq0 F;
    public final a8.a G;
    public final rq0 H;
    public final n40 I;
    public final vb0 J;
    public final b9.a K;
    public final t90 L;
    public final wt0 M;
    public final be0 N;
    public final qs0 O;
    public final oi0 P;
    public boolean R;
    public v7.j1 Y;
    public final j80 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13185a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final tb0 f13186a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mb0 f13187b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final u7.a f13188b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f13189c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final u60 f13190c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kd0 f13191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ib0 f13192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qf f13193f;
    public boolean Q = false;
    public boolean S = false;
    public boolean T = false;
    public Point U = new Point();
    public Point V = new Point();
    public long W = 0;
    public long X = 0;

    public ta0(Context context, mb0 mb0Var, JSONObject jSONObject, kd0 kd0Var, ib0 ib0Var, qf qfVar, s70 s70Var, i70 i70Var, u90 u90Var, hq0 hq0Var, a8.a aVar, rq0 rq0Var, n40 n40Var, vb0 vb0Var, b9.a aVar2, t90 t90Var, wt0 wt0Var, qs0 qs0Var, oi0 oi0Var, be0 be0Var, tb0 tb0Var, j80 j80Var, u7.a aVar3, u60 u60Var) {
        this.f13185a = context;
        this.f13187b = mb0Var;
        this.f13189c = jSONObject;
        this.f13191d = kd0Var;
        this.f13192e = ib0Var;
        this.f13193f = qfVar;
        this.C = s70Var;
        this.D = i70Var;
        this.E = u90Var;
        this.F = hq0Var;
        this.G = aVar;
        this.H = rq0Var;
        this.I = n40Var;
        this.J = vb0Var;
        this.K = aVar2;
        this.L = t90Var;
        this.M = wt0Var;
        this.O = qs0Var;
        this.P = oi0Var;
        this.N = be0Var;
        this.f13186a0 = tb0Var;
        this.Z = j80Var;
        this.f13188b0 = aVar3;
        this.f13190c0 = u60Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    public final void A(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean z2, boolean z8) {
        List list;
        boolean z10;
        String strH;
        v7.m2 m2Var;
        b9.a aVar = this.K;
        ib0 ib0Var = this.f13192e;
        JSONObject jSONObject7 = this.f13189c;
        try {
            x();
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("ad", jSONObject7);
            jSONObject8.put("asset_view_signal", jSONObject2);
            jSONObject8.put("ad_view_signal", jSONObject);
            jSONObject8.put("click_signal", jSONObject5);
            jSONObject8.put("scroll_view_signal", jSONObject3);
            jSONObject8.put("lock_screen_signal", jSONObject4);
            mb0 mb0Var = this.f13187b;
            jSONObject8.put("has_custom_click_handler", ((vo) mb0Var.f10542g.get(ib0Var.g())) != null);
            jSONObject8.put("provided_signals", jSONObject6);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("asset_id", str);
            jSONObject9.put("template", ib0Var.q());
            jSONObject9.put("view_aware_api_used", z2);
            xn xnVar = this.H.j;
            jSONObject9.put("custom_mute_requested", xnVar != null && xnVar.C);
            synchronized (ib0Var) {
                list = ib0Var.f8987f;
            }
            if (list.isEmpty()) {
                z10 = false;
            } else {
                synchronized (ib0Var) {
                    m2Var = ib0Var.f8988g;
                }
                if (m2Var != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            jSONObject9.put("custom_mute_enabled", z10);
            if (this.J.f13841c != null && jSONObject7.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject9.put("custom_one_point_five_click_eligible", true);
            }
            aVar.getClass();
            jSONObject9.put("timestamp", System.currentTimeMillis());
            if (this.T && this.f13189c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject9.put("custom_click_gesture_eligible", true);
            }
            if (z8) {
                jSONObject9.put("is_custom_click_gesture", true);
            }
            jSONObject9.put("has_custom_click_handler", ((vo) mb0Var.f10542g.get(ib0Var.g())) != null);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject7.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                strH = this.f13193f.f12042b.h(this.f13185a, jSONObjectOptJSONObject.optString("click_string"), view);
            } catch (Exception e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Exception obtaining click signals", e10);
                strH = null;
            }
            jSONObject9.put("click_signals", strH);
            jSONObject9.put("open_chrome_custom_tab", true);
            ul ulVar = yl.f15051ja;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && b9.b.i()) {
                jSONObject9.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) rVar.f34169c.a(yl.f15068ka)).booleanValue() && b9.b.i()) {
                jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject8.put("click", jSONObject9);
            JSONObject jSONObject10 = new JSONObject();
            aVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject10.put("time_from_last_touch_down", jCurrentTimeMillis - this.W);
            jSONObject10.put("time_from_last_touch", jCurrentTimeMillis - this.X);
            jSONObject8.put("touch_signal", jSONObject10);
            if (this.F.b()) {
                JSONObject jSONObject11 = (JSONObject) jSONObject7.get("tracking_urls_and_actions");
                String string = jSONObject11 != null ? jSONObject11.getString("gws_query_id") : null;
                if (string != null) {
                    this.P.i4(string, ib0Var);
                }
            }
            s80.p(this.f13191d.a("google.afma.nativeAds.handleClick", jSONObject8), "Error during performing handleClick", ky.f9970h);
        } catch (JSONException e11) {
            int i10 = z7.z.f37050b;
            a8.m.d("Unable to create click JSON.", e11);
        }
    }

    public final void B() {
        try {
            v7.j1 j1Var = this.Y;
            if (j1Var != null) {
                j1Var.G1(j1Var.g1(), 1);
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void a() {
        View view;
        if (this.f13189c.optBoolean("custom_one_point_five_click_enabled", false)) {
            vb0 vb0Var = this.J;
            if (vb0Var.f13841c == null || vb0Var.f13844f == null) {
                return;
            }
            vb0Var.f13843e = null;
            vb0Var.f13844f = null;
            WeakReference weakReference = vb0Var.C;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                view.setClickable(false);
                view.setOnClickListener(null);
                vb0Var.C = null;
            }
            try {
                cp cpVar = vb0Var.f13841c;
                cpVar.G1(cpVar.g1(), 2);
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void b(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.U = new Point();
        this.V = new Point();
        if (!this.R) {
            this.L.A1(view);
            this.R = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        n40 n40Var = this.I;
        n40Var.getClass();
        n40Var.F = new WeakReference(this);
        boolean zV = androidx.datastore.preferences.protobuf.l1.v(this.G.f276c);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    if (zV) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view3 != null) {
                    if (zV) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void c(View view) {
        if (!this.f13189c.optBoolean("custom_one_point_five_click_enabled", false)) {
            int i4 = z7.z.f37050b;
            a8.m.f("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else {
            if (view == null) {
                return;
            }
            vb0 vb0Var = this.J;
            view.setOnClickListener(vb0Var);
            view.setClickable(true);
            vb0Var.C = new WeakReference(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final JSONObject d(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13185a;
        JSONObject jSONObjectA = androidx.datastore.preferences.protobuf.l1.A(context, map, map2, view, scaleType);
        JSONObject jSONObjectX = androidx.datastore.preferences.protobuf.l1.x(context, view);
        JSONObject jSONObjectY = androidx.datastore.preferences.protobuf.l1.y(view);
        JSONObject jSONObjectZ = androidx.datastore.preferences.protobuf.l1.z(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", jSONObjectA);
            jSONObject.put("ad_view_signal", jSONObjectX);
            jSONObject.put("scroll_view_signal", jSONObjectY);
            jSONObject.put("lock_screen_signal", jSONObjectZ);
            return jSONObject;
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to create native ad view signals JSON.", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void e(Bundle bundle) {
        if (bundle == null) {
            int i4 = z7.z.f37050b;
            a8.m.a("Click data is null. No click is reported.");
        } else if (k("click_reporting")) {
            Bundle bundle2 = bundle.getBundle("click_signal");
            A(null, null, null, null, null, bundle2 != null ? bundle2.getString("asset_id") : null, null, v7.p.f34156g.f34157a.l(bundle, null), false, false);
        } else {
            int i10 = z7.z.f37050b;
            a8.m.c("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void f(v7.l1 l1Var) {
        v7.m2 m2Var;
        v7.m2 m2Var2;
        qs0 qs0Var = this.O;
        hq0 hq0Var = this.F;
        wt0 wt0Var = this.M;
        try {
            if (this.S) {
                return;
            }
            if (l1Var == null) {
                ib0 ib0Var = this.f13192e;
                synchronized (ib0Var) {
                    m2Var = ib0Var.f8988g;
                }
                if (m2Var != null) {
                    this.S = true;
                    synchronized (ib0Var) {
                        m2Var2 = ib0Var.f8988g;
                    }
                    wt0Var.b(m2Var2.f34142b, hq0Var.f8773x0, qs0Var, null);
                    B();
                    return;
                }
            }
            this.S = true;
            wt0Var.b(l1Var.zzf(), hq0Var.f8773x0, qs0Var, null);
            B();
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final int g() {
        xn xnVar = this.H.j;
        if (xnVar == null) {
            return 0;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
            return xnVar.E;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void h(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType) {
        Context context = this.f13185a;
        JSONObject jSONObjectA = androidx.datastore.preferences.protobuf.l1.A(context, map, map2, view2, scaleType);
        JSONObject jSONObjectX = androidx.datastore.preferences.protobuf.l1.x(context, view2);
        JSONObject jSONObjectY = androidx.datastore.preferences.protobuf.l1.y(view2);
        JSONObject jSONObjectZ = androidx.datastore.preferences.protobuf.l1.z(context, view2);
        String strW = w(view, map);
        A(true == ((Boolean) v7.r.f34166e.f34169c.a(yl.O4)).booleanValue() ? view2 : view, jSONObjectX, jSONObjectA, jSONObjectY, jSONObjectZ, strW, androidx.datastore.preferences.protobuf.l1.C(strW, context, this.V, this.U), null, z2, false);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void i() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f13189c);
            s80.p(this.f13191d.a("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression", ky.f9970h);
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void j(View view) {
        this.U = new Point();
        this.V = new Point();
        if (view != null) {
            t90 t90Var = this.L;
            synchronized (t90Var) {
                WeakHashMap weakHashMap = t90Var.f13179b;
                if (weakHashMap.containsKey(view)) {
                    ((fi) weakHashMap.get(view)).H.remove(t90Var);
                    weakHashMap.remove(view);
                }
            }
        }
        this.R = false;
    }

    public final boolean k(String str) {
        JSONObject jSONObjectOptJSONObject = this.f13189c.optJSONObject("allow_pub_event_reporting");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(str, false);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final JSONObject l(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject jSONObjectD = d(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.T && this.f13189c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (jSONObjectD != null) {
                jSONObject.put("nas", jSONObjectD);
            }
            return jSONObject;
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to create native click meta data JSON.", e10);
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // com.google.android.gms.internal.ads.lb0
    public final void m(View view, View view2, Map map, Map map2, boolean z2, ImageView.ScaleType scaleType, int i4) {
        boolean z8;
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.f13189c;
        if (jSONObject2.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        if (!z8) {
            if (!this.T) {
                int i10 = z7.z.f37050b;
                a8.m.a("Custom click reporting failed. enableCustomClickGesture is not set.");
                return;
            } else if (!jSONObject2.optBoolean("allow_custom_click_gesture", false)) {
                int i11 = z7.z.f37050b;
                a8.m.a("Custom click reporting failed. Ad unit id not in the allow list.");
                return;
            }
        }
        Context context = this.f13185a;
        JSONObject jSONObjectA = androidx.datastore.preferences.protobuf.l1.A(context, map, map2, view2, scaleType);
        JSONObject jSONObjectX = androidx.datastore.preferences.protobuf.l1.x(context, view2);
        JSONObject jSONObjectY = androidx.datastore.preferences.protobuf.l1.y(view2);
        boolean z10 = z8;
        JSONObject jSONObjectZ = androidx.datastore.preferences.protobuf.l1.z(context, view2);
        String strW = w(view, map);
        JSONObject jSONObjectC = androidx.datastore.preferences.protobuf.l1.C(strW, context, this.V, this.U);
        if (z10) {
            try {
                Point point = this.V;
                Point point2 = this.U;
                try {
                    jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        if (point != null) {
                            jSONObject3.put("x", point.x);
                            jSONObject3.put("y", point.y);
                        }
                        if (point2 != null) {
                            jSONObject4.put("x", point2.x);
                            jSONObject4.put("y", point2.y);
                        }
                        jSONObject.put("start_point", jSONObject3);
                        jSONObject.put("end_point", jSONObject4);
                        jSONObject.put("duration_ms", i4);
                    } catch (Exception e10) {
                        e = e10;
                        int i12 = z7.z.f37050b;
                        a8.m.d("Error occurred while grabbing custom click gesture signals.", e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    jSONObject = null;
                }
                jSONObject2.put("custom_click_gesture_signal", jSONObject);
            } catch (JSONException e12) {
                int i13 = z7.z.f37050b;
                a8.m.d("Error occurred while adding CustomClickGestureSignals to adJson.", e12);
                u7.k.C.f33314h.d("FirstPartyNativeAdCore.performCustomClickGesture", e12);
            }
        }
        A(view2, jSONObjectX, jSONObjectA, jSONObjectY, jSONObjectZ, strW, jSONObjectC, null, z2, true);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void n(Bundle bundle) {
        if (bundle == null) {
            int i4 = z7.z.f37050b;
            a8.m.a("Touch event data is null. No touch event is reported.");
        } else {
            if (!k("touch_reporting")) {
                int i10 = z7.z.f37050b;
                a8.m.c("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
                return;
            }
            this.f13193f.f12042b.a((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
            x();
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void o(v7.j1 j1Var) {
        this.Y = j1Var;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean p() {
        if (g() == 0) {
            return true;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
            return this.H.j.F;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13185a;
        JSONObject jSONObjectA = androidx.datastore.preferences.protobuf.l1.A(context, map, map2, view, scaleType);
        JSONObject jSONObjectX = androidx.datastore.preferences.protobuf.l1.x(context, view);
        JSONObject jSONObjectY = androidx.datastore.preferences.protobuf.l1.y(view);
        JSONObject jSONObjectZ = androidx.datastore.preferences.protobuf.l1.z(context, view);
        boolean zD = androidx.datastore.preferences.protobuf.l1.D(context, this.F);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f13189c);
            jSONObject.put("asset_view_signal", jSONObjectA);
            jSONObject.put("ad_view_signal", jSONObjectX);
            jSONObject.put("scroll_view_signal", jSONObjectY);
            jSONObject.put("lock_screen_signal", jSONObjectZ);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.H4)).booleanValue()) {
                jSONObject.put("view_signals", z(view));
            }
            jSONObject.put("policy_validator_enabled", zD);
            jSONObject.put("screen", androidx.datastore.preferences.protobuf.l1.E(context));
            s80.p(this.f13191d.a("google.afma.nativeAds.handleNativeAdSignalsLogging", jSONObject), "Error during performing handleNativeAdSignalsLogging", ky.f9970h);
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to create native ad signals logging JSON.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void r(cp cpVar) {
        if (!this.f13189c.optBoolean("custom_one_point_five_click_enabled", false)) {
            int i4 = z7.z.f37050b;
            a8.m.f("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        vb0 vb0Var = this.J;
        kd0 kd0Var = vb0Var.f13839a;
        vb0Var.f13841c = cpVar;
        qp qpVar = vb0Var.f13842d;
        if (qpVar != null) {
            kd0Var.c("/unconfirmedClick", qpVar);
        }
        qp qpVar2 = new qp(4, vb0Var, cpVar);
        vb0Var.f13842d = qpVar2;
        kd0Var.b("/unconfirmedClick", qpVar2);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void s() {
        kd0 kd0Var = this.f13191d;
        synchronized (kd0Var) {
            r91 r91Var = kd0Var.f9795n;
            if (r91Var == null) {
                return;
            }
            o90 o90Var = new o90(13);
            r91Var.a(new ka1(0, r91Var, o90Var), kd0Var.f9787e);
            kd0Var.f9795n = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void t(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13185a;
        y(androidx.datastore.preferences.protobuf.l1.x(context, view), androidx.datastore.preferences.protobuf.l1.A(context, map, map2, view, scaleType), androidx.datastore.preferences.protobuf.l1.y(view), androidx.datastore.preferences.protobuf.l1.z(context, view), z(view), null, androidx.datastore.preferences.protobuf.l1.D(context, this.F), view);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean u(Bundle bundle) {
        if (k("impression_reporting")) {
            return y(null, null, null, null, ((Boolean) v7.r.f34166e.f34169c.a(yl.f15089ld)).booleanValue() ? z(null) : null, v7.p.f34156g.f34157a.l(bundle, null), false, null);
        }
        int i4 = z7.z.f37050b;
        a8.m.c("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void v(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.U = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.K.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.X = jCurrentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.N.f6550a = motionEvent;
            this.W = jCurrentTimeMillis;
            this.V = this.U;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.U;
        motionEventObtain.setLocation(point.x, point.y);
        this.f13193f.f12042b.b(motionEventObtain);
        motionEventObtain.recycle();
        x();
    }

    public final String w(View view, Map map) {
        if (map != null && view != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int iQ = this.f13192e.q();
        if (iQ == 1) {
            return "1099";
        }
        if (iQ == 2) {
            return "2099";
        }
        if (iQ != 6) {
            return null;
        }
        return "3099";
    }

    public final void x() {
        u7.a aVar;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Jf)).booleanValue() || (aVar = this.f13188b0) == null) {
            return;
        }
        aVar.f33281b = true;
    }

    public final boolean y(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z2, View view) {
        u60 u60Var;
        hq0 hq0Var = this.F;
        Context context = this.f13185a;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f13189c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            ul ulVar = yl.H4;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z2);
            jSONObject6.put("screen", androidx.datastore.preferences.protobuf.l1.E(context));
            if (((Boolean) wlVar2.a(yl.Lf)).booleanValue() && (u60Var = this.f13190c0) != null) {
                AtomicLong atomicLong = u60Var.f13495a;
                if (atomicLong.get() > 0) {
                    jSONObject6.put("placement_id", atomicLong.get());
                }
            }
            boolean zBooleanValue = ((Boolean) wlVar2.a(yl.f14989fa)).booleanValue();
            kd0 kd0Var = this.f13191d;
            if (zBooleanValue) {
                kd0Var.b("/clickRecorded", new ra0(this, 1));
            } else {
                kd0Var.b("/logScionEvent", new ra0(this, 0));
            }
            kd0Var.b("/nativeImpression", new qp(this, view));
            kd0Var.b("/nativeImpressionFlowControl", new sa0(this, this.M, hq0Var.f8773x0, this.O));
            s80.p(kd0Var.a("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression", ky.f9970h);
            if (!this.Q) {
                this.Q = u7.k.C.f33320o.d(context, this.G.f274a, hq0Var.C.toString(), this.H.f12493g);
            }
            return true;
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to create impression JSON.", e10);
            return false;
        }
    }

    public final String z(View view) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.H4)).booleanValue()) {
            return null;
        }
        try {
            return this.f13193f.f12042b.i(this.f13185a, view, null);
        } catch (Exception unused) {
            int i4 = z7.z.f37050b;
            a8.m.c("Exception getting data.");
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzd(String str) {
        A(null, null, null, null, null, str, null, null, false, false);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzg() {
        this.T = true;
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final boolean zzh() {
        return this.f13189c.optBoolean("allow_custom_click_gesture", false);
    }

    @Override // com.google.android.gms.internal.ads.lb0
    public final void zzn() {
        y(null, null, null, null, null, null, false, null);
    }
}
