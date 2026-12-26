package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gz1 implements zz1, hy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u50 f8462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bc0 f8463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jz1 f8464d;

    public gz1(jz1 jz1Var, Object obj) {
        this.f8464d = jz1Var;
        Object obj2 = null;
        this.f8462b = new u50(29, (CopyOnWriteArrayList) jz1Var.f7809c.f13492c, obj2);
        this.f8463c = new bc0(23, (CopyOnWriteArrayList) jz1Var.f7810d.f6536c, obj2, false);
        this.f8461a = obj;
    }

    public final boolean a(vz1 vz1Var) {
        vz1 vz1VarV;
        Object obj = this.f8461a;
        jz1 jz1Var = this.f8464d;
        if (vz1Var != null) {
            vz1VarV = jz1Var.v(obj, vz1Var);
            if (vz1VarV == null) {
                return false;
            }
        } else {
            vz1VarV = null;
        }
        jz1Var.u(obj);
        u50 u50Var = this.f8462b;
        u50Var.getClass();
        if (!Objects.equals((vz1) u50Var.f13491b, vz1VarV)) {
            this.f8462b = new u50(29, (CopyOnWriteArrayList) jz1Var.f7809c.f13492c, vz1VarV);
        }
        bc0 bc0Var = this.f8463c;
        bc0Var.getClass();
        if (Objects.equals((vz1) bc0Var.f6535b, vz1VarV)) {
            return true;
        }
        this.f8463c = new bc0(23, (CopyOnWriteArrayList) jz1Var.f7810d.f6536c, vz1VarV, false);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void b(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var, int i10) {
        if (a(vz1Var)) {
            u50 u50Var = this.f8462b;
            g(sz1Var, vz1Var);
            u50Var.getClass();
            u50Var.D(new wc(u50Var, nz1Var, sz1Var, i10));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void c(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        if (a(vz1Var)) {
            u50 u50Var = this.f8462b;
            g(sz1Var, vz1Var);
            u50Var.getClass();
            u50Var.D(new yz1(u50Var, nz1Var, sz1Var, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void d(int i4, vz1 vz1Var, sz1 sz1Var) {
        if (a(vz1Var)) {
            u50 u50Var = this.f8462b;
            g(sz1Var, vz1Var);
            u50Var.getClass();
            u50Var.D(new bc0(25, u50Var, sz1Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void e(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        if (a(vz1Var)) {
            u50 u50Var = this.f8462b;
            g(sz1Var, vz1Var);
            u50Var.getClass();
            u50Var.D(new yz1(u50Var, nz1Var, sz1Var, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void f(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var, IOException iOException, boolean z2) {
        if (a(vz1Var)) {
            u50 u50Var = this.f8462b;
            g(sz1Var, vz1Var);
            u50Var.getClass();
            u50Var.D(new hx0(u50Var, nz1Var, sz1Var, iOException, z2));
        }
    }

    public final void g(sz1 sz1Var, vz1 vz1Var) {
        long j = sz1Var.f13005b;
        jz1 jz1Var = this.f8464d;
        Object obj = this.f8461a;
        jz1Var.w(j, obj);
        jz1Var.w(sz1Var.f13006c, obj);
    }
}
