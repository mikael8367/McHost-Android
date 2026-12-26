package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8338b;

    public gp0(int i4, int i10) {
        super(i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? x8.b.a(new StringBuilder(String.valueOf(i10).length() + 31), "Player stuck suppressed for ", i10, " ms") : x8.b.a(new StringBuilder(String.valueOf(i10).length() + 43), "Player stuck playing without ending for ", i10, " ms") : x8.b.a(new StringBuilder(String.valueOf(i10).length() + 45), "Player stuck playing with no progress for ", i10, " ms") : x8.b.a(new StringBuilder(String.valueOf(i10).length() + 47), "Player stuck buffering with no progress for ", i10, " ms") : x8.b.a(new StringBuilder(String.valueOf(i10).length() + 46), "Player stuck buffering and not loading for ", i10, " ms"));
        this.f8337a = i4;
        this.f8338b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gp0.class != obj.getClass()) {
            return false;
        }
        gp0 gp0Var = (gp0) obj;
        return this.f8337a == gp0Var.f8337a && this.f8338b == gp0Var.f8338b;
    }

    public final int hashCode() {
        return ((this.f8337a + 527) * 31) + this.f8338b;
    }
}
