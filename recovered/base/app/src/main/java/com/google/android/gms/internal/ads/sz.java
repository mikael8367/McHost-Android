package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sz implements Runnable {
    public final /* synthetic */ long C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ int E;
    public final /* synthetic */ int F;
    public final /* synthetic */ yz G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f12999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f13000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f13001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f13002f;

    public sz(yz yzVar, String str, String str2, long j, long j10, long j11, long j12, long j13, boolean z2, int i4, int i10) {
        this.f12997a = str;
        this.f12998b = str2;
        this.f12999c = j;
        this.f13000d = j10;
        this.f13001e = j11;
        this.f13002f = j12;
        this.C = j13;
        this.D = z2;
        this.E = i4;
        this.F = i10;
        this.G = yzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f12997a);
        map.put("cachedSrc", this.f12998b);
        map.put("bufferedDuration", Long.toString(this.f12999c));
        map.put("totalDuration", Long.toString(this.f13000d));
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue()) {
            map.put("qoeLoadedBytes", Long.toString(this.f13001e));
            map.put("qoeCachedBytes", Long.toString(this.f13002f));
            map.put("totalBytes", Long.toString(this.C));
            u7.k.C.f33316k.getClass();
            map.put("reportTime", Long.toString(System.currentTimeMillis()));
        }
        map.put("cacheReady", true != this.D ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        map.put("playerCount", Integer.toString(this.E));
        map.put("playerPreparedCount", Integer.toString(this.F));
        this.G.r(map);
    }
}
