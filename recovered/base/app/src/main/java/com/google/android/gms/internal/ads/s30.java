package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s30 implements k30 {
    @Override // com.google.android.gms.internal.ads.k30
    public final void a(HashMap map) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15006gc)).booleanValue() || map.isEmpty()) {
            return;
        }
        String str = (String) map.get("is_topics_ad_personalization_allowed");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        u7.k.C.f33314h.g().u(Boolean.parseBoolean(str));
    }
}
