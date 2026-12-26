package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ww1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ww1 f14340d = new g6().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f14343c;

    public /* synthetic */ ww1(g6 g6Var) {
        this.f14341a = g6Var.f8190a;
        this.f14342b = g6Var.f8191b;
        this.f14343c = g6Var.f8192c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ww1.class != obj.getClass()) {
            return false;
        }
        ww1 ww1Var = (ww1) obj;
        return this.f14341a == ww1Var.f14341a && this.f14342b == ww1Var.f14342b && this.f14343c == ww1Var.f14343c;
    }

    public final int hashCode() {
        int i4 = (this.f14341a ? 1 : 0) << 2;
        boolean z2 = this.f14342b;
        return (z2 ? 1 : 0) + (z2 ? 1 : 0) + i4 + (this.f14343c ? 1 : 0);
    }
}
