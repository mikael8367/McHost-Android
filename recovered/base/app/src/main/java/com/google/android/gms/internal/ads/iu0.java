package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iu0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pu0 f9159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fl0 f9160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f9161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile ConnectivityManager f9162f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b9.a f9164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AtomicInteger f9165i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f9163g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9157a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f9158b = new ConcurrentHashMap();

    public iu0(pu0 pu0Var, fl0 fl0Var, Context context, b9.a aVar) {
        this.f9159c = pu0Var;
        this.f9160d = fl0Var;
        this.f9161e = context;
        this.f9164h = aVar;
    }

    public static String a(String str, p7.a aVar) {
        String strName = aVar == null ? "NULL" : aVar.name();
        return a4.a.j(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strName).length()), str, "#", strName);
    }

    public final void b(boolean z2) {
        synchronized (this) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.C)).booleanValue()) {
                c(z2);
            }
        }
    }

    public final synchronized void c(boolean z2) {
        try {
            if (z2) {
                Iterator it = this.f9157a.values().iterator();
                while (it.hasNext()) {
                    ((du0) it.next()).n();
                }
            } else {
                Iterator it2 = this.f9157a.values().iterator();
                while (it2.hasNext()) {
                    ((du0) it2.next()).f7387g.set(false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010a A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:3:0x0001, B:4:0x000f, B:6:0x0015, B:8:0x0034, B:10:0x0042, B:13:0x0051, B:14:0x0057, B:16:0x005f, B:18:0x0073, B:19:0x0082, B:20:0x0086, B:21:0x008a, B:22:0x0094, B:24:0x009a, B:26:0x00ac, B:27:0x00c1, B:28:0x00cb, B:30:0x00d1, B:32:0x00fa, B:38:0x0111, B:40:0x0117, B:34:0x010a, B:35:0x010c, B:44:0x011d, B:36:0x010d, B:37:0x0110), top: B:51:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized ArrayList d(List list) {
        ArrayList arrayList;
        Queue queue;
        try {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                v7.v2 v2Var = (v7.v2) it.next();
                String strA = a(v2Var.f34174a, p7.a.a(v2Var.f34175b));
                hashSet.add(strA);
                ConcurrentHashMap concurrentHashMap = this.f9157a;
                du0 du0Var = (du0) concurrentHashMap.get(strA);
                if (du0Var == null) {
                    ConcurrentHashMap concurrentHashMap2 = this.f9158b;
                    if (concurrentHashMap2.containsKey(strA)) {
                        du0 du0Var2 = (du0) concurrentHashMap2.get(strA);
                        if (((v7.v2) du0Var2.f7385e.get()).equals(v2Var)) {
                            du0Var2.a(v2Var.f34177d);
                            du0Var2.n();
                            concurrentHashMap.put(strA, du0Var2);
                            concurrentHashMap2.remove(strA);
                        } else {
                            arrayList.add(v2Var);
                        }
                    } else {
                        arrayList.add(v2Var);
                    }
                } else if (((v7.v2) du0Var.f7385e.get()).equals(v2Var)) {
                    du0Var.a(v2Var.f34177d);
                } else {
                    this.f9158b.put(strA, du0Var);
                    concurrentHashMap.remove(strA);
                    arrayList.add(v2Var);
                }
            }
            Iterator it2 = this.f9157a.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains((String) entry.getKey())) {
                    this.f9158b.put((String) entry.getKey(), (du0) entry.getValue());
                    it2.remove();
                }
            }
            Iterator it3 = this.f9158b.entrySet().iterator();
            while (it3.hasNext()) {
                du0 du0Var3 = (du0) ((Map.Entry) it3.next()).getValue();
                du0Var3.f7387g.set(false);
                du0Var3.f7395p.set(false);
                ul ulVar = yl.E;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    queue = du0Var3.j;
                    synchronized (queue) {
                        queue.clear();
                    }
                } else {
                    if (((Boolean) rVar.f34169c.a(yl.F)).booleanValue()) {
                        queue = du0Var3.j;
                        synchronized (queue) {
                            queue.clear();
                        }
                    }
                }
                if (!du0Var3.l()) {
                    it3.remove();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    public final synchronized boolean e(String str, p7.a aVar) {
        boolean z2;
        try {
            this.f9164h.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            du0 du0VarG = g(str, aVar);
            z2 = du0VarG != null && du0VarG.l();
            Long lValueOf = z2 ? Long.valueOf(System.currentTimeMillis()) : null;
            ku0 ku0Var = new ku0(new ju0(str, aVar));
            int iT = 0;
            fl0 fl0Var = this.f9160d;
            int iS = du0VarG == null ? 0 : du0VarG.s();
            if (du0VarG != null) {
                iT = du0VarG.t();
            }
            fl0Var.n(iS, iT, jCurrentTimeMillis, lValueOf, du0VarG != null ? du0VarG.o() : null, ku0Var, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        } catch (Throwable th2) {
            throw th2;
        }
        return z2;
    }

    public final synchronized Object f(Class cls, String str, p7.a aVar) {
        ku0 ku0Var = new ku0(new ju0(str, aVar));
        fl0 fl0Var = this.f9160d;
        this.f9164h.getClass();
        fl0Var.t("poll_ad", "ppac_ts", System.currentTimeMillis(), -1, -1, null, ku0Var, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        du0 du0VarG = g(str, aVar);
        if (du0VarG == null) {
            return null;
        }
        try {
            String strO = du0VarG.o();
            Object objM = du0VarG.m();
            Object objCast = objM == null ? null : cls.cast(objM);
            if (objCast != null) {
                fl0Var.o(System.currentTimeMillis(), du0VarG.s(), du0VarG.t(), strO, ku0Var, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
            }
            return objCast;
        } catch (ClassCastException e10) {
            u7.k.C.f33314h.d("PreloadAdManager.pollAd", e10);
            z7.z.l("Unable to cast ad to the requested type:".concat(cls.getName()), e10);
            return null;
        }
    }

    public final synchronized du0 g(String str, p7.a aVar) {
        return (du0) this.f9157a.get(a(str, aVar));
    }
}
