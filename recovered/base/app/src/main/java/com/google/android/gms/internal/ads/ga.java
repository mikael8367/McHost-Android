package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ga {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8240e;

    public ga(int i4, int i10, int i11) {
        this.f8236a = i4 != Integer.MIN_VALUE ? l.c.f(i4, "/", new StringBuilder(String.valueOf(i4).length() + 1)) : "";
        this.f8237b = i10;
        this.f8238c = i11;
        this.f8239d = Integer.MIN_VALUE;
        this.f8240e = "";
    }

    public final void a() {
        int i4 = this.f8239d;
        int i10 = i4 == Integer.MIN_VALUE ? this.f8237b : i4 + this.f8238c;
        this.f8239d = i10;
        int length = String.valueOf(i10).length();
        String str = this.f8236a;
        this.f8240e = s.f0.m(i10, str, new StringBuilder(str.length() + length));
    }

    public final void b() {
        if (this.f8239d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }
}
