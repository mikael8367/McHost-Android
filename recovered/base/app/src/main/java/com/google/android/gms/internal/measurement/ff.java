package com.google.android.gms.internal.measurement;

import cf.nj;
import com.google.android.gms.internal.ads.p20;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pa.s f17192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p20 f17193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.j7 f17194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v7.n f17195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v7.n f17196f = new v7.n(new d6(this));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f17197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c1 f17198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f17199i;

    public ff(p20 p20Var, pa.s sVar) {
        Object obj = new Object();
        this.f17197g = obj;
        this.f17199i = new ArrayList();
        this.f17193c = p20Var;
        this.f17192b = sVar;
        this.f17191a = (String) p20Var.f11494a;
        this.f17195e = new v7.n(new jf(p20Var, 1));
        this.f17194d = new com.google.android.gms.internal.p000firebaseauthapi.j7(19);
        this.f17198h = new c1(19);
        gd gdVar = new gd(this, 4);
        synchronized (obj) {
            this.f17199i.add(gdVar);
        }
    }

    public final pa.t a(jd jdVar, pa.s0 s0Var) throws Throwable {
        gd gdVar = new gd(jdVar, 3);
        int i4 = lg.f17431a;
        td tdVar = new td(4, wf.a(), gdVar);
        nj njVar = ng.f17498a;
        cf.th.m(njVar, "ticker");
        njVar.v();
        String strConcat = "Update ".concat(String.valueOf(this.f17191a));
        this.f17198h.getClass();
        dg dgVarB = c1.b(strConcat);
        try {
            pa.r rVarV = this.f17196f.v();
            com.google.android.gms.internal.p000firebaseauthapi.j7 j7Var = this.f17194d;
            m6 m6Var = new m6(rVarV, 17);
            pa.d0 d0Var = pa.d0.f29830a;
            j7Var.N(m6Var, d0Var);
            try {
                ListenableFuture listenableFutureN = j7Var.N(lg.a(new w7(this, rVarV, tdVar, s0Var, 3)), d0Var);
                pa.m0.propagateCancellation(listenableFutureN, rVarV);
                pa.m0.e(this.f17192b);
                pa.t tVarF = pa.m0.f(listenableFutureN, new ka.e(), d0Var);
                dgVarB.k(tVarF);
                dgVarB.close();
                return tVarF;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    dgVarB.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
