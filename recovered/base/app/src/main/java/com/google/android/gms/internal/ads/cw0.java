package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cw0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final cw0 f7018g = new cw0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Handler f7019h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f7020i = null;
    public static final df j = new df(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final df f7021k = new df(9);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7027f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7022a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7023b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final uj0 f7025d = new uj0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u50 f7024c = new u50(13);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bc0 f7026e = new bc0(new ju0(2));

    public static void b() {
        if (f7020i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f7020i = handler;
            handler.post(j);
            f7020i.postDelayed(f7021k, 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view, sq0 sq0Var, JSONObject jSONObject, boolean z2) {
        Object obj;
        Object[] objArr;
        int i4;
        if (iz.h(view) == null) {
            uj0 uj0Var = this.f7025d;
            char c10 = ((HashSet) uj0Var.f13600e).contains(view) ? (char) 1 : uj0Var.f13596a ? (char) 2 : (char) 3;
            if (c10 == 3) {
                return;
            }
            JSONObject jSONObjectA = sq0Var.a(view);
            aw0.c(jSONObject, jSONObjectA);
            HashMap map = (HashMap) uj0Var.f13597b;
            if (map.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) map.get(view);
                if (obj2 != null) {
                    map.remove(view);
                }
                obj = obj2;
            }
            boolean z8 = false;
            if (obj != null) {
                try {
                    jSONObjectA.put("adSessionId", obj);
                } catch (JSONException e10) {
                    bp1.r("Error with setting ad session id", e10);
                }
                WeakHashMap weakHashMap = (WeakHashMap) uj0Var.F;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z8 = true;
                }
                try {
                    jSONObjectA.put("hasWindowFocus", Boolean.valueOf(z8));
                } catch (JSONException e11) {
                    bp1.r("Error with setting has window focus", e11);
                }
                boolean zContains = ((HashSet) uj0Var.E).contains(obj);
                Object objValueOf = Boolean.valueOf(zContains);
                if (zContains) {
                    try {
                        jSONObjectA.put("isPipActive", objValueOf);
                    } catch (JSONException e12) {
                        bp1.r("Error with setting is picture-in-picture active", e12);
                    }
                }
                uj0Var.f13596a = true;
                return;
            }
            HashMap map2 = (HashMap) uj0Var.f13598c;
            bw0 bw0Var = (bw0) map2.get(view);
            if (bw0Var != null) {
                map2.remove(view);
            }
            if (bw0Var != null) {
                nv0 nv0Var = bw0Var.f6684a;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = bw0Var.f6685b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    jSONArray.put((String) arrayList.get(i10));
                }
                try {
                    jSONObjectA.put("isFriendlyObstructionFor", jSONArray);
                    jSONObjectA.put("friendlyObstructionClass", nv0Var.f11008b);
                    jSONObjectA.put("friendlyObstructionPurpose", nv0Var.f11009c);
                    jSONObjectA.put("friendlyObstructionReason", nv0Var.f11010d);
                } catch (JSONException e13) {
                    bp1.r("Error with setting friendly obstruction", e13);
                }
                objArr = true;
            } else {
                objArr = false;
            }
            boolean z10 = z2 || objArr == true;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (c10 != 1) {
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        a(viewGroup.getChildAt(i11), sq0Var, jSONObjectA, z10);
                    }
                    return;
                }
                HashMap map3 = new HashMap();
                for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                    View childAt = viewGroup.getChildAt(i12);
                    ArrayList arrayList2 = (ArrayList) map3.get(Float.valueOf(childAt.getZ()));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map3.put(Float.valueOf(childAt.getZ()), arrayList2);
                    }
                    arrayList2.add(childAt);
                }
                ArrayList arrayList3 = new ArrayList(map3.keySet());
                Collections.sort(arrayList3);
                int size2 = arrayList3.size();
                int i13 = 0;
                while (i13 < size2) {
                    ArrayList arrayList4 = (ArrayList) map3.get((Float) arrayList3.get(i13));
                    int size3 = arrayList4.size();
                    int i14 = 0;
                    while (true) {
                        i4 = i13 + 1;
                        if (i14 < size3) {
                            a((View) arrayList4.get(i14), sq0Var, jSONObjectA, z10);
                            i14++;
                        }
                    }
                    i13 = i4;
                }
            }
        }
    }
}
