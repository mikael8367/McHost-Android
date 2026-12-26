package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fy {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z7.b0 f8132i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8124a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8125b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8126c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8127d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8128e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8129f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8130g = new Object();
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8133k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8134l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8135m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashMap f8136n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f8137o = new HashMap();

    public fy(String str, z7.b0 b0Var) {
        this.f8131h = str;
        this.f8132i = b0Var;
    }

    public final void a(v7.b3 b3Var, long j) {
        long j10;
        long j11;
        Bundle bundle;
        int i4;
        synchronized (this.f8129f) {
            try {
                z7.b0 b0Var = this.f8132i;
                b0Var.i();
                synchronized (b0Var.f36945a) {
                    j10 = b0Var.f36958o;
                }
                u7.k.C.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.f8125b == -1) {
                    if (jCurrentTimeMillis - j10 > ((Long) v7.r.f34166e.f34169c.a(yl.O1)).longValue()) {
                        this.f8127d = -1;
                    } else {
                        b0Var.i();
                        synchronized (b0Var.f36945a) {
                            i4 = b0Var.f36960q;
                        }
                        this.f8127d = i4;
                    }
                    this.f8125b = j;
                    this.f8124a = j;
                } else {
                    this.f8124a = j;
                }
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.L4)).booleanValue() || (bundle = b3Var.f34026c) == null || bundle.getInt("gw", 2) != 1) {
                    this.f8126c++;
                    int i10 = this.f8127d + 1;
                    this.f8127d = i10;
                    if (i10 == 0) {
                        this.f8128e = 0L;
                        b0Var.o(jCurrentTimeMillis);
                    } else {
                        b0Var.i();
                        synchronized (b0Var.f36945a) {
                            j11 = b0Var.f36959p;
                        }
                        this.f8128e = jCurrentTimeMillis - j11;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (((Boolean) jn.f9443a.o()).booleanValue()) {
            synchronized (this.f8129f) {
                this.f8126c--;
                this.f8127d--;
            }
        }
    }
}
