package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tf extends yv0 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final /* synthetic */ int f13221o0 = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Long f13222p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Object f13223q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Object f13224r0;

    public /* synthetic */ tf() {
        super(17);
    }

    @Override // com.google.android.gms.internal.ads.yv0
    public final HashMap f() {
        switch (this.f13221o0) {
            case 0:
                HashMap map = new HashMap();
                map.put(0, this.f13222p0);
                map.put(1, (Long) this.f13223q0);
                map.put(2, (Long) this.f13224r0);
                return map;
            default:
                HashMap map2 = new HashMap();
                map2.put(0, this.f13222p0);
                map2.put(1, (Boolean) this.f13223q0);
                map2.put(2, (Boolean) this.f13224r0);
                return map2;
        }
    }

    public tf(String str) {
        super(17);
        HashMap mapV = yv0.v(str);
        if (mapV != null) {
            this.f13222p0 = (Long) mapV.get(0);
            this.f13223q0 = (Boolean) mapV.get(1);
            this.f13224r0 = (Boolean) mapV.get(2);
        }
    }
}
