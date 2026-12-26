package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class xo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14613a;

    public void C() {
        if (b0() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (b0() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract void D(byte[] bArr, int i4, int i10);

    public abstract boolean E(long j, Object obj);

    public abstract void F(int i4, int i10);

    public abstract void G(Object obj, long j, boolean z2);

    public abstract float H(long j, Object obj);

    public abstract void I(int i4, int i10);

    public abstract void J(int i4, long j);

    public abstract void K(int i4, int i10);

    public abstract void M(Object obj, long j, float f10);

    public abstract double Y0(long j, Object obj);

    public abstract void Z0(int i4, int i10);

    public abstract void a1(int i4, long j);

    public abstract int b0();

    public abstract void b1(Object obj, long j, double d10);

    public abstract void c1(int i4, long j);

    public abstract int d1();

    public abstract void e1(int i4, boolean z2);

    public abstract int f1();

    public abstract void h1(int i4, String str);

    public abstract void i1(int i4, qo1 qo1Var);

    public abstract void j1(qo1 qo1Var);

    public abstract boolean k1();

    public abstract void l1(int i4, byte[] bArr);

    public abstract void m1();

    public abstract void n1(ho1 ho1Var);

    public abstract void o1(byte b10);

    public abstract oh p1();

    public abstract void q1(int i4);

    public synchronized void r1(Object obj, Executor executor) {
        ((HashMap) this.f14613a).put(obj, executor);
    }

    public abstract void s1(int i4);

    public abstract int t1();

    public abstract void u1(int i4);

    public synchronized void v1(f90 f90Var) {
        for (Map.Entry entry : ((HashMap) this.f14613a).entrySet()) {
            ((Executor) entry.getValue()).execute(new ka1(19, f90Var, entry.getKey()));
        }
    }

    public abstract void w1(long j);

    public abstract void x1(long j);

    public abstract void y1(String str);

    public abstract void zzl();

    public xo1() {
        this.f14613a = new zg();
    }

    public xo1(View view) {
        this.f14613a = new WeakReference(view);
    }

    public xo1(Set set) {
        this.f14613a = new HashMap();
        synchronized (this) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                s90 s90Var = (s90) it.next();
                synchronized (this) {
                    r1(s90Var.f12749a, s90Var.f12750b);
                }
            }
        }
    }
}
