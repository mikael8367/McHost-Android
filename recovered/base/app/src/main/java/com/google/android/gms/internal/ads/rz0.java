package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rz0 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f12573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12574b;

    public rz0(Runnable runnable, long j) {
        this.f12573a = runnable;
        this.f12574b = j;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f12574b, ((rz0) obj).f12574b);
    }
}
