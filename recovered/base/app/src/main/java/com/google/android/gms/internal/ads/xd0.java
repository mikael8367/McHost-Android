package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i70 f14521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u90 f14522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y70 f14523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e80 f14524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i80 f14525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z80 f14526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f14527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t90 f14528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n40 f14529i;
    public final u7.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final bx f14530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final qf f14531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u80 f14532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ji0 f14533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final wt0 f14534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final se0 f14535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final w30 f14536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final be0 f14537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final df0 f14538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final z60 f14539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u60 f14540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final t60 f14541v;

    public xd0(i70 i70Var, y70 y70Var, e80 e80Var, i80 i80Var, z80 z80Var, Executor executor, t90 t90Var, n40 n40Var, u7.a aVar, bx bxVar, qf qfVar, u80 u80Var, ji0 ji0Var, wt0 wt0Var, se0 se0Var, u90 u90Var, w30 w30Var, be0 be0Var, df0 df0Var, z60 z60Var, u60 u60Var, t60 t60Var) {
        this.f14521a = i70Var;
        this.f14523c = y70Var;
        this.f14524d = e80Var;
        this.f14525e = i80Var;
        this.f14526f = z80Var;
        this.f14527g = executor;
        this.f14528h = t90Var;
        this.f14529i = n40Var;
        this.j = aVar;
        this.f14530k = bxVar;
        this.f14531l = qfVar;
        this.f14532m = u80Var;
        this.f14533n = ji0Var;
        this.f14534o = wt0Var;
        this.f14535p = se0Var;
        this.f14522b = u90Var;
        this.f14536q = w30Var;
        this.f14537r = be0Var;
        this.f14538s = df0Var;
        this.f14539t = z60Var;
        this.f14540u = u60Var;
        this.f14541v = t60Var;
    }

    public static final my b(u00 u00Var, String str, String str2, qe0 qe0Var, qs0 qs0Var) {
        ul ulVar = yl.Y2;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            hc.u(u7.k.C.f33316k, qe0Var, "rendering-webview-load-html-start");
        }
        my myVar = new my();
        if (((Boolean) rVar.f34169c.a(yl.f15283xa)).booleanValue()) {
            ms0 ms0VarC = ms0.c(u00Var.getContext(), 112);
            ms0VarC.zza();
            yv0.N(myVar, qs0Var, ms0VarC, false);
        }
        u00Var.P().C = new u50(4, (Object) qe0Var, (Object) myVar, false);
        u00Var.p0(str, str2);
        return myVar;
    }

    public final void a(u00 u00Var, boolean z2, vp vpVar, qe0 qe0Var) {
        of ofVar;
        ul ulVar = yl.Y2;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            hc.u(u7.k.C.f33316k, qe0Var, "rendering-configure-webview-start");
        }
        u00Var.P().j(new v7.a() { // from class: com.google.android.gms.internal.ads.wd0
            @Override // v7.a
            public final /* synthetic */ void u() {
                this.f14169a.f14521a.u();
            }
        }, this.f14524d, this.f14525e, new lp() { // from class: com.google.android.gms.internal.ads.ud0
            @Override // com.google.android.gms.internal.ads.lp
            public final /* synthetic */ void y(String str, String str2) {
                this.f13568a.f14526f.y(str, str2);
            }
        }, new hd0(this, 2), z2, vpVar, this.j, new dl0(this, 23), this.f14530k, this.f14533n, this.f14534o, this.f14535p, null, this.f14522b, null, null, null, this.f14536q, this.f14538s, this.f14539t, this.f14540u, this.f14541v);
        u00Var.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.gms.internal.ads.vd0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                xd0 xd0Var = this.f13870a;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Nb)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
                    xd0Var.f14537r.f6550a = motionEvent;
                }
                xd0Var.j.f33281b = true;
                if (view == null) {
                    return false;
                }
                view.performClick();
                return false;
            }
        });
        u00Var.setOnClickListener(new au(this));
        if (((Boolean) wlVar2.a(yl.H3)).booleanValue() && (ofVar = this.f14531l.f12042b) != null) {
            ofVar.g(u00Var.B());
        }
        t90 t90Var = this.f14528h;
        Executor executor = this.f14527g;
        t90Var.r1(u00Var, executor);
        t90Var.r1(new tc0(u00Var, 2), executor);
        t90Var.A1(u00Var.B());
        u00Var.C0("/trackActiveViewUnit", new qp(5, this, u00Var));
        n40 n40Var = this.f14529i;
        n40Var.getClass();
        n40Var.F = new WeakReference(u00Var);
        if (((Boolean) wlVar2.a(ulVar)).booleanValue()) {
            hc.u(u7.k.C.f33316k, qe0Var, "rendering-configure-webview-end");
        }
    }
}
