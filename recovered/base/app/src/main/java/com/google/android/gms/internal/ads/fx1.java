package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f8123a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fx1) {
            return this.f8123a.equals(((fx1) obj).f8123a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8123a.hashCode();
    }
}
