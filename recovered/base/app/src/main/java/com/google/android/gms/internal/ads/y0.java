package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14687c;

    public y0() {
        this.f14685a = 0;
        this.f14686b = 0;
        this.f14687c = 0;
    }

    public static y0 a(v7.e3 e3Var) {
        if (e3Var.f34068d) {
            return new y0(3, 0, 0);
        }
        if (e3Var.E) {
            return new y0(2, 0, 0);
        }
        return e3Var.D ? new y0(0, 0, 0) : new y0(1, e3Var.f34070f, e3Var.f34067c);
    }

    public boolean b() {
        return this.f14685a == 3;
    }

    public y0(int i4, int i10, int i11) {
        this.f14685a = i4;
        this.f14687c = i10;
        this.f14686b = i11;
    }

    public /* synthetic */ y0(int i4, int i10, int i11, boolean z2) {
        this.f14685a = i4;
        this.f14686b = i10;
        this.f14687c = i11;
    }
}
