package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class du1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final du1 f7400b = new du1(new HashMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f7401a;

    public /* synthetic */ du1(HashMap map) {
        this.f7401a = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof du1) {
            return this.f7401a.equals(((du1) obj).f7401a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7401a.hashCode();
    }
}
