package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ig0 f8271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qg0 f8272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf0 f8273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bg0 f8274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vf0 f8275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final og0 f8276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final lx f8277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lx f8278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8279i;
    public final Context j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f8280k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public JSONObject f8285p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8288s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8289t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8290u;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f8281l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f8282m = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f8283n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f8284o = "{}";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f8286q = Long.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public cg0 f8287r = cg0.f6867a;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public fg0 f8291v = fg0.f8002a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f8292w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f8293x = "";

    public gg0(ig0 ig0Var, qg0 qg0Var, wf0 wf0Var, Context context, a8.a aVar, bg0 bg0Var, og0 og0Var, lx lxVar, lx lxVar2, String str) {
        this.f8271a = ig0Var;
        this.f8272b = qg0Var;
        this.f8273c = wf0Var;
        this.f8275e = new vf0(context, 0);
        this.f8279i = aVar.f274a;
        this.f8280k = str;
        this.f8274d = bg0Var;
        this.f8276f = og0Var;
        this.f8277g = lxVar;
        this.f8278h = lxVar2;
        this.j = context;
        u7.k.C.f33320o.f37022g = this;
    }

    public final void a() {
        String str;
        boolean z2;
        ul ulVar = yl.Ca;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (((Boolean) rVar.f34169c.a(yl.Ra)).booleanValue()) {
                z7.b0 b0VarG = u7.k.C.f33314h.g();
                b0VarG.i();
                synchronized (b0VarG.f36945a) {
                    z2 = b0VarG.f36968y;
                }
                if (z2) {
                    j();
                    return;
                }
            }
            z7.b0 b0VarG2 = u7.k.C.f33314h.g();
            b0VarG2.i();
            synchronized (b0VarG2.f36945a) {
                str = b0VarG2.f36967x;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (new JSONObject(str).optBoolean("isTestMode", false)) {
                    j();
                }
            } catch (JSONException unused) {
            }
        }
    }

    public final void b(boolean z2) {
        if (!this.f8290u && z2) {
            j();
        }
        g(z2, true);
    }

    public final synchronized void c(String str, yf0 yf0Var) {
        ul ulVar = yl.Ca;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && f()) {
            if (this.f8289t >= ((Integer) rVar.f34169c.a(yl.Ea)).intValue()) {
                int i4 = z7.z.f37050b;
                a8.m.f("Maximum number of ad requests stored reached. Dropping the current request.");
                return;
            }
            HashMap map = this.f8281l;
            if (!map.containsKey(str)) {
                map.put(str, new ArrayList());
            }
            this.f8289t++;
            ((List) map.get(str)).add(yf0Var);
            if (((Boolean) rVar.f34169c.a(yl.f14900ab)).booleanValue()) {
                String str2 = yf0Var.f14861c;
                this.f8282m.put(str2, yf0Var);
                HashMap map2 = this.f8283n;
                if (map2.containsKey(str2)) {
                    List list = (List) map2.get(str2);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((my) it.next()).b(yf0Var);
                    }
                    list.clear();
                }
            }
        }
    }

    public final synchronized my d(String str) {
        my myVar;
        try {
            myVar = new my();
            HashMap map = this.f8282m;
            if (map.containsKey(str)) {
                myVar.b((yf0) map.get(str));
            } else {
                HashMap map2 = this.f8283n;
                if (!map2.containsKey(str)) {
                    map2.put(str, new ArrayList());
                }
                ((List) map2.get(str)).add(myVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return myVar;
    }

    public final synchronized void e(v7.o1 o1Var, fg0 fg0Var) {
        if (!f()) {
            try {
                o1Var.b1(s80.M(18, null, null));
                return;
            } catch (RemoteException unused) {
                int i4 = z7.z.f37050b;
                a8.m.f("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        int i10 = 1;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ca)).booleanValue()) {
            this.f8291v = fg0Var;
            this.f8271a.a(o1Var, new up(this, i10), new jp(this.f8276f, 4), new up(this, 0));
            return;
        } else {
            try {
                o1Var.b1(s80.M(1, null, null));
                return;
            } catch (RemoteException unused2) {
                int i11 = z7.z.f37050b;
                a8.m.f("Ad inspector had an internal error.");
                return;
            }
        }
        throw th;
    }

    public final synchronized boolean f() {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue()) {
            return this.f8288s || u7.k.C.f33320o.g();
        }
        return this.f8288s;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:6:0x0006, B:8:0x000a, B:10:0x001c, B:15:0x0029, B:20:0x0038, B:16:0x002d, B:18:0x0033), top: B:27:0x0001 }] */
    public final synchronized void g(boolean z2, boolean z8) {
        try {
            if (this.f8288s != z2) {
                this.f8288s = z2;
                if (z2) {
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Ra)).booleanValue() || !u7.k.C.f33320o.g()) {
                        k();
                    } else if (!f()) {
                        l();
                    }
                } else if (!f()) {
                    l();
                }
                if (z8) {
                    m();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void h(cg0 cg0Var, boolean z2) {
        try {
            if (this.f8287r != cg0Var) {
                if (f()) {
                    l();
                }
                this.f8287r = cg0Var;
                if (f()) {
                    k();
                }
                if (z2) {
                    m();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized JSONObject i() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.f8281l.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (yf0 yf0Var : (List) entry.getValue()) {
                    if (yf0Var.f14863e != xf0.f14565a) {
                        jSONArray.put(yf0Var.a());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObject;
    }

    public final void j() {
        String str;
        String str2;
        this.f8290u = true;
        bg0 bg0Var = this.f8274d;
        bg0Var.getClass();
        zf0 zf0Var = new zf0(bg0Var);
        sf0 sf0Var = bg0Var.f6561a;
        sf0Var.getClass();
        sf0Var.f12821e.f10714a.a(new ka1(25, sf0Var, zf0Var), sf0Var.j);
        this.f8271a.f9052c = this;
        this.f8272b.f12054f = this;
        this.f8273c.f14195i = this;
        this.f8276f.f11320f = this;
        ul ulVar = yl.f15005gb;
        v7.r rVar = v7.r.f34166e;
        if (!TextUtils.isEmpty((CharSequence) rVar.f34169c.a(ulVar))) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.j);
            List listAsList = Arrays.asList(((String) rVar.f34169c.a(ulVar)).split(","));
            lx lxVar = this.f8277g;
            lxVar.f10375c = listAsList;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(lxVar);
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                lxVar.onSharedPreferenceChanged(defaultSharedPreferences, (String) it.next());
            }
        }
        ul ulVar2 = yl.f15021hb;
        if (!TextUtils.isEmpty((CharSequence) rVar.f34169c.a(ulVar2))) {
            SharedPreferences sharedPreferences = this.j.getSharedPreferences("admob", 0);
            List listAsList2 = Arrays.asList(((String) rVar.f34169c.a(ulVar2)).split(","));
            lx lxVar2 = this.f8278h;
            lxVar2.f10375c = listAsList2;
            sharedPreferences.registerOnSharedPreferenceChangeListener(lxVar2);
            Iterator it2 = listAsList2.iterator();
            while (it2.hasNext()) {
                lxVar2.onSharedPreferenceChanged(sharedPreferences, (String) it2.next());
            }
        }
        z7.b0 b0VarG = u7.k.C.f33314h.g();
        b0VarG.i();
        synchronized (b0VarG.f36945a) {
            str = b0VarG.f36967x;
        }
        synchronized (this) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    g(jSONObject.optBoolean("isTestMode", false), false);
                    h((cg0) Enum.valueOf(cg0.class, jSONObject.optString("gesture", "NONE")), false);
                    this.f8284o = jSONObject.optString("networkExtras", "{}");
                    this.f8286q = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
                } catch (JSONException unused) {
                }
            }
        }
        z7.b0 b0VarG2 = u7.k.C.f33314h.g();
        b0VarG2.i();
        synchronized (b0VarG2.f36945a) {
            str2 = b0VarG2.A;
        }
        this.f8293x = str2;
    }

    public final synchronized void k() {
        int iOrdinal = this.f8287r.ordinal();
        if (iOrdinal == 1) {
            this.f8272b.b();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f8273c.b();
        }
    }

    public final synchronized void l() {
        SensorManager sensorManager;
        Sensor sensor;
        try {
            int iOrdinal = this.f8287r.ordinal();
            if (iOrdinal == 1) {
                qg0 qg0Var = this.f8272b;
                synchronized (qg0Var) {
                    try {
                        if (qg0Var.f12055g) {
                            SensorManager sensorManager2 = qg0Var.f12050b;
                            if (sensorManager2 != null) {
                                sensorManager2.unregisterListener(qg0Var, qg0Var.f12051c);
                                z7.z.k("Stopped listening for shake gestures.");
                            }
                            qg0Var.f12055g = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            if (iOrdinal != 2) {
                return;
            }
            wf0 wf0Var = this.f8273c;
            synchronized (wf0Var) {
                try {
                    if (wf0Var.j && (sensorManager = wf0Var.f14187a) != null && (sensor = wf0Var.f14188b) != null) {
                        sensorManager.unregisterListener(wf0Var, sensor);
                        wf0Var.j = false;
                        z7.z.k("Stopped listening for flick gestures.");
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return;
        } catch (Throwable th4) {
            throw th4;
        }
        throw th4;
    }

    public final void m() {
        String string;
        u7.k kVar = u7.k.C;
        z7.b0 b0VarG = kVar.f33314h.g();
        synchronized (this) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isTestMode", this.f8288s);
                jSONObject.put("gesture", this.f8287r);
                long j = this.f8286q;
                kVar.f33316k.getClass();
                if (j > System.currentTimeMillis() / 1000) {
                    jSONObject.put("networkExtras", this.f8284o);
                    jSONObject.put("networkExtrasExpirationSecs", this.f8286q);
                }
            } catch (JSONException unused) {
            }
            string = jSONObject.toString();
        }
        b0VarG.getClass();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ca)).booleanValue()) {
            b0VarG.i();
            synchronized (b0VarG.f36945a) {
                try {
                    if (b0VarG.f36967x.equals(string)) {
                        return;
                    }
                    b0VarG.f36967x = string;
                    SharedPreferences.Editor editor = b0VarG.f36951g;
                    if (editor != null) {
                        editor.putString("inspector_info", string);
                        b0VarG.f36951g.apply();
                    }
                    b0VarG.j();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
