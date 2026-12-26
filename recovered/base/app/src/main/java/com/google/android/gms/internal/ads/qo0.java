package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f12113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f12117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f12118g;

    public qo0(com.google.android.gms.internal.consent_sdk.d dVar, int i4) {
        this.f12118g = dVar;
        this.f12112a = i4;
    }

    public final void a() {
        long jV1;
        com.google.android.gms.internal.consent_sdk.d dVar = this.f12118g;
        wu1 wu1Var = (wu1) dVar.f15907a;
        og ogVar = (og) dVar.f15910d;
        aq0 aq0Var = (aq0) dVar.f15911e;
        oh ohVarP1 = wu1Var.p1();
        Object objF = ohVarP1.g() ? null : ohVarP1.f(wu1Var.U1());
        int iB0 = wu1Var.b0();
        int iA2 = wu1Var.a2();
        long jW1 = wu1Var.W1();
        if (objF == null || iB0 != -1) {
            jV1 = iB0 != -1 ? wu1Var.V1() : -9223372036854775807L;
        } else {
            ohVarP1.o(objF, ogVar);
            jW1 -= zr0.t(0L);
            jV1 = zr0.t(ogVar.f11312d);
            iB0 = -1;
        }
        boolean z2 = wu1Var.d1() == 3 && wu1Var.k1() && wu1Var.f1() == 0;
        if (!z2 || jV1 == -9223372036854775807L || jW1 < jV1) {
            aq0Var.f(3);
            if (z2 && jV1 != -9223372036854775807L) {
                wu1Var.Q1();
                aq0Var.f6314a.sendEmptyMessageDelayed(3, (int) Math.ceil((jV1 - jW1) / wu1Var.f14324s0.f13352o.f13198a));
            }
            this.f12116e = false;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z8 = this.f12116e;
        int i4 = this.f12112a;
        if (z8 && Objects.equals(objF, this.f12113b) && iB0 == this.f12114c && iA2 == this.f12115d) {
            if (jElapsedRealtime - this.f12117f >= i4) {
                ((pu1) dVar.f15909c).f11749a.E1(ku1.a(new gp0(3, i4), 1003));
                return;
            }
            return;
        }
        this.f12116e = true;
        this.f12117f = jElapsedRealtime;
        this.f12113b = objF;
        this.f12114c = iB0;
        this.f12115d = iA2;
        aq0Var.f(3);
        aq0Var.f6314a.sendEmptyMessageDelayed(3, i4);
    }
}
