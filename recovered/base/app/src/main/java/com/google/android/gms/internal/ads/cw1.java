package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cw1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final cw1 f7028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final cw1 f7029c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7030a;

    static {
        cw1 cw1Var = new cw1(0L);
        f7028b = new cw1(Long.MAX_VALUE);
        f7029c = cw1Var;
    }

    public cw1(long j) {
        this.f7030a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cw1.class == obj.getClass() && this.f7030a == ((cw1) obj).f7030a;
    }

    public final int hashCode() {
        return ((int) this.f7030a) * 31;
    }
}
