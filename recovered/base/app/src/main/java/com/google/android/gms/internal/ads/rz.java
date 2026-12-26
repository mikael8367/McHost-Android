package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zz f12572e;

    public rz(zz zzVar, String str, String str2, int i4, int i10) {
        this.f12568a = str;
        this.f12569b = str2;
        this.f12570c = i4;
        this.f12571d = i10;
        this.f12572e = zzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f12568a);
        map.put("cachedSrc", this.f12569b);
        map.put("bytesLoaded", Integer.toString(this.f12570c));
        map.put("totalBytes", Integer.toString(this.f12571d));
        map.put("cacheReady", "0");
        this.f12572e.r(map);
    }
}
