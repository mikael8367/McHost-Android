package yc;

import af.y2;
import android.util.Log;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.uj0;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zc.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sa.c f36558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f36559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zc.b f36560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zc.b f36561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zc.e f36562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zc.f f36563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zc.j f36564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k9.e f36565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y2 f36566i;

    public b(sa.c cVar, Executor executor, zc.b bVar, zc.b bVar2, zc.b bVar3, zc.e eVar, zc.f fVar, zc.j jVar, k9.e eVar2, y2 y2Var) {
        this.f36558a = cVar;
        this.f36559b = executor;
        this.f36560c = bVar;
        this.f36561d = bVar2;
        this.f36562e = eVar;
        this.f36563f = fVar;
        this.f36564g = jVar;
        this.f36565h = eVar2;
        this.f36566i = y2Var;
    }

    public static ArrayList d(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i4);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public final HashMap a() {
        String string;
        l lVar;
        zc.f fVar = this.f36563f;
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(zc.f.a(fVar.f37185c));
        hashSet.addAll(zc.f.a(fVar.f37186d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            zc.c cVarC = fVar.f37185c.c();
            String string2 = null;
            if (cVarC == null) {
                string = null;
            } else {
                try {
                    string = cVarC.f37163b.getString(str);
                } catch (JSONException unused) {
                    string = null;
                }
            }
            if (string != null) {
                zc.c cVarC2 = fVar.f37185c.c();
                if (cVarC2 != null) {
                    synchronized (fVar.f37183a) {
                        try {
                            Iterator it = fVar.f37183a.iterator();
                            while (it.hasNext()) {
                                fVar.f37184b.execute(new b4.l(14, (h) it.next(), str, cVarC2));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                lVar = new l(string, 2);
            } else {
                zc.c cVarC3 = fVar.f37186d.c();
                if (cVarC3 != null) {
                    try {
                        string2 = cVarC3.f37163b.getString(str);
                    } catch (JSONException unused2) {
                    }
                }
                if (string2 != null) {
                    lVar = new l(string2, 1);
                } else {
                    Log.w("FirebaseRemoteConfig", "No value of type 'FirebaseRemoteConfigValue' exists for parameter key '" + str + "'.");
                    lVar = new l("", 0);
                }
            }
            map.put(str, lVar);
        }
        return map;
    }

    public final r9 b() {
        r9 r9Var;
        zc.j jVar = this.f36564g;
        synchronized (jVar.f37212b) {
            try {
                jVar.f37211a.getLong("last_fetch_time_in_millis", -1L);
                int i4 = jVar.f37211a.getInt("last_fetch_status", 0);
                long j = zc.e.f37172i;
                long j10 = jVar.f37211a.getLong("fetch_timeout_in_seconds", 60L);
                if (j10 < 0) {
                    throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j10)));
                }
                long j11 = jVar.f37211a.getLong("minimum_fetch_interval_in_seconds", j);
                if (j11 < 0) {
                    throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j11 + " is an invalid argument");
                }
                r9Var = new r9(i4, 19);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return r9Var;
    }

    public final void c(boolean z2) {
        HttpURLConnection httpURLConnection;
        k9.e eVar = this.f36565h;
        synchronized (eVar) {
            zc.h hVar = (zc.h) eVar.f25508d;
            synchronized (hVar.f37206r) {
                try {
                    hVar.f37194e = z2;
                    uj0 uj0Var = hVar.f37196g;
                    if (uj0Var != null) {
                        uj0Var.f13596a = z2;
                    }
                    if (z2 && (httpURLConnection = hVar.f37195f) != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z2) {
                synchronized (eVar) {
                    if (!((LinkedHashSet) eVar.f25506b).isEmpty()) {
                        ((zc.h) eVar.f25508d).e(0L);
                    }
                }
            }
        }
    }
}
