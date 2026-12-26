package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jl0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9421a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f9422b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9423c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f9424d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f9425e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f9426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f9427g;

    public jl0(jy jyVar) {
        this.f9426f = jyVar;
    }

    public static final Bundle j(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    public final synchronized w71 a(String str, String str2) {
        Map map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(u7.k.C.f33314h.g().n().f6375e) && (map = (Map) this.f9423c.get(str)) != null) {
                List<kl0> list = (List) map.get(str2);
                if (list == null) {
                    String strM = bp1.m(this.f9427g, str2, str);
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ic)).booleanValue()) {
                        strM = strM.toLowerCase(Locale.ROOT);
                    }
                    list = (List) map.get(strM);
                }
                if (list != null) {
                    HashMap map2 = new HashMap();
                    for (kl0 kl0Var : list) {
                        String str3 = kl0Var.f9851a;
                        if (!map2.containsKey(str3)) {
                            map2.put(str3, new ArrayList());
                        }
                        ((List) map2.get(str3)).add(kl0Var.f9852b);
                    }
                    return w71.a(map2);
                }
            }
            return w71.f14129d;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap map = this.f9421a;
            if (!map.containsKey(str)) {
                map.put(str, new kl0(new Bundle(), str));
            }
        }
    }

    public final synchronized void c() {
        this.f9422b.clear();
        this.f9421a.clear();
        this.f9425e.clear();
        this.f9424d.clear();
        f();
        d();
        e();
    }

    public final synchronized void d() {
        JSONObject jSONObject;
        if (!((Boolean) in.f9102g.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E2)).booleanValue() && (jSONObject = u7.k.C.f33314h.g().n().f6377g) != null) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("signal_adapters");
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                        Bundle bundleJ = j(jSONObject2.optJSONObject("data"));
                        String strOptString = jSONObject2.optString("adapter_class_name");
                        boolean zOptBoolean = jSONObject2.optBoolean("render", false);
                        boolean zOptBoolean2 = jSONObject2.optBoolean("collect_signals", false);
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.f9422b.put(strOptString, new ml0(strOptString, zOptBoolean2, zOptBoolean, true, bundleJ));
                        }
                    }
                } catch (JSONException e10) {
                    z7.z.l("Malformed config loading JSON.", e10);
                }
            }
        }
    }

    public final synchronized void e() {
        JSONObject jSONObject;
        try {
            if (!((Boolean) in.f9097b.o()).booleanValue()) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.F2)).booleanValue() && (jSONObject = u7.k.C.f33314h.g().n().f6377g) != null) {
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("adapter_settings");
                        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                            String strOptString = jSONObject2.optString("adapter_class_name");
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i10);
                                    boolean zOptBoolean = jSONObject3.optBoolean("enable_rendering", false);
                                    boolean zOptBoolean2 = jSONObject3.optBoolean("collect_secure_signals", false);
                                    boolean zOptBoolean3 = jSONObject3.optBoolean("collect_secure_signals_on_full_app", false);
                                    String strOptString2 = jSONObject3.optString("platform");
                                    ml0 ml0Var = new ml0(strOptString, zOptBoolean2, zOptBoolean, zOptBoolean3, new Bundle());
                                    if (strOptString2.equals("ADMOB")) {
                                        this.f9424d.put(strOptString, ml0Var);
                                    } else if (strOptString2.equals("AD_MANAGER")) {
                                        this.f9425e.put(strOptString, ml0Var);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e10) {
                        z7.z.l("Malformed config loading JSON.", e10);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void f() {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = u7.k.C.f33314h.g().n().f6377g;
            if (jSONObject != null) {
                try {
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ad_unit_id_settings");
                    this.f9427g = jSONObject.optJSONObject("ad_unit_patterns");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i4);
                            String lowerCase = ((Boolean) v7.r.f34166e.f34169c.a(yl.Ic)).booleanValue() ? jSONObject2.optString("ad_unit_id", "").toLowerCase(Locale.ROOT) : jSONObject2.optString("ad_unit_id", "");
                            String strOptString = jSONObject2.optString("format", "");
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("mediation_config");
                            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ad_networks")) != null) {
                                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                    arrayList.addAll(g(jSONArrayOptJSONArray.getJSONObject(i10)));
                                }
                            }
                            h(strOptString, lowerCase, arrayList);
                        }
                    }
                } catch (JSONException e10) {
                    z7.z.l("Malformed config loading JSON.", e10);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized ArrayList g(JSONObject jSONObject) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle bundleJ = j(jSONObject.optJSONObject("data"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i4, "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            arrayList2.add(strOptString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        String str = (String) arrayList2.get(i10);
                        b(str);
                        if (((kl0) this.f9421a.get(str)) != null) {
                            arrayList.add(new kl0(bundleJ, str));
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized void h(String str, String str2, ArrayList arrayList) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            HashMap map = this.f9423c;
            Map map2 = (Map) map.get(str);
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put(str, map2);
            List arrayList2 = (List) map2.get(str2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            arrayList2.addAll(arrayList);
            map2.put(str2, arrayList2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized w71 i(String str) {
        HashMap map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(u7.k.C.f33314h.g().n().f6375e)) {
                ul ulVar = yl.f15181r4;
                v7.r rVar = v7.r.f34166e;
                boolean zMatches = Pattern.matches((String) rVar.f34169c.a(ulVar), str);
                boolean zMatches2 = Pattern.matches((String) rVar.f34169c.a(yl.f15196s4), str);
                if (zMatches) {
                    map = new HashMap(this.f9425e);
                } else if (zMatches2) {
                    map = new HashMap(this.f9424d);
                }
                return w71.a(map);
            }
            return w71.f14129d;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
