package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iv0 implements lv0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final iv0 f9182e = new iv0(new mv0(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9186d;

    public iv0(mv0 mv0Var) {
        this.f9186d = mv0Var;
    }

    @Override // com.google.android.gms.internal.ads.lv0
    public void a(boolean z2) {
        if (!this.f9184b && z2) {
            Date date = new Date();
            Date date2 = (Date) this.f9185c;
            if (date2 == null || date.after(date2)) {
                this.f9185c = date;
                if (this.f9183a) {
                    Iterator it = Collections.unmodifiableCollection(kv0.f9925c.f9927b).iterator();
                    while (it.hasNext()) {
                        uv0 uv0Var = ((uu0) it.next()).f13689d;
                        Date date3 = (Date) this.f9185c;
                        uv0Var.f(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f9184b = z2;
    }

    public iv0(zq0 zq0Var, tk0 tk0Var, ip0 ip0Var) {
        this.f9183a = false;
        this.f9184b = false;
        this.f9185c = ip0Var;
        ListenableFuture listenableFutureS = ((vf) tk0Var.f13270b).s(ip0Var.f9121b, ip0Var.f9120a, null);
        zr zrVar = new zr(this, tk0Var, zq0Var, ip0Var, 5);
        Executor executor = ip0Var.f9124e;
        this.f9186d = r41.Q(r41.T(listenableFutureS, zrVar, executor), Exception.class, new mq(this, tk0Var), executor);
    }
}
