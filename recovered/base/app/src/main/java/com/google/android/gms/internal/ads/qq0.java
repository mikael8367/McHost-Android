package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v7.b3 f12125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v7.e3 f12126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v7.y2 f12128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f12130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f12131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xn f12132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v7.h3 f12133i;
    public s7.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s7.d f12134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v7.v0 f12135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12136m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public uq f12137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r9 f12138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f12139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public rl0 f12141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bundle f12143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicLong f12144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public JSONArray f12146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public v7.y0 f12147x;

    public qq0() {
        r9 r9Var = new r9(3, (byte) 0);
        r9Var.f12355b = 2;
        this.f12138o = r9Var;
        this.f12139p = false;
        this.f12140q = false;
        this.f12142s = false;
        this.f12144u = new AtomicLong();
        this.f12145v = false;
    }

    public final rq0 a() {
        w8.z.i(this.f12127c, "ad unit must not be null");
        w8.z.i(this.f12126b, "ad size must not be null");
        w8.z.i(this.f12125a, "ad request must not be null");
        return new rq0(this);
    }
}
