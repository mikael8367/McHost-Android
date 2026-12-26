package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uz implements Runnable {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ int D;
    public final /* synthetic */ int E;
    public final /* synthetic */ b00 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f13726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f13727f;

    public uz(b00 b00Var, String str, String str2, int i4, int i10, long j, long j10, boolean z2, int i11, int i12) {
        this.f13722a = str;
        this.f13723b = str2;
        this.f13724c = i4;
        this.f13725d = i10;
        this.f13726e = j;
        this.f13727f = j10;
        this.C = z2;
        this.D = i11;
        this.E = i12;
        this.F = b00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f13722a);
        map.put("cachedSrc", this.f13723b);
        map.put("bytesLoaded", Integer.toString(this.f13724c));
        map.put("totalBytes", Integer.toString(this.f13725d));
        map.put("bufferedDuration", Long.toString(this.f13726e));
        map.put("totalDuration", Long.toString(this.f13727f));
        map.put("cacheReady", true != this.C ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        map.put("playerCount", Integer.toString(this.D));
        map.put("playerPreparedCount", Integer.toString(this.E));
        this.F.r(map);
    }
}
