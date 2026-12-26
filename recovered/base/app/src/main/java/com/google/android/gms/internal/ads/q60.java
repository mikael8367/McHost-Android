package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q60 implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11943d;

    public /* synthetic */ q60(int i4, Object obj, Object obj2, Object obj3) {
        this.f11940a = i4;
        this.f11941b = obj;
        this.f11942c = obj2;
        this.f11943d = obj3;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        switch (this.f11940a) {
            case 0:
                hq0 hq0Var = (hq0) obj;
                z7.g gVar = new z7.g((Context) this.f11941b);
                gVar.f37001c = hq0Var.B;
                gVar.f37004f = hq0Var.C.toString();
                gVar.f37003e = ((a8.a) this.f11942c).f274a;
                gVar.f37002d = ((rq0) this.f11943d).f12493g;
                return gVar;
            case 1:
                u00 u00Var = (u00) this.f11941b;
                if (((hq0) this.f11942c).M) {
                    u00Var.o0();
                }
                r20 r20Var = (r20) this.f11943d;
                u00Var.S0();
                u00Var.onPause();
                return r20Var.T();
            case 2:
                u00 u00Var2 = (u00) this.f11941b;
                if (((hq0) this.f11942c).M) {
                    u00Var2.o0();
                }
                x20 x20Var = (x20) this.f11943d;
                u00Var2.S0();
                u00Var2.onPause();
                return x20Var.T();
            default:
                u00 u00Var3 = (u00) this.f11941b;
                if (((hq0) this.f11942c).M) {
                    u00Var3.o0();
                }
                a30 a30Var = (a30) this.f11943d;
                u00Var3.S0();
                u00Var3.onPause();
                return a30Var.T();
        }
    }
}
