package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.measurement.d6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d6 f6003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6004b;

    public i(d6 d6Var, String str) {
        this.f6003a = d6Var;
        this.f6004b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f6003a == iVar.f6003a && this.f6004b.equals(iVar.f6004b);
    }

    public final int hashCode() {
        return this.f6004b.hashCode() + (System.identityHashCode(this.f6003a) * 31);
    }
}
