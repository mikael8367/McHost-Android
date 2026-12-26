package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lx implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10375c;

    public /* synthetic */ lx(xe0 xe0Var, String str) {
        this.f10373a = 1;
        this.f10375c = xe0Var;
        this.f10374b = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.f10373a) {
            case 0:
                nx nxVar = (nx) this.f10375c;
                synchronized (nxVar) {
                    try {
                        ArrayList arrayList = nxVar.f11022b;
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            mx mxVar = (mx) obj;
                            String str2 = (String) this.f10374b;
                            nx nxVar2 = mxVar.f10711a;
                            HashMap map = mxVar.f10712b;
                            nxVar2.getClass();
                            if (map.containsKey(str2) && ((Set) map.get(str2)).contains(str)) {
                                oa0 oa0Var = nxVar2.f11024d;
                                ((b9.a) oa0Var.f11258b).getClass();
                                ((ex) oa0Var.f11259c).a(-1, System.currentTimeMillis());
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 1:
                xe0 xe0Var = (xe0) this.f10375c;
                xe0Var.f14556i.set(f9.f.u(xe0Var.f14549b, (String) this.f10374b));
                return;
            case 2:
                JSONObject jSONObject = (JSONObject) this.f10374b;
                if (str != null && ((List) this.f10375c).contains(str)) {
                    try {
                        Object obj2 = sharedPreferences.getAll().get(str);
                        if (obj2 == null) {
                            jSONObject.remove(str);
                        } else {
                            jSONObject.put(str, obj2);
                        }
                        return;
                    } catch (JSONException e10) {
                        u7.k.C.f33314h.e("InspectorSharedPreferenceCollector.onSharedPreferenceChanged", e10);
                        return;
                    }
                }
                return;
            default:
                z7.w wVar = (z7.w) this.f10375c;
                synchronized (wVar) {
                    try {
                        ArrayList arrayList2 = wVar.f37039b;
                        int size2 = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            Object obj3 = arrayList2.get(i10);
                            i10++;
                            String str3 = (String) this.f10374b;
                            HashMap map2 = ((z7.v) obj3).f37037a;
                            if (map2.containsKey(str3) && ((Set) map2.get(str3)).contains(str)) {
                                u7.k.C.f33314h.g().u(false);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
        }
    }

    public lx() {
        this.f10373a = 2;
        this.f10374b = new JSONObject();
    }

    public lx(nx nxVar, String str) {
        this.f10373a = 0;
        Objects.requireNonNull(nxVar);
        this.f10375c = nxVar;
        this.f10374b = str;
    }

    public lx(z7.w wVar, String str) {
        this.f10373a = 3;
        Objects.requireNonNull(wVar);
        this.f10375c = wVar;
        this.f10374b = str;
    }
}
