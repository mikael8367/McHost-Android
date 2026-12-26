package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bf extends yv0 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public String f6553o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final long f6554p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final String f6555q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final String f6556r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final String f6557s0;

    public bf(String str) {
        super(17);
        this.f6553o0 = "E";
        this.f6554p0 = -1L;
        this.f6555q0 = "E";
        this.f6556r0 = "E";
        this.f6557s0 = "E";
        HashMap mapV = yv0.v(str);
        if (mapV != null) {
            this.f6553o0 = mapV.get(0) == null ? "E" : (String) mapV.get(0);
            this.f6554p0 = mapV.get(1) != null ? ((Long) mapV.get(1)).longValue() : -1L;
            this.f6555q0 = mapV.get(2) == null ? "E" : (String) mapV.get(2);
            this.f6556r0 = mapV.get(3) == null ? "E" : (String) mapV.get(3);
            this.f6557s0 = mapV.get(4) != null ? (String) mapV.get(4) : "E";
        }
    }

    @Override // com.google.android.gms.internal.ads.yv0
    public final HashMap f() {
        HashMap map = new HashMap();
        map.put(0, this.f6553o0);
        map.put(4, this.f6557s0);
        map.put(3, this.f6556r0);
        map.put(2, this.f6555q0);
        map.put(1, Long.valueOf(this.f6554p0));
        return map;
    }
}
