package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class un0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f13646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.consent_sdk.d f13650i;

    public un0(com.google.android.gms.internal.consent_sdk.d dVar, int i4) {
        this.f13650i = dVar;
        this.f13642a = i4;
    }

    public final void a() {
        int i4;
        com.google.android.gms.internal.consent_sdk.d dVar = this.f13650i;
        wu1 wu1Var = (wu1) dVar.f15907a;
        aq0 aq0Var = (aq0) dVar.f15911e;
        if (wu1Var.d1() != 2 || !wu1Var.k1() || wu1Var.f1() != 0) {
            if (this.f13648g) {
                aq0Var.f(1);
            }
            this.f13648g = false;
            return;
        }
        oh ohVarP1 = wu1Var.p1();
        Object objF = ohVarP1.g() ? null : ohVarP1.f(wu1Var.U1());
        int iB0 = wu1Var.b0();
        int iA2 = wu1Var.a2();
        long jX1 = wu1Var.X1();
        long jMax = Math.max(0L, wu1Var.Y1() - Math.max(0L, jX1 - wu1Var.W1()));
        if (objF != null && iB0 == -1) {
            ohVarP1.o(objF, (og) dVar.f15910d);
            jX1 -= zr0.t(0L);
            iB0 = -1;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = this.f13648g;
        int i10 = this.f13642a;
        if (z2 && Objects.equals(objF, this.f13643b) && iB0 == this.f13644c && iA2 == this.f13645d) {
            i4 = iB0;
            if (jX1 == this.f13646e && jMax == this.f13647f) {
                if (jElapsedRealtime - this.f13649h >= i10) {
                    ((pu1) dVar.f15909c).f11749a.E1(ku1.a(new gp0(1, i10), 1003));
                    return;
                }
                return;
            }
        } else {
            i4 = iB0;
        }
        this.f13648g = true;
        this.f13649h = jElapsedRealtime;
        this.f13643b = objF;
        this.f13644c = i4;
        this.f13645d = iA2;
        this.f13646e = jX1;
        this.f13647f = jMax;
        aq0Var.f(1);
        aq0Var.f6314a.sendEmptyMessageDelayed(1, i10);
    }
}
