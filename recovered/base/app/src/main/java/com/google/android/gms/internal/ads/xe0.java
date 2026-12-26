package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xe0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f14549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f14550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.p f14551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a8.h f14553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f14555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference f14556i;

    public xe0(jy jyVar, a8.p pVar, v7.n nVar, a8.h hVar, Context context) {
        PackageInfo packageInfo;
        HashMap map = new HashMap();
        this.f14548a = map;
        this.f14555h = new AtomicBoolean();
        this.f14556i = new AtomicReference(new Bundle());
        this.f14550c = jyVar;
        this.f14551d = pVar;
        ul ulVar = yl.Q2;
        v7.r rVar = v7.r.f34166e;
        this.f14552e = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
        this.f14553f = hVar;
        ul ulVar2 = yl.f15018h8;
        wl wlVar = rVar.f34169c;
        this.f14554g = ((Boolean) wlVar.a(ulVar2)).booleanValue();
        this.f14549b = context;
        g8.d dVar = (g8.d) nVar.f34148f;
        map.put("s", "gmob_sdk");
        map.put("v", "3");
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        ey eyVar = kVar.f33314h;
        map.put("device", z7.d0.O());
        map.put("app", (String) nVar.f34144b);
        Context context2 = (Context) nVar.f34143a;
        boolean zF = z7.d0.f(context2);
        String str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        map.put("is_lite_sdk", true != zF ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        ArrayList arrayListY = rVar.f34167a.y();
        if (((Boolean) wlVar.a(yl.f14933c8)).booleanValue()) {
            arrayListY.addAll(eyVar.g().n().f6379i);
        }
        map.put("e", TextUtils.join(",", arrayListY));
        map.put("sdkVersion", (String) nVar.f34145c);
        if (((Boolean) wlVar.a(yl.f14991fd)).booleanValue()) {
            map.put("is_bstar", true != z7.d0.d(context2) ? "0" : str);
        }
        if (((Boolean) wlVar.a(yl.f14954db)).booleanValue() && ((Boolean) wlVar.a(yl.f15128o3)).booleanValue()) {
            String str2 = eyVar.f7770g;
            map.put("plugin", str2 == null ? "" : str2);
        }
        if (((Boolean) wlVar.a(yl.nd)).booleanValue()) {
            String str3 = (String) nVar.f34147e;
            map.put("uev", str3 != null ? str3 : "");
        }
        if (((Boolean) wlVar.a(yl.f15014h3)).booleanValue()) {
            map.put("mem_tier", ((g8.a) dVar.f22128c.get()).name());
        }
        if (((Boolean) wlVar.a(yl.f15030i3)).booleanValue()) {
            map.put("proc_tier", ((g8.c) dVar.f22130e.get()).name());
        }
        if (!((Boolean) wlVar.a(yl.f15044j3)).booleanValue() || (packageInfo = (PackageInfo) nVar.f34146d) == null) {
            return;
        }
        map.put("vc", String.valueOf(packageInfo.versionCode));
        map.put("vn", String.valueOf(packageInfo.versionName));
    }

    public final void a(Map map) {
        Bundle bundleU;
        if (map == null || map.isEmpty()) {
            int i4 = z7.z.f37050b;
            a8.m.a("Empty or null paramMap.");
            return;
        }
        boolean andSet = this.f14555h.getAndSet(true);
        AtomicReference atomicReference = this.f14556i;
        if (!andSet) {
            String str = (String) v7.r.f34166e.f34169c.a(yl.f15104mc);
            lx lxVar = new lx(this, str);
            if (TextUtils.isEmpty(str)) {
                bundleU = Bundle.EMPTY;
            } else {
                Context context = this.f14549b;
                PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(lxVar);
                bundleU = f9.f.u(context, str);
            }
            atomicReference.set(bundleU);
        }
        Bundle bundle = (Bundle) atomicReference.get();
        for (String str2 : bundle.keySet()) {
            map.put(str2, String.valueOf(bundle.get(str2)));
        }
    }

    public final void b(Map map) {
        if (map.isEmpty()) {
            int i4 = z7.z.f37050b;
            a8.m.a("Empty paramMap.");
            return;
        }
        a(map);
        String strA = this.f14553f.a(map);
        z7.z.k(strA);
        boolean z2 = Boolean.parseBoolean((String) map.get("scar"));
        if (this.f14552e) {
            if (!z2 || this.f14554g) {
                this.f14550c.execute(new pa.k0(21, this, strA));
            }
        }
    }

    public final void c(AbstractMap abstractMap) {
        if (abstractMap.isEmpty()) {
            int i4 = z7.z.f37050b;
            a8.m.a("Empty paramMap.");
            return;
        }
        a(abstractMap);
        String strA = this.f14553f.a(abstractMap);
        z7.z.k(strA);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15073kf)).booleanValue() || this.f14552e) {
            this.f14550c.execute(new ka1(23, this, strA));
        }
    }
}
