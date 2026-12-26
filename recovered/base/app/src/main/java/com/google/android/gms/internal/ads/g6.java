package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8192c;

    public /* synthetic */ g6(boolean z2, boolean z8, boolean z10) {
        this.f8190a = z2;
        this.f8191b = z8;
        this.f8192c = z10;
    }

    public ww1 a() {
        if (this.f8190a || !(this.f8191b || this.f8192c)) {
            return new ww1(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
