package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i50 implements b80, t70 {
    public final si0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u00 f8921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hq0 f8922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f8923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ti0 f8924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8925f;

    public i50(Context context, u00 u00Var, hq0 hq0Var, a8.a aVar, si0 si0Var) {
        this.f8920a = context;
        this.f8921b = u00Var;
        this.f8922c = hq0Var;
        this.f8923d = aVar;
        this.C = si0Var;
    }

    public final synchronized void a() {
        u00 u00Var;
        int i4;
        int i10;
        try {
            hq0 hq0Var = this.f8922c;
            if (hq0Var.T && (u00Var = this.f8921b) != null) {
                Context context = this.f8920a;
                u7.k kVar = u7.k.C;
                kVar.f33329x.getClass();
                if (o90.e(context)) {
                    a8.a aVar = this.f8923d;
                    int i11 = aVar.f275b;
                    int i12 = aVar.f276c;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 1 + String.valueOf(i12).length());
                    sb2.append(i11);
                    sb2.append(".");
                    sb2.append(i12);
                    String string = sb2.toString();
                    sq0 sq0Var = hq0Var.V;
                    String str = sq0Var.f() + (-1) != 1 ? "javascript" : null;
                    if (sq0Var.f() == 1) {
                        i4 = 2;
                        i10 = 3;
                    } else if (hq0Var.f8737e == 1) {
                        i4 = 3;
                        i10 = 1;
                    } else {
                        i4 = 1;
                        i10 = 1;
                    }
                    ti0 ti0VarK = o90.k(i4, i10, u00Var.zzD(), string, str, hq0Var.f8749l0);
                    this.f8924e = ti0VarK;
                    if (ti0VarK != null) {
                        uu0 uu0Var = ti0VarK.f13264a;
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15313z6)).booleanValue()) {
                            o90 o90Var = kVar.f33329x;
                            WebView webViewZzD = u00Var.zzD();
                            o90Var.getClass();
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
                            kVar.f33329x.getClass();
                            o90.i(uu0Var, viewB);
                        }
                        u00Var.d0(this.f8924e);
                        u7.k.C.f33329x.getClass();
                        o90.h(uu0Var);
                        this.f8925f = true;
                        u00Var.c("onSdkLoaded", new q.e(0));
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final synchronized void x() {
        boolean z2;
        u00 u00Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.A6)).booleanValue()) {
            si0 si0Var = this.C;
            synchronized (si0Var) {
                z2 = si0Var.f12857f != null;
            }
        }
        if (z2) {
            this.C.c();
            return;
        }
        if (!this.f8925f) {
            a();
        }
        if (!this.f8922c.T || this.f8924e == null || (u00Var = this.f8921b) == null) {
            return;
        }
        u00Var.c("onSdkImpression", new q.e(0));
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final synchronized void zzg() {
        boolean z2;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.A6)).booleanValue()) {
            si0 si0Var = this.C;
            synchronized (si0Var) {
                z2 = si0Var.f12857f != null;
            }
        }
        if (z2) {
            this.C.b();
        } else {
            if (this.f8925f) {
                return;
            }
            a();
        }
    }
}
