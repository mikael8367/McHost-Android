package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i60 implements e90, b80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b9.a f8927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j60 f8928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f8929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8930d;

    public i60(b9.a aVar, j60 j60Var, rq0 rq0Var, String str) {
        this.f8927a = aVar;
        this.f8928b = j60Var;
        this.f8929c = rq0Var;
        this.f8930d = str;
    }

    @Override // com.google.android.gms.internal.ads.e90
    public final void c() {
        this.f8927a.getClass();
        this.f8928b.f9290c.put(this.f8930d, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        this.f8927a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.f8929c.f12493g;
        j60 j60Var = this.f8928b;
        ConcurrentHashMap concurrentHashMap = j60Var.f9290c;
        String str2 = this.f8930d;
        Long l10 = (Long) concurrentHashMap.get(str2);
        if (l10 == null) {
            return;
        }
        concurrentHashMap.remove(str2);
        j60Var.f9291d.put(str, Long.valueOf(jElapsedRealtime - l10.longValue()));
    }
}
