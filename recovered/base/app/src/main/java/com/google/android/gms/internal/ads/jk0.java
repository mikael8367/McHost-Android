package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b9.a f9412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zq0 f9413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wt0 f9414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f9415d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9416e = ((Boolean) v7.r.f34166e.f34169c.a(yl.f14897a8)).booleanValue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final aj0 f9417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9420i;

    public jk0(b9.a aVar, zq0 zq0Var, aj0 aj0Var, wt0 wt0Var) {
        this.f9412a = aVar;
        this.f9413b = zq0Var;
        this.f9417f = aj0Var;
        this.f9414c = wt0Var;
    }

    public final synchronized void a(List list) {
        this.f9412a.getClass();
        this.f9420i = SystemClock.elapsedRealtime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hq0 hq0Var = (hq0) it.next();
            String str = hq0Var.f8770w;
            if (!TextUtils.isEmpty(str)) {
                this.f9415d.put(hq0Var, new ik0(str, hq0Var.f8740f0, Integer.MAX_VALUE, 0L, null));
            }
        }
    }

    public final synchronized void b(nq0 nq0Var, hq0 hq0Var, ListenableFuture listenableFuture, vt0 vt0Var) {
        jq0 jq0Var = (jq0) nq0Var.f10971b.f8822c;
        this.f9412a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = hq0Var.f8770w;
        if (str != null) {
            this.f9415d.put(hq0Var, new ik0(str, hq0Var.f8740f0, 9, 0L, null));
            hk0 hk0Var = new hk0(this, jElapsedRealtime, jq0Var, hq0Var, str, vt0Var, nq0Var);
            listenableFuture.a(new ka1(0, listenableFuture, hk0Var), ky.f9970h);
        }
    }

    public final synchronized void c(hq0 hq0Var) {
        ik0 ik0Var = (ik0) this.f9415d.get(hq0Var);
        if (ik0Var == null || this.f9418g) {
            return;
        }
        ik0Var.f9074c = 8;
    }

    public final synchronized String d() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f9415d.entrySet().iterator();
            while (it.hasNext()) {
                ik0 ik0Var = (ik0) ((Map.Entry) it.next()).getValue();
                if (ik0Var.f9074c != Integer.MAX_VALUE) {
                    arrayList.add(ik0Var.toString());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return TextUtils.join("_", arrayList);
    }
}
