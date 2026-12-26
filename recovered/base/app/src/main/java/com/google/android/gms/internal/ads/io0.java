package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class io0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f9113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f9116h;

    public io0(com.google.android.gms.internal.consent_sdk.d dVar, int i4) {
        this.f9116h = dVar;
        this.f9109a = i4;
    }

    public final void a() {
        com.google.android.gms.internal.consent_sdk.d dVar = this.f9116h;
        wu1 wu1Var = (wu1) dVar.f15907a;
        aq0 aq0Var = (aq0) dVar.f15911e;
        if (wu1Var.d1() != 3 || !wu1Var.k1() || wu1Var.f1() != 0) {
            if (this.f9114f) {
                aq0Var.f(2);
            }
            this.f9114f = false;
            return;
        }
        oh ohVarP1 = wu1Var.p1();
        Object objF = ohVarP1.g() ? null : ohVarP1.f(wu1Var.U1());
        int iB0 = wu1Var.b0();
        int iA2 = wu1Var.a2();
        long jW1 = wu1Var.W1();
        if (objF != null && iB0 == -1) {
            ohVarP1.o(objF, (og) dVar.f15910d);
            jW1 -= zr0.t(0L);
            iB0 = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = this.f9114f;
        int i4 = this.f9109a;
        if (z2 && Objects.equals(objF, this.f9110b) && iB0 == this.f9111c && iA2 == this.f9112d && jW1 == this.f9113e) {
            if (jElapsedRealtime - this.f9115g >= i4) {
                ((pu1) dVar.f15909c).f11749a.E1(ku1.a(new gp0(2, i4), 1003));
                return;
            }
            return;
        }
        this.f9114f = true;
        this.f9115g = jElapsedRealtime;
        this.f9110b = objF;
        this.f9111c = iB0;
        this.f9112d = iA2;
        this.f9113e = jW1;
        aq0Var.f(2);
        aq0Var.f6314a.sendEmptyMessageDelayed(2, i4);
    }
}
