package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b9.a f10316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f10318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10319f;

    public lu0(Object obj, b9.a aVar, double d10, int i4) {
        if (aVar == null) {
            throw new IllegalArgumentException("Clock cannot be null.");
        }
        this.f10314a = obj;
        this.f10316c = aVar;
        this.f10315b = System.currentTimeMillis();
        this.f10317d = Math.min(Math.max(((Long) v7.r.f34166e.f34169c.a(yl.g0)).longValue() * 1000, 10000L), 21600000L);
        this.f10318e = d10;
        this.f10319f = i4;
    }

    public final long a() {
        this.f10316c.getClass();
        return this.f10317d - (System.currentTimeMillis() - this.f10315b);
    }
}
