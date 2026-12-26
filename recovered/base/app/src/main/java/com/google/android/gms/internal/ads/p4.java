package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p4 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11515a;

    public p4(long j) {
        this.f11515a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p4.class == obj.getClass() && this.f11515a == ((p4) obj).f11515a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11515a) + 527;
    }

    public final String toString() {
        long j = this.f11515a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 38);
        sb2.append("ThumbnailMetadata: presentationTimeUs=");
        sb2.append(j);
        return sb2.toString();
    }
}
