package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f13932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f60 f13933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dr0 f13934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rq0 f13935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z7.b0 f13936h = u7.k.C.f33314h.g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qe0 f13937i;
    public final j60 j;

    public vm0(Context context, String str, String str2, f60 f60Var, dr0 dr0Var, rq0 rq0Var, qe0 qe0Var, j60 j60Var, long j) {
        this.f13929a = context;
        this.f13930b = str;
        this.f13931c = str2;
        this.f13933e = f60Var;
        this.f13934f = dr0Var;
        this.f13935g = rq0Var;
        this.f13937i = qe0Var;
        this.j = j60Var;
        this.f13932d = j;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        Bundle bundle = new Bundle();
        qe0 qe0Var = this.f13937i;
        ConcurrentHashMap concurrentHashMap = qe0Var.f12031a;
        String str = this.f13930b;
        concurrentHashMap.put("seq_num", str);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V2)).booleanValue()) {
            u7.k.C.f33316k.getClass();
            qe0Var.b("tsacc", String.valueOf(System.currentTimeMillis() - this.f13932d));
            qe0Var.b("foreground", true != z7.d0.g(this.f13929a) ? UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION : "0");
        }
        f60 f60Var = this.f13933e;
        rq0 rq0Var = this.f13935g;
        v7.b3 b3Var = rq0Var.f12490d;
        zx zxVar = f60Var.f7900b;
        synchronized (zxVar.f15819d) {
            zxVar.f15816a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zxVar.j = jElapsedRealtime;
            gy gyVar = zxVar.f15817b;
            synchronized (gyVar.f8445a) {
                gyVar.f8448d.a(b3Var, jElapsedRealtime);
            }
        }
        bundle.putAll(this.f13934f.b());
        return r41.f(new wm0(this.f13929a, bundle, str, this.f13931c, this.f13936h, rq0Var.f12493g, this.j));
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 12;
    }
}
