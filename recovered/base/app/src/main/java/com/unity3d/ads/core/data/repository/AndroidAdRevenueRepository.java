package com.unity3d.ads.core.data.repository;

import xg.k;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidAdRevenueRepository implements AdRevenueRepository {
    private final p0 adRevenueEvents = k.a(0, 64, wg.a.f35066b);

    @Override // com.unity3d.ads.core.data.repository.AdRevenueRepository
    public p0 getAdRevenueEvents() {
        return this.adRevenueEvents;
    }
}
