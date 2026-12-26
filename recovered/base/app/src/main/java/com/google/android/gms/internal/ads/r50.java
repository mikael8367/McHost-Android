package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r50 implements s50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f12320a;

    public r50(Map map) {
        this.f12320a = map;
    }

    @Override // com.google.android.gms.internal.ads.s50
    public final vi0 a(int i4, String str) {
        return (vi0) this.f12320a.get(str);
    }
}
