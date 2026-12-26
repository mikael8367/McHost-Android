package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.fatfrog.mchost.R;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mc0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10568e;

    public /* synthetic */ mc0(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f10564a = i4;
        this.f10565b = obj;
        this.f10566c = obj2;
        this.f10567d = obj3;
        this.f10568e = obj4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws mk0 {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f10564a) {
            case 0:
                hx hxVar = (hx) this.f10565b;
                nq0 nq0Var = (nq0) this.f10566c;
                hq0 hq0Var = (hq0) this.f10567d;
                JSONObject jSONObject = (JSONObject) this.f10568e;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, (qe0) hxVar.f8824e, "native-assets-loading-basic-start");
                }
                ib0 ib0Var = new ib0();
                int iOptInt = jSONObject.optInt("template_id", -1);
                synchronized (ib0Var) {
                    ib0Var.f8982a = iOptInt;
                }
                String strOptString = jSONObject.optString("custom_template_id");
                synchronized (ib0Var) {
                    ib0Var.f9001u = strOptString;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null;
                synchronized (ib0Var) {
                    ib0Var.f9005y = strOptString2;
                }
                rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
                if (!rq0Var.f12494h.contains(Integer.toString(ib0Var.q()))) {
                    int iQ = ib0Var.q();
                    throw new mk0(1, s.f0.m(iQ, "Invalid template ID: ", new StringBuilder(String.valueOf(iQ).length() + 21)));
                }
                if (ib0Var.q() == 3) {
                    if (ib0Var.g() == null) {
                        throw new mk0(1, "No custom template id for custom template ad response.");
                    }
                    if (!rq0Var.f12495i.contains(ib0Var.g())) {
                        throw new mk0(1, "Unexpected custom template id in the response.");
                    }
                }
                double dOptDouble = jSONObject.optDouble("rating", -1.0d);
                synchronized (ib0Var) {
                    ib0Var.f8998r = dOptDouble;
                }
                String strOptString3 = jSONObject.optString("headline", null);
                if (hq0Var.M) {
                    u7.k kVar = u7.k.C;
                    z7.d0 d0Var = kVar.f33309c;
                    Resources resourcesC = kVar.f33314h.c();
                    String string = resourcesC != null ? resourcesC.getString(R.string.s7) : "Test Ad";
                    strOptString3 = a4.a.j(new StringBuilder(s.f0.h(3, string) + String.valueOf(strOptString3).length()), string, " : ", strOptString3);
                }
                ib0Var.o("headline", strOptString3);
                ib0Var.o("body", jSONObject.optString("body", null));
                ib0Var.o("call_to_action", jSONObject.optString("call_to_action", null));
                ib0Var.o("store", jSONObject.optString("store", null));
                ib0Var.o(InAppPurchaseMetaData.KEY_PRICE, jSONObject.optString(InAppPurchaseMetaData.KEY_PRICE, null));
                ib0Var.o("advertiser", jSONObject.optString("advertiser", null));
                return ib0Var;
            case 1:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && (bundle = ((qv) this.f10565b).I) != null) {
                    u7.k.C.f33316k.getClass();
                    bundle.putLong("http-response-ready", System.currentTimeMillis());
                }
                return new uh0((yh0) ((bs0) this.f10566c).f6668c.get(), (JSONObject) ((bs0) this.f10567d).f6668c.get(), (rv) ((bs0) this.f10568e).f6668c.get());
            case 2:
                Iterator it = ((ArrayList) this.f10565b).iterator();
                while (true) {
                    Object obj = this.f10566c;
                    if (!it.hasNext()) {
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue() && (bundle2 = (Bundle) this.f10567d) != null) {
                            Bundle bundle3 = (Bundle) this.f10568e;
                            u7.k.C.f33316k.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (obj instanceof Bundle) {
                                bundle2.putLong("client-signals-end", jCurrentTimeMillis);
                                bundle2.putBundle("client_sig_latency_key", bundle3);
                            } else {
                                bundle2.putLong("gms-signals-end", jCurrentTimeMillis);
                                bundle2.putBundle("gms_sig_latency_key", bundle3);
                            }
                        }
                        return obj;
                    }
                    go0 go0Var = (go0) ((ListenableFuture) it.next()).get();
                    if (go0Var != null) {
                        go0Var.zza(obj);
                    }
                }
                break;
            case 3:
                View view = (View) this.f10567d;
                Activity activity = (Activity) this.f10568e;
                p21 p21Var = (p21) this.f10565b;
                Context context = (Context) this.f10566c;
                a41 a41Var = p21Var.f11506d;
                hx0 hx0VarB = p21Var.f11503a.b();
                if (hx0VarB == null) {
                    a41Var.b(15004);
                    return "";
                }
                String strD = hx0VarB.d(context, view, activity);
                if (strD != null) {
                    return strD;
                }
                a41Var.b(15007);
                return "";
            case 4:
                p21 p21Var2 = (p21) this.f10565b;
                Context context2 = (Context) this.f10566c;
                String str = (String) this.f10567d;
                View view2 = (View) this.f10568e;
                a41 a41Var2 = p21Var2.f11506d;
                hx0 hx0VarB2 = p21Var2.f11503a.b();
                if (hx0VarB2 == null) {
                    a41Var2.b(15004);
                    return "";
                }
                String strF = hx0VarB2.f(context2, str, view2, null);
                if (strF != null) {
                    return strF;
                }
                a41Var2.b(15008);
                return "";
            case 5:
                View view3 = (View) this.f10567d;
                Activity activity2 = (Activity) this.f10568e;
                t21 t21Var = (t21) this.f10565b;
                Context context3 = (Context) this.f10566c;
                HashMap map = new HashMap();
                t21Var.f13071g.f(20106, new xz(t21Var, map, context3, view3, activity2));
                String strH = t21Var.h(map);
                map.clear();
                return strH;
            case 6:
                t21 t21Var2 = (t21) this.f10565b;
                Context context4 = (Context) this.f10566c;
                String str2 = (String) this.f10567d;
                View view4 = (View) this.f10568e;
                HashMap map2 = new HashMap();
                t21Var2.f13071g.f(20106, new xz(t21Var2, map2, context4, view4, str2));
                String strH2 = t21Var2.h(map2);
                map2.clear();
                return strH2;
            default:
                ((f31) this.f10565b).f7849a.a((h01) this.f10566c, (byte[]) this.f10567d, (byte[]) this.f10568e);
                return null;
        }
    }
}
