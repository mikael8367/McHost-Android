package com.google.android.gms.internal.ads;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7721b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b9.a f7725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final fl0 f7726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7727h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7723d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7724e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Random f7728i = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7722c = 0;

    public eu0(long j, long j10, b9.a aVar, fl0 fl0Var) {
        this.f7720a = j;
        this.f7721b = j10;
        this.f7726g = fl0Var;
        this.f7725f = aVar;
        a();
    }

    public final synchronized void a() {
        this.f7727h = this.f7720a;
        this.f7722c = 0L;
        this.f7724e = 0L;
    }

    public final synchronized long b() {
        long j;
        long j10;
        double d10 = this.f7727h;
        double d11 = 0.2d * d10;
        j = (long) (d10 + d11);
        j10 = (long) (d10 - d11);
        return j10 + ((long) (this.f7728i.nextDouble() * ((j - j10) + 1)));
    }

    public final synchronized void c() {
        long jB = b();
        this.f7725f.getClass();
        this.f7724e = System.currentTimeMillis() + jB;
        double d10 = this.f7727h;
        long j = this.f7721b;
        this.f7727h = Math.min((long) (d10 + d10), j);
        this.f7722c++;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.M)).booleanValue()) {
            this.f7726g.r(System.currentTimeMillis(), this.f7722c, this.f7727h, this.f7723d, j);
        }
    }

    public final synchronized boolean d() {
        ul ulVar = yl.N;
        v7.r rVar = v7.r.f34166e;
        if (((Integer) rVar.f34169c.a(ulVar)).intValue() < 0) {
            return false;
        }
        return this.f7722c > Math.max(this.f7723d, (long) ((Integer) rVar.f34169c.a(ulVar)).intValue()) && this.f7727h >= this.f7721b;
    }
}
