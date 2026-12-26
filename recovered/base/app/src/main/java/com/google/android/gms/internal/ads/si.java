package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class si {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12851c;

    public si(String str, long j, int i4) {
        this.f12849a = j;
        this.f12850b = str;
        this.f12851c = i4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof si)) {
            return false;
        }
        si siVar = (si) obj;
        return siVar.f12849a == this.f12849a && siVar.f12851c == this.f12851c;
    }

    public final int hashCode() {
        return (int) this.f12849a;
    }
}
