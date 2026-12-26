package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 implements fs0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qe0 f13574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b9.a f13575c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f13573a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f13576d = new HashMap();

    public ue0(qe0 qe0Var, Set set, b9.a aVar) {
        this.f13574b = qe0Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            te0 te0Var = (te0) it.next();
            HashMap map = this.f13576d;
            te0Var.getClass();
            map.put(cs0.RENDERER, te0Var);
        }
        this.f13575c = aVar;
    }

    public final void a(cs0 cs0Var, boolean z2) {
        te0 te0Var = (te0) this.f13576d.get(cs0Var);
        if (te0Var == null) {
            return;
        }
        String str = true != z2 ? "f." : "s.";
        cs0 cs0Var2 = te0Var.f13213b;
        HashMap map = this.f13573a;
        if (map.containsKey(cs0Var2)) {
            this.f13575c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(cs0Var2)).longValue();
            String str2 = te0Var.f13212a;
            ConcurrentHashMap concurrentHashMap = this.f13574b.f12031a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(jElapsedRealtime).length() + 2);
            sb2.append(str);
            sb2.append(jElapsedRealtime);
            concurrentHashMap.put("label.".concat(str2), sb2.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void f(cs0 cs0Var, String str) {
        this.f13575c.getClass();
        this.f13573a.put(cs0Var, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void n(cs0 cs0Var, String str) {
        HashMap map = this.f13573a;
        if (map.containsKey(cs0Var)) {
            this.f13575c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(cs0Var)).longValue();
            this.f13574b.f12031a.put("task.".concat(String.valueOf(str)), "s.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.f13576d.containsKey(cs0Var)) {
            a(cs0Var, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void p(cs0 cs0Var, String str, Throwable th2) {
        HashMap map = this.f13573a;
        if (map.containsKey(cs0Var)) {
            this.f13575c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Long) map.get(cs0Var)).longValue();
            this.f13574b.f12031a.put("task.".concat(String.valueOf(str)), "f.".concat(String.valueOf(Long.toString(jElapsedRealtime))));
        }
        if (this.f13576d.containsKey(cs0Var)) {
            a(cs0Var, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.fs0
    public final void l(String str) {
    }
}
