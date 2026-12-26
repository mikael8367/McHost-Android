package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aj0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jq0 f6245d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public hq0 f6246e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v7.g3 f6247f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6243b = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6242a = Collections.synchronizedList(new ArrayList());

    public aj0(String str) {
        this.f6244c = str;
    }

    public static String d(hq0 hq0Var) {
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.K4)).booleanValue() ? hq0Var.f8757p0 : hq0Var.f8770w;
    }

    public final void a(hq0 hq0Var) {
        String strD = d(hq0Var);
        Map map = this.f6243b;
        Object obj = map.get(strD);
        List list = this.f6242a;
        int iIndexOf = list.indexOf(obj);
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            iIndexOf = list.indexOf(this.f6247f);
        }
        if (iIndexOf < 0 || iIndexOf >= map.size()) {
            return;
        }
        this.f6247f = (v7.g3) list.get(iIndexOf);
        while (true) {
            iIndexOf++;
            if (iIndexOf >= list.size()) {
                return;
            }
            v7.g3 g3Var = (v7.g3) list.get(iIndexOf);
            g3Var.f34097b = 0L;
            g3Var.f34098c = null;
        }
    }

    public final synchronized void b(hq0 hq0Var, int i4) {
        Map map = this.f6243b;
        String strD = d(hq0Var);
        if (map.containsKey(strD)) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = hq0Var.f8768v;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                bundle.putString(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        v7.g3 g3Var = new v7.g3(hq0Var.E, 0L, null, bundle, hq0Var.F, hq0Var.G, hq0Var.H, hq0Var.I);
        try {
            this.f6242a.add(i4, g3Var);
        } catch (IndexOutOfBoundsException e10) {
            u7.k.C.f33314h.d("AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation", e10);
        }
        this.f6243b.put(strD, g3Var);
    }

    public final void c(hq0 hq0Var, long j, v7.z1 z1Var, boolean z2) {
        String strD = d(hq0Var);
        Map map = this.f6243b;
        if (map.containsKey(strD)) {
            if (this.f6246e == null) {
                this.f6246e = hq0Var;
            }
            v7.g3 g3Var = (v7.g3) map.get(strD);
            g3Var.f34097b = j;
            g3Var.f34098c = z1Var;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.W7)).booleanValue() && z2) {
                this.f6247f = g3Var;
            }
        }
    }
}
