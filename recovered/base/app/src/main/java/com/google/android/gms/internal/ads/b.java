package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6386b;

    public b(long j, long j10) {
        this.f6385a = j;
        this.f6386b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6385a == bVar.f6385a && this.f6386b == bVar.f6386b;
    }

    public final int hashCode() {
        return (((int) this.f6385a) * 31) + ((int) this.f6386b);
    }
}
