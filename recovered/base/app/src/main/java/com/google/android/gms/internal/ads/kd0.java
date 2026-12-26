package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kd0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0.m f9784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final se0 f9786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f9787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qf f9788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a8.a f9789g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ji0 f9791i;
    public final wt0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final oi0 f9792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final tq0 f9793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t60 f9794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r91 f9795n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd0 f9783a = new fd0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qp f9790h = new qp();

    public kd0(jd0 jd0Var) {
        this.f9785c = jd0Var.f9371b;
        this.f9787e = jd0Var.f9374e;
        this.f9788f = jd0Var.f9375f;
        this.f9789g = jd0Var.f9376g;
        this.f9784b = jd0Var.f9370a;
        this.f9791i = jd0Var.f9373d;
        this.j = jd0Var.f9377h;
        this.f9786d = jd0Var.f9372c;
        this.f9792k = jd0Var.f9378i;
        this.f9793l = jd0Var.j;
        this.f9794m = jd0Var.f9379k;
    }

    public final synchronized ListenableFuture a(String str, JSONObject jSONObject) {
        r91 r91Var = this.f9795n;
        if (r91Var == null) {
            return na1.f10830b;
        }
        return r41.T(r91Var, new v50(2, this, str, jSONObject), this.f9787e);
    }

    public final synchronized void b(String str, tp tpVar) {
        r91 r91Var = this.f9795n;
        if (r91Var == null) {
            return;
        }
        u50 u50Var = new u50(3, this, str, tpVar);
        r91Var.a(new ka1(0, r91Var, u50Var), this.f9787e);
    }

    public final synchronized void c(String str, tp tpVar) {
        r91 r91Var = this.f9795n;
        if (r91Var == null) {
            return;
        }
        bc0 bc0Var = new bc0(this, str, tpVar);
        r91Var.a(new ka1(0, r91Var, bc0Var), this.f9787e);
    }

    public final synchronized void d(Map map) {
        r91 r91Var = this.f9795n;
        if (r91Var == null) {
            return;
        }
        wy0 wy0Var = new wy0(this, map);
        r91Var.a(new ka1(0, r91Var, wy0Var), this.f9787e);
    }
}
