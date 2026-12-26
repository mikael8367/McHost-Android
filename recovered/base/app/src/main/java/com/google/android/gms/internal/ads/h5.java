package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8540c;

    public h5(int i4, long j, long j10) {
        iz.l(j < j10);
        this.f8538a = j;
        this.f8539b = j10;
        this.f8540c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h5.class == obj.getClass()) {
            h5 h5Var = (h5) obj;
            if (this.f8538a == h5Var.f8538a && this.f8539b == h5Var.f8539b && this.f8540c == h5Var.f8540c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f8538a), Long.valueOf(this.f8539b), Integer.valueOf(this.f8540c));
    }

    public final String toString() {
        String str = zr0.f15760a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f8538a + ", endTimeMs=" + this.f8539b + ", speedDivisor=" + this.f8540c;
    }
}
