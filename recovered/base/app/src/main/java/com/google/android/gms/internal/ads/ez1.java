package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ez1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7807a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f7808b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u50 f7809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bc0 f7810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f7811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public oh f7812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public qw1 f7813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a0 f7814h;

    public ez1() {
        Object obj = null;
        this.f7809c = new u50(29, new CopyOnWriteArrayList(), obj);
        this.f7810d = new bc0(23, new CopyOnWriteArrayList(), obj, false);
    }

    public abstract void a(x4 x4Var);

    public abstract void b(uz1 uz1Var);

    public abstract uz1 c(vz1 vz1Var, w wVar, long j);

    public abstract x4 f();

    public abstract void h(wt1 wt1Var);

    public abstract void j();

    public final void k(oh ohVar) {
        this.f7812f = ohVar;
        ArrayList arrayList = this.f7807a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((wz1) arrayList.get(i4)).a(this, ohVar);
        }
    }

    public final void l(zz1 zz1Var) {
        CopyOnWriteArrayList<xz1> copyOnWriteArrayList = (CopyOnWriteArrayList) this.f7809c.f13492c;
        for (xz1 xz1Var : copyOnWriteArrayList) {
            if (xz1Var.f14681b == zz1Var) {
                copyOnWriteArrayList.remove(xz1Var);
            }
        }
    }

    public final void m(hy1 hy1Var) {
        CopyOnWriteArrayList<gy1> copyOnWriteArrayList = (CopyOnWriteArrayList) this.f7810d.f6536c;
        for (gy1 gy1Var : copyOnWriteArrayList) {
            if (gy1Var.f8454a == hy1Var) {
                copyOnWriteArrayList.remove(gy1Var);
            }
        }
    }

    public final void n(wz1 wz1Var, qw1 qw1Var, a0 a0Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f7811e;
        boolean z2 = true;
        if (looper != null && looper != looperMyLooper) {
            z2 = false;
        }
        iz.l(z2);
        this.f7813g = qw1Var;
        this.f7814h = a0Var;
        oh ohVar = this.f7812f;
        this.f7807a.add(wz1Var);
        if (this.f7811e != null) {
            if (ohVar != null) {
                o(wz1Var);
                wz1Var.a(this, ohVar);
                return;
            }
            return;
        }
        this.f7811e = looperMyLooper;
        this.f7808b.add(wz1Var);
        c0 c0Var = (c0) a0Var;
        c0Var.getClass();
        h(c0Var);
    }

    public final void o(wz1 wz1Var) {
        this.f7811e.getClass();
        HashSet hashSet = this.f7808b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(wz1Var);
        if (zIsEmpty) {
            g();
        }
    }

    public final void p(wz1 wz1Var) {
        HashSet hashSet = this.f7808b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(wz1Var);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        i();
    }

    public final void q(wz1 wz1Var) {
        ArrayList arrayList = this.f7807a;
        arrayList.remove(wz1Var);
        if (!arrayList.isEmpty()) {
            p(wz1Var);
            return;
        }
        this.f7811e = null;
        this.f7812f = null;
        this.f7813g = null;
        this.f7808b.clear();
        j();
    }

    public abstract void r();

    public void d() {
    }

    public void e() {
    }

    public void g() {
    }

    public void i() {
    }
}
