package h8;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.qe0;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f23217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f23218f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f23219g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xe0 f23220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f23221i;

    public v(xe0 xe0Var) {
        this.f23220h = xe0Var;
        ul ulVar = yl.f14969e8;
        v7.r rVar = v7.r.f34166e;
        this.f23213a = ((Integer) rVar.f34169c.a(ulVar)).intValue();
        ul ulVar2 = yl.f14987f8;
        wl wlVar = rVar.f34169c;
        this.f23214b = ((Long) wlVar.a(ulVar2)).longValue();
        this.f23215c = ((Boolean) wlVar.a(yl.f15049j8)).booleanValue();
        this.f23216d = ((Boolean) wlVar.a(yl.f15034i8)).booleanValue();
        this.f23217e = Collections.synchronizedMap(new t(this));
    }

    public final synchronized String a(String str, qe0 qe0Var) {
        u uVar = (u) this.f23217e.get(str);
        qe0Var.f12031a.put("request_id", str);
        if (uVar == null) {
            qe0Var.f12031a.put("mhit", "false");
            return null;
        }
        qe0Var.f12031a.put("mhit", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        return uVar.f23211b;
    }

    public final synchronized void b() {
        try {
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                Iterator it = this.f23217e.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (jCurrentTimeMillis - ((u) entry.getValue()).f23210a.longValue() <= this.f23214b) {
                        break;
                    }
                    this.f23219g.add(new Pair((String) entry.getKey(), ((u) entry.getValue()).f23211b));
                    it.remove();
                    throw th;
                }
            } catch (ConcurrentModificationException e10) {
                u7.k.C.f33314h.d("QueryJsonMap.removeExpiredEntries", e10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(qe0 qe0Var) throws Throwable {
        try {
            try {
                if (this.f23215c) {
                    ArrayDeque arrayDeque = this.f23219g;
                    ArrayDeque arrayDequeClone = arrayDeque.clone();
                    arrayDeque.clear();
                    ArrayDeque arrayDeque2 = this.f23218f;
                    ArrayDeque arrayDequeClone2 = arrayDeque2.clone();
                    arrayDeque2.clear();
                    ky.f9963a.execute(new b8.c(this, qe0Var, arrayDequeClone, arrayDequeClone2, 3));
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final void d(qe0 qe0Var, ArrayDeque arrayDeque, String str) {
        Pair pair;
        while (!arrayDeque.isEmpty()) {
            Pair pair2 = (Pair) arrayDeque.poll();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(qe0Var.f12031a);
            this.f23221i = concurrentHashMap;
            concurrentHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, "ev");
            this.f23221i.put("e_r", str);
            this.f23221i.put("e_id", (String) pair2.first);
            if (this.f23216d) {
                try {
                    JSONObject jSONObject = new JSONObject((String) pair2.second);
                    pair = new Pair(e0.r(jSONObject.getJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS).getString("query_info_type")), jSONObject.getString("request_agent"));
                } catch (JSONException unused) {
                    pair = new Pair("", "");
                }
                ConcurrentHashMap concurrentHashMap2 = this.f23221i;
                String str2 = (String) pair.first;
                if (!TextUtils.isEmpty(str2)) {
                    concurrentHashMap2.put("e_type", str2);
                }
                ConcurrentHashMap concurrentHashMap3 = this.f23221i;
                String str3 = (String) pair.second;
                if (!TextUtils.isEmpty(str3)) {
                    concurrentHashMap3.put("e_agent", str3);
                }
            }
            this.f23220h.b(this.f23221i);
        }
    }
}
