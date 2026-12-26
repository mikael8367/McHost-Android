package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 implements Runnable {
    public v7.z1 C;
    public ScheduledFuture D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rs0 f12164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12165c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public hx f12168f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12163a = new ArrayList();
    public int E = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12166d = 2;

    public qs0(rs0 rs0Var) {
        this.f12164b = rs0Var;
    }

    public final synchronized void a(ms0 ms0Var) {
        try {
            if (((Boolean) xm.f14593c.o()).booleanValue()) {
                ArrayList arrayList = this.f12163a;
                ms0Var.zzc();
                arrayList.add(ms0Var);
                ScheduledFuture scheduledFuture = this.D;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.D = ky.f9966d.schedule(this, ((Integer) v7.r.f34166e.f34169c.a(yl.f15135oa)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(ArrayList arrayList) {
        try {
            if (((Boolean) xm.f14593c.o()).booleanValue()) {
                if (arrayList.contains("banner") || arrayList.contains("BANNER")) {
                    this.E = 3;
                } else if (arrayList.contains("interstitial") || arrayList.contains("INTERSTITIAL")) {
                    this.E = 4;
                } else if (arrayList.contains("native") || arrayList.contains("NATIVE")) {
                    this.E = 8;
                } else if (arrayList.contains("rewarded") || arrayList.contains("REWARDED")) {
                    this.E = 5;
                } else if (arrayList.contains("app_open_ad")) {
                    this.E = 7;
                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains("REWARDED_INTERSTITIAL")) {
                    this.E = 6;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(String str) {
        boolean zMatches;
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                zMatches = false;
            } else {
                zMatches = Pattern.matches((String) v7.r.f34166e.f34169c.a(yl.f15153pa), str);
            }
            if (zMatches) {
                this.f12165c = str;
            }
        }
    }

    public final synchronized void d(Bundle bundle) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            this.f12166d = z7.e0.t(bundle);
        }
    }

    public final synchronized void e(hx hxVar) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            this.f12168f = hxVar;
        }
    }

    public final synchronized void f(v7.z1 z1Var) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            this.C = z1Var;
        }
    }

    public final synchronized void g(String str) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            this.f12167e = str;
        }
    }

    public final synchronized void h() {
        try {
            if (((Boolean) xm.f14593c.o()).booleanValue()) {
                ScheduledFuture scheduledFuture = this.D;
                int i4 = 0;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ArrayList arrayList = this.f12163a;
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    ms0 ms0Var = (ms0) obj;
                    int i10 = this.E;
                    if (i10 != 2) {
                        ms0Var.h(i10);
                    }
                    if (!TextUtils.isEmpty(this.f12165c)) {
                        ms0Var.n(this.f12165c);
                    }
                    if (!TextUtils.isEmpty(this.f12167e) && !ms0Var.zzl()) {
                        ms0Var.i(this.f12167e);
                    }
                    hx hxVar = this.f12168f;
                    if (hxVar != null) {
                        ms0Var.f(hxVar);
                    } else {
                        v7.z1 z1Var = this.C;
                        if (z1Var != null) {
                            ms0Var.g(z1Var);
                        }
                    }
                    ms0Var.e(this.f12166d);
                    this.f12164b.b(ms0Var.zzm());
                }
                arrayList.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void i(int i4) {
        if (((Boolean) xm.f14593c.o()).booleanValue()) {
            this.E = i4;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        h();
    }
}
