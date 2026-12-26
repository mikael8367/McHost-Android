package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f60 implements b80, v7.a, r80, t70, k70, c90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b9.a f7899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zx f7900b;

    public f60(b9.a aVar, zx zxVar) {
        this.f7899a = aVar;
        this.f7900b = zxVar;
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void A(tk tkVar) {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            gy gyVar = zxVar.f15817b;
            synchronized (gyVar.f8445a) {
                gyVar.f8448d.b();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        b9.a aVar = this.f7899a;
        zx zxVar = this.f7900b;
        aVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (zxVar.f15819d) {
            try {
                zxVar.f15825k = jElapsedRealtime;
                if (jElapsedRealtime != -1) {
                    zxVar.f15817b.a(zxVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void p(tk tkVar) {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            gy gyVar = zxVar.f15817b;
            synchronized (gyVar.f8445a) {
                gyVar.f8448d.b();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            try {
                if (zxVar.f15825k != -1) {
                    LinkedList linkedList = zxVar.f15818c;
                    if (!linkedList.isEmpty()) {
                        yx yxVar = (yx) linkedList.getLast();
                        if (yxVar.f15427b == -1) {
                            yxVar.f15428c.f15816a.getClass();
                            yxVar.f15427b = SystemClock.elapsedRealtime();
                            zxVar.f15817b.a(zxVar);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // v7.a
    public final void u() {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            if (zxVar.f15825k != -1) {
                yx yxVar = new yx(zxVar);
                yxVar.f15428c.f15816a.getClass();
                yxVar.f15426a = SystemClock.elapsedRealtime();
                zxVar.f15818c.add(yxVar);
                zxVar.f15824i++;
                gy gyVar = zxVar.f15817b;
                synchronized (gyVar.f8445a) {
                    fy fyVar = gyVar.f8448d;
                    synchronized (fyVar.f8129f) {
                        fyVar.j++;
                    }
                }
                gyVar.a(zxVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            try {
                if (zxVar.f15825k != -1 && zxVar.f15822g == -1) {
                    zxVar.f15816a.getClass();
                    zxVar.f15822g = SystemClock.elapsedRealtime();
                    zxVar.f15817b.a(zxVar);
                }
                gy gyVar = zxVar.f15817b;
                synchronized (gyVar.f8445a) {
                    fy fyVar = gyVar.f8448d;
                    synchronized (fyVar.f8129f) {
                        fyVar.f8133k++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        zx zxVar = this.f7900b;
        synchronized (zxVar.f15819d) {
            try {
                if (zxVar.f15825k != -1) {
                    zxVar.f15816a.getClass();
                    zxVar.f15823h = SystemClock.elapsedRealtime();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void k() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void e(boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void f(tk tkVar) {
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
    }

    @Override // com.google.android.gms.internal.ads.c90
    public final void n(boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
    }
}
