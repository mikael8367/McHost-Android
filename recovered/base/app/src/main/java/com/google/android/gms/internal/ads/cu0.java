package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pu0 f7000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fl0 f7001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f7002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ConnectivityManager f7003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f7004f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b9.a f7005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AtomicInteger f7006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final au0 f7007i;
    public final z7.b0 j;

    public cu0(pu0 pu0Var, fl0 fl0Var, Context context, b9.a aVar, au0 au0Var, z7.b0 b0Var) {
        HashMap map = new HashMap();
        this.f6999a = map;
        map.put(p7.a.APP_OPEN_AD, new HashMap());
        map.put(p7.a.INTERSTITIAL, new HashMap());
        map.put(p7.a.REWARDED, new HashMap());
        this.f7000b = pu0Var;
        this.f7001c = fl0Var;
        this.f7002d = context;
        this.f7005g = aVar;
        this.f7007i = au0Var;
        this.j = b0Var;
    }

    public final void a(boolean z2) {
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f6999a;
        synchronized (map) {
            try {
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    arrayList.addAll(((Map) it.next()).values());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            du0 du0Var = (du0) arrayList.get(i4);
            if (z2) {
                du0Var.n();
            } else {
                du0Var.f7387g.set(false);
            }
        }
    }

    public final Object b(Class cls, String str, p7.a aVar) {
        fl0 fl0Var = this.f7001c;
        this.f7005g.getClass();
        fl0Var.t("poll_ad", "ppacwe_ts", System.currentTimeMillis(), -1, -1, null, null, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
        HashMap map = this.f6999a;
        synchronized (map) {
            try {
                if (!map.containsKey(aVar)) {
                    return null;
                }
                du0 du0Var = (du0) ((Map) map.get(aVar)).get(str);
                if (du0Var != null && aVar.equals(du0Var.q())) {
                    ju0 ju0Var = new ju0(du0Var.r(), du0Var.q());
                    ju0Var.f9495c = str;
                    ku0 ku0Var = new ku0(ju0Var);
                    fl0Var.t("poll_ad", "ppac_ts", System.currentTimeMillis(), du0Var.s(), du0Var.t(), null, ku0Var, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                    try {
                        String strO = du0Var.o();
                        Object objM = du0Var.m();
                        Object objCast = objM == null ? null : cls.cast(objM);
                        if (objCast == null) {
                            return objCast;
                        }
                        fl0Var.o(System.currentTimeMillis(), du0Var.s(), du0Var.t(), strO, ku0Var, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                        return objCast;
                    } catch (ClassCastException e10) {
                        u7.k.C.f33314h.d("PreloadAdManager.pollAd", e10);
                        z7.z.l("Unable to cast ad to the requested type:".concat(cls.getName()), e10);
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean c(p7.a aVar) {
        int iMax;
        HashMap map = this.f6999a;
        int size = map.containsKey(aVar) ? ((Map) map.get(aVar)).size() : 0;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 1) {
            iMax = Math.max(((Integer) v7.r.f34166e.f34169c.a(yl.I5)).intValue(), 1);
        } else if (iOrdinal == 2) {
            iMax = Math.max(((Integer) v7.r.f34166e.f34169c.a(yl.J5)).intValue(), 1);
        } else if (iOrdinal != 5) {
            iMax = 0;
        } else {
            iMax = Math.max(((Integer) v7.r.f34166e.f34169c.a(yl.K5)).intValue(), 1);
        }
        return size < iMax;
    }
}
