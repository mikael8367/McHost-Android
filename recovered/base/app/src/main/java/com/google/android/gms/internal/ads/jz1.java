package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class jz1 extends ez1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f9580i = new HashMap();
    public Handler j;

    @Override // com.google.android.gms.internal.ads.ez1
    public final void g() {
        for (hz1 hz1Var : this.f9580i.values()) {
            hz1Var.f8846a.o(hz1Var.f8847b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void i() {
        for (hz1 hz1Var : this.f9580i.values()) {
            hz1Var.f8846a.p(hz1Var.f8847b);
        }
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public void j() {
        HashMap map = this.f9580i;
        for (hz1 hz1Var : map.values()) {
            ez1 ez1Var = hz1Var.f8846a;
            ez1Var.q(hz1Var.f8847b);
            gz1 gz1Var = hz1Var.f8848c;
            ez1Var.l(gz1Var);
            ez1Var.m(gz1Var);
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public void r() {
        Iterator it = this.f9580i.values().iterator();
        while (it.hasNext()) {
            ((hz1) it.next()).f8846a.r();
        }
    }

    public abstract void s(Object obj, ez1 ez1Var, oh ohVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.fz1, com.google.android.gms.internal.ads.wz1] */
    public final void t(final Integer num, ez1 ez1Var) {
        HashMap map = this.f9580i;
        iz.l(!map.containsKey(num));
        ?? r7 = new wz1() { // from class: com.google.android.gms.internal.ads.fz1
            @Override // com.google.android.gms.internal.ads.wz1
            public final /* synthetic */ void a(ez1 ez1Var2, oh ohVar) {
                this.f8140a.s(num, ez1Var2, ohVar);
            }
        };
        gz1 gz1Var = new gz1(this, num);
        map.put(num, new hz1(ez1Var, r7, gz1Var));
        Handler handler = this.j;
        handler.getClass();
        u50 u50Var = ez1Var.f7809c;
        u50Var.getClass();
        ((CopyOnWriteArrayList) u50Var.f13492c).add(new xz1(handler, gz1Var));
        this.j.getClass();
        bc0 bc0Var = ez1Var.f7810d;
        bc0Var.getClass();
        ((CopyOnWriteArrayList) bc0Var.f6536c).add(new gy1(gz1Var));
        qw1 qw1Var = this.f7813g;
        qw1Var.getClass();
        a0 a0Var = this.f7814h;
        a0Var.getClass();
        ez1Var.n(r7, qw1Var, a0Var);
        if (this.f7808b.isEmpty()) {
            ez1Var.p(r7);
        }
    }

    public abstract vz1 v(Object obj, vz1 vz1Var);

    public void u(Object obj) {
    }

    public void w(long j, Object obj) {
    }
}
