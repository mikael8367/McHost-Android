package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.extensions.StringExtensionsKt;
import kotlin.jvm.internal.m;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class GetAssetFileName {
    public final String invoke(String url) {
        m.f(url, "url");
        String strP0 = k.P0(url, '?');
        String strM0 = k.M0('.', k.M0('/', strP0, strP0), "");
        if (k.s0(strM0)) {
            return StringExtensionsKt.getSHA256Hash(url);
        }
        return StringExtensionsKt.getSHA256Hash(url) + '.' + strM0;
    }
}
