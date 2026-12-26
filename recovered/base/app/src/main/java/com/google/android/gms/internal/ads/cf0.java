package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cf0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6865b;

    public cf0(int i4, long j) {
        this.f6864a = j;
        this.f6865b = i4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cf0) {
            cf0 cf0Var = (cf0) obj;
            if (this.f6864a == cf0Var.f6864a && this.f6865b == cf0Var.f6865b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f6864a;
        return ((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.f6865b;
    }

    public final String toString() {
        long j = this.f6864a;
        int length = String.valueOf(j).length();
        int i4 = this.f6865b;
        StringBuilder sb2 = new StringBuilder(length + 34 + String.valueOf(i4).length() + 1);
        s.f0.x(sb2, "OnDeviceStorageKey{id=", j, ", eventType=");
        return l.c.f(i4, "}", sb2);
    }
}
