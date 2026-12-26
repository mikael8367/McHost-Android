package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r31 implements q31, xz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f12293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bz0 f12294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ra1 f12295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f12296e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ListenableFuture f12297f = r41.f("E");

    public r31(Context context, a41 a41Var, bz0 bz0Var, ra1 ra1Var) {
        this.f12292a = context;
        this.f12293b = a41Var;
        this.f12294c = bz0Var;
        this.f12295d = ra1Var;
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
        d(map);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
        d(map);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void c(HashMap map, Context context, View view) {
        d(map);
    }

    public final void d(HashMap map) {
        synchronized (this) {
            map.put("ai", this.f12297f);
        }
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        if (this.f12296e.getAndSet(true)) {
            return na1.f10830b;
        }
        return ((jy) this.f12295d).I(new to0(this, 7));
    }
}
