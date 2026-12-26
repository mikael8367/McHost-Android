package com.google.android.gms.internal.measurement;

import android.content.Context;
import cf.hj;
import com.google.android.gms.internal.ads.ur;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ib {
    public static final Object j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReference f17321k = new AtomicReference();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile ib f17322l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ka.j f17323m = hj.m(c1.f17077f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bf.x0 f17324a = new bf.x0(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.j f17326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ka.j f17327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ka.j f17328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ka.j f17329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final fe f17330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ka.j f17331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vd f17332i;

    public ib(Context context, ka.j jVar, ka.j jVar2, ka.j jVar3, ka.j jVar4, ka.j jVar5) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        jVar.getClass();
        jVar2.getClass();
        jVar3.getClass();
        jVar4.getClass();
        jVar5.getClass();
        ka.j jVarM = hj.m(jVar);
        ka.j jVarM2 = hj.m(jVar2);
        ka.j jVarM3 = hj.m(new lb(jVar3, 0));
        ka.j jVarM4 = hj.m(jVar4);
        ka.j jVarM5 = hj.m(jVar5);
        this.f17325b = applicationContext;
        this.f17326c = jVarM;
        this.f17327d = jVarM2;
        this.f17328e = jVarM3;
        this.f17329f = jVarM4;
        this.f17330g = new fe(applicationContext, jVarM, jVarM4, jVarM2);
        this.f17331h = jVarM5;
        this.f17332i = new vd(applicationContext, jVarM, jVarM3, jVarM2);
    }

    public static void b() {
        synchronized (za.f17858c) {
        }
        if (f17321k.get() == null && za.f17859d == null) {
            za.f17859d = new ur(4);
        }
    }

    public final pa.s0 a() {
        return (pa.s0) this.f17326c.get();
    }
}
