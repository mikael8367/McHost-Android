package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w40 extends q50 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f14071l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f14072m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u00 f14073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final iq0 f14074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p50 f14075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final mb0 f14076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w90 f14077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final jt1 f14078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Executor f14079t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public v7.e3 f14080u;

    public w40(ib ibVar, Context context, iq0 iq0Var, View view, u00 u00Var, p50 p50Var, mb0 mb0Var, w90 w90Var, jt1 jt1Var, Executor executor) {
        super(ibVar);
        this.f14071l = context;
        this.f14072m = view;
        this.f14073n = u00Var;
        this.f14074o = iq0Var;
        this.f14075p = p50Var;
        this.f14076q = mb0Var;
        this.f14077r = w90Var;
        this.f14078s = jt1Var;
        this.f14079t = executor;
    }

    @Override // com.google.android.gms.internal.ads.q50
    public final void a() {
        this.f14079t.execute(new g40(this, 2));
        super.a();
    }

    public final iq0 c() {
        v7.e3 e3Var = this.f14080u;
        if (e3Var != null) {
            return e3Var.E ? new iq0(-3, 0, true) : new iq0(e3Var.f34069e, e3Var.f34066b, false);
        }
        hq0 hq0Var = this.f11927b;
        if (hq0Var.f8734c0) {
            for (String str : hq0Var.f8729a) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.f14072m;
            return new iq0(view.getWidth(), view.getHeight(), false);
        }
        return (iq0) hq0Var.f8760r.get(0);
    }

    public final int d() {
        ul ulVar = yl.f15102m9;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && this.f11927b.g0) {
            if (!((Boolean) rVar.f34169c.a(yl.f15118n9)).booleanValue()) {
                return 0;
            }
        }
        return ((jq0) this.f11926a.f10971b.f8822c).f9468c;
    }
}
