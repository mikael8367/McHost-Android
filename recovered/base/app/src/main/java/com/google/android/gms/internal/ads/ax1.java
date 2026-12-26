package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ax1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6370d = 0;

    public final bx1 a() {
        if (this.f6367a || !(this.f6368b || this.f6369c)) {
            return new bx1(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
    }
}
