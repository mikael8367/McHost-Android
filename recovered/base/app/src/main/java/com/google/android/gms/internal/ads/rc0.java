package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kc0 f12376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qf f12377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f12378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0.m f12379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final pj f12380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f12381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xn f12382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xc0 f12383i;
    public final yd0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ScheduledExecutorService f12384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final nd0 f12385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final se0 f12386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final wt0 f12387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ji0 f12388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final oi0 f12389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final tq0 f12390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final qe0 f12391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final df0 f12392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t60 f12393t;

    public rc0(Context context, kc0 kc0Var, qf qfVar, a8.a aVar, u0.m mVar, pj pjVar, jy jyVar, rq0 rq0Var, xc0 xc0Var, yd0 yd0Var, ScheduledExecutorService scheduledExecutorService, se0 se0Var, wt0 wt0Var, ji0 ji0Var, nd0 nd0Var, oi0 oi0Var, tq0 tq0Var, qe0 qe0Var, df0 df0Var, t60 t60Var) {
        this.f12375a = context;
        this.f12376b = kc0Var;
        this.f12377c = qfVar;
        this.f12378d = aVar;
        this.f12379e = mVar;
        this.f12380f = pjVar;
        this.f12381g = jyVar;
        this.f12382h = rq0Var.j;
        this.f12383i = xc0Var;
        this.j = yd0Var;
        this.f12384k = scheduledExecutorService;
        this.f12386m = se0Var;
        this.f12387n = wt0Var;
        this.f12388o = ji0Var;
        this.f12385l = nd0Var;
        this.f12389p = oi0Var;
        this.f12390q = tq0Var;
        this.f12391r = qe0Var;
        this.f12392s = df0Var;
        this.f12393t = t60Var;
    }

    public static Integer c(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final v7.m2 f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new v7.m2(strOptString, strOptString2);
    }

    public final ListenableFuture a(JSONArray jSONArray, boolean z2, boolean z8, int i4) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return r41.f(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z8 ? jSONArray.length() : 1;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
            hc.u(u7.k.C.f33316k, this.f12391r, hc.j(i4));
        }
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(b(jSONArray.optJSONObject(i10), z2, 0));
        }
        return r41.V(r41.Y(arrayList), k6.f9702h, this.f12381g);
    }

    public final ListenableFuture b(JSONObject jSONObject, boolean z2, int i4) {
        ListenableFuture listenableFutureV;
        if (jSONObject == null) {
            return na1.f10830b;
        }
        ul ulVar = yl.f14966e5;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        boolean zBooleanValue = ((Boolean) wlVar.a(ulVar)).booleanValue();
        HashMap map = null;
        if (zBooleanValue && jSONObject.has((String) wlVar2.a(yl.f14984f5))) {
            map = new HashMap();
            for (String str : ((String) wlVar2.a(yl.f14999g5)).split(",")) {
                try {
                    map.put(str, jSONObject.getString(str));
                } catch (JSONException unused) {
                }
            }
        }
        HashMap map2 = map;
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) && map2 == null) {
            return na1.f10830b;
        }
        ul ulVar2 = yl.f14928c3;
        v7.r rVar2 = v7.r.f34166e;
        if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue() && i4 != 0) {
            hc.u(u7.k.C.f33316k, this.f12391r, hc.j(i4));
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        final boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt("width", -1);
        final int iOptInt2 = jSONObject.optInt("height", -1);
        if (z2 || map2 != null) {
            double d10 = dOptDouble;
            return r41.f(new vn(null, Uri.parse(strOptString), d10, iOptInt, iOptInt2, map2));
        }
        final kc0 kc0Var = this.f12376b;
        Executor executor = kc0Var.f9776c;
        if (((Boolean) rVar2.f34169c.a(yl.f15199s7)).booleanValue() && strOptString != null && strOptString.startsWith("data:")) {
            listenableFutureV = r41.F(executor, new Callable() { // from class: com.google.android.gms.internal.ads.ic0
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    kc0 kc0Var2 = kc0Var;
                    kc0Var2.getClass();
                    String str2 = strOptString;
                    int iIndexOf = str2.indexOf(",");
                    if (iIndexOf == -1) {
                        throw new IllegalArgumentException("Bad data URL: no ',' found for base64 data");
                    }
                    if (!str2.substring(0, iIndexOf).endsWith(";base64")) {
                        throw new IllegalArgumentException("Bad data URL: only base64 is supported");
                    }
                    int iIndexOf2 = str2.indexOf(":");
                    int iIndexOf3 = str2.indexOf(";");
                    if (iIndexOf2 == -1 || !str2.substring(iIndexOf2 + 1, iIndexOf3).startsWith("image/")) {
                        throw new IllegalArgumentException("Bad data URL: only image media is supported");
                    }
                    return kc0Var2.a(Base64.decode(str2.substring(iIndexOf + 1), 0), dOptDouble, zOptBoolean);
                }
            });
        } else {
            kc0Var.f9774a.getClass();
            my myVar = new my();
            z7.r.f37032a.b(new z7.q(strOptString, myVar));
            listenableFutureV = r41.V(myVar, new y41() { // from class: com.google.android.gms.internal.ads.jc0
                @Override // com.google.android.gms.internal.ads.y41
                public final /* synthetic */ Object apply(Object obj) {
                    kc0 kc0Var2 = kc0Var;
                    kc0Var2.getClass();
                    return kc0Var2.a(((fb) obj).f7950b, dOptDouble, zOptBoolean);
                }
            }, executor);
        }
        return e("NativeAssetsLoader.loadImage", jSONObject.optBoolean("require"), r41.V(listenableFutureV, new y41() { // from class: com.google.android.gms.internal.ads.oc0
            @Override // com.google.android.gms.internal.ads.y41
            public final /* synthetic */ Object apply(Object obj) {
                return new vn(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, null);
            }
        }, this.f12381g));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    public final q91 d(JSONObject jSONObject, hq0 hq0Var, jq0 jq0Var, u7.a aVar, zw zwVar) {
        v7.e3 e3Var;
        xc0 xc0Var;
        String strOptString = jSONObject.optString("base_url");
        String strOptString2 = jSONObject.optString("html");
        int i4 = 0;
        int iOptInt = jSONObject.optInt("width", 0);
        int iOptInt2 = jSONObject.optInt("height", 0);
        if (iOptInt == 0) {
            if (iOptInt2 == 0) {
                e3Var = v7.e3.e();
            }
            xc0Var = this.f12383i;
            xc0Var.getClass();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
                hc.u(u7.k.C.f33316k, xc0Var.j, "native-assets-loading-video-composition-start");
            }
            q91 q91VarT = r41.T(na1.f10830b, new pc0(xc0Var, e3Var, hq0Var, jq0Var, aVar, zwVar, strOptString, strOptString2, 1), xc0Var.f14510b);
            return r41.T(q91VarT, new qc0(q91VarT, 1), ky.f9970h);
        }
        i4 = iOptInt;
        e3Var = new v7.e3(this.f12375a, new p7.g(i4, iOptInt2));
        xc0Var = this.f12383i;
        xc0Var.getClass();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
            hc.u(u7.k.C.f33316k, xc0Var.j, "native-assets-loading-video-composition-start");
        }
        q91 q91VarT2 = r41.T(na1.f10830b, new pc0(xc0Var, e3Var, hq0Var, jq0Var, aVar, zwVar, strOptString, strOptString2, 1), xc0Var.f14510b);
        return r41.T(q91VarT2, new qc0(q91VarT2, 1), ky.f9970h);
    }

    public final fa1 e(String str, boolean z2, ListenableFuture listenableFuture) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14946d3)).booleanValue()) {
            s80.p(listenableFuture, str, this.f12381g);
        }
        return z2 ? r41.T(listenableFuture, new fs(1, listenableFuture), ky.f9970h) : r41.Q(listenableFuture, Exception.class, new o30(1), ky.f9970h);
    }
}
