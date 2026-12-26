package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rp implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w30 f12479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12480c;

    public /* synthetic */ rp(w30 w30Var, String str, int i4) {
        this.f12478a = i4;
        this.f12479b = w30Var;
        this.f12480c = str;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        int i4 = this.f12478a;
        String str = this.f12480c;
        w30 w30Var = this.f12479b;
        switch (i4) {
            case 0:
                String str2 = (String) obj;
                np npVar = sp.f12872a;
                return (((Boolean) v7.r.f34166e.f34169c.a(yl.Nb)).booleanValue() && w30Var != null && w30.b(str)) ? w30Var.a(str2, v7.p.f34156g.f34161e) : r41.f(str2);
            default:
                ((jy) w30Var.f14054e).k(new ka1(17, w30Var, (Throwable) obj));
                return r41.f(str);
        }
    }
}
