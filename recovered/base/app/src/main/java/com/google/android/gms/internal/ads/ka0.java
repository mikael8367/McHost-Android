package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ka0 implements b80, y7.k, t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u00 f9765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f9766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f9767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final si0 f9768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ti0 f9769f;

    public ka0(Context context, u00 u00Var, hq0 hq0Var, a8.a aVar, si0 si0Var) {
        this.f9764a = context;
        this.f9765b = u00Var;
        this.f9766c = hq0Var;
        this.f9767d = aVar;
        this.f9768e = si0Var;
    }

    public final boolean a() {
        av0 av0Var;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.A6)).booleanValue()) {
            return false;
        }
        si0 si0Var = this.f9768e;
        synchronized (si0Var) {
            av0Var = si0Var.f12857f;
        }
        return av0Var != null;
    }

    @Override // y7.k
    public final void t2(int i4) {
        this.f9769f = null;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        u00 u00Var;
        if (a()) {
            this.f9768e.c();
        } else {
            if (this.f9769f == null || (u00Var = this.f9765b) == null) {
                return;
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.D6)).booleanValue()) {
                u00Var.c("onSdkImpression", new q.e(0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final void zzg() {
        u00 u00Var;
        hq0 hq0Var = this.f9766c;
        if (!hq0Var.T || (u00Var = this.f9765b) == null) {
            return;
        }
        u7.k kVar = u7.k.C;
        o90 o90Var = kVar.f33329x;
        o90 o90Var2 = kVar.f33329x;
        o90Var.getClass();
        if (o90.e(this.f9764a)) {
            if (a()) {
                this.f9768e.b();
                return;
            }
            a8.a aVar = this.f9767d;
            int i4 = aVar.f275b;
            int i10 = aVar.f276c;
            int i11 = 1;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 1 + String.valueOf(i10).length());
            sb2.append(i4);
            sb2.append(".");
            sb2.append(i10);
            String string = sb2.toString();
            sq0 sq0Var = hq0Var.V;
            String str = sq0Var.f() + (-1) != 1 ? "javascript" : null;
            int i12 = 2;
            if (sq0Var.f() == 1) {
                i11 = 3;
            } else {
                i12 = hq0Var.Y == 2 ? 4 : 1;
            }
            ti0 ti0VarK = o90.k(i12, i11, u00Var.zzD(), string, str, hq0Var.f8749l0);
            this.f9769f = ti0VarK;
            if (ti0VarK != null) {
                uu0 uu0Var = ti0VarK.f13264a;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15313z6)).booleanValue()) {
                    WebView webViewZzD = u00Var.zzD();
                    o90Var2.getClass();
                    o90.i(uu0Var, webViewZzD);
                    ArrayList arrayListA0 = u00Var.a0();
                    int size = arrayListA0.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Object obj = arrayListA0.get(i13);
                        i13++;
                        u7.k.C.f33329x.getClass();
                        o90.p(new ka1(26, uu0Var, (View) obj));
                    }
                } else {
                    View viewB = u00Var.B();
                    o90Var2.getClass();
                    o90.i(uu0Var, viewB);
                }
                u00Var.d0(this.f9769f);
                u7.k.C.f33329x.getClass();
                o90.h(uu0Var);
                u00Var.c("onSdkLoaded", new q.e(0));
            }
        }
    }

    @Override // y7.k
    public final void zzh() {
        u00 u00Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.D6)).booleanValue() || (u00Var = this.f9765b) == null) {
            return;
        }
        if (this.f9769f != null || a()) {
            if (this.f9769f != null) {
                u00Var.c("onSdkImpression", new q.e(0));
            } else {
                this.f9768e.c();
            }
        }
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void g1() {
    }

    @Override // y7.k
    public final void i0() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }
}
