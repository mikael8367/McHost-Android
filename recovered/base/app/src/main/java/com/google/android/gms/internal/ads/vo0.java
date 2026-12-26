package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f13956e;

    public vo0(com.google.android.gms.internal.consent_sdk.d dVar, int i4) {
        this.f13956e = dVar;
        this.f13952a = i4;
    }

    public final void a() {
        com.google.android.gms.internal.consent_sdk.d dVar = this.f13956e;
        wu1 wu1Var = (wu1) dVar.f15907a;
        aq0 aq0Var = (aq0) dVar.f15911e;
        int iF1 = wu1Var.f1();
        wu1 wu1Var2 = (wu1) dVar.f15907a;
        if (!wu1Var2.k1() || wu1Var2.d1() == 1 || wu1Var2.d1() == 4 || iF1 == 0 || iF1 == 1) {
            if (this.f13954c) {
                aq0Var.f(4);
            }
            this.f13954c = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = this.f13954c;
        int i4 = this.f13952a;
        if (z2 && this.f13953b == iF1) {
            if (jElapsedRealtime - this.f13955d >= i4) {
                ((pu1) dVar.f15909c).f11749a.E1(ku1.a(new gp0(4, i4), 1003));
                return;
            }
            return;
        }
        this.f13954c = true;
        this.f13955d = jElapsedRealtime;
        this.f13953b = iF1;
        aq0Var.f(4);
        aq0Var.f6314a.sendEmptyMessageDelayed(4, i4);
    }
}
