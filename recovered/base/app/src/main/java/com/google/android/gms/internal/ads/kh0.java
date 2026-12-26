package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kh0 implements r80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kx f9829b;

    public kh0(Context context, kx kxVar) {
        this.f9828a = context;
        this.f9829b = kxVar;
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        String str = ((jq0) nq0Var.f10971b.f8822c).f9470e;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kx kxVar = this.f9829b;
        Context context = this.f9828a;
        kxVar.getClass();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15042j1)).booleanValue() && kxVar.a(context) && kx.g(context)) {
            synchronized (kxVar.j) {
            }
        }
        kxVar.h(context, null, "_aq", str);
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
    }
}
