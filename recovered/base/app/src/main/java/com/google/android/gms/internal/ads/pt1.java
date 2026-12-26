package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pt1 extends lt1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11738b = 0;

    static {
        ot1.a(Collections.EMPTY_MAP);
    }

    public static sq0 a(int i4) {
        return new sq0(i4);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Map zzb() {
        Map map = this.f10312a;
        LinkedHashMap linkedHashMapD = hn1.d(map.size());
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMapD.put(entry.getKey(), ((rt1) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(linkedHashMapD);
    }
}
