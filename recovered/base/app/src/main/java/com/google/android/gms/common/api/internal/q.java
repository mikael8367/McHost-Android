package com.google.android.gms.common.api.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8.d f6031b;

    public /* synthetic */ q(a aVar, v8.d dVar) {
        this.f6030a = aVar;
        this.f6031b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (w8.z.l(this.f6030a, qVar.f6030a) && w8.z.l(this.f6031b, qVar.f6031b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6030a, this.f6031b});
    }

    public final String toString() {
        s1.v vVar = new s1.v(this);
        vVar.a(this.f6030a, "key");
        vVar.a(this.f6031b, "feature");
        return vVar.toString();
    }
}
