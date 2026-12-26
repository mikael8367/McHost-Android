package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t31 implements q31, xz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a41 f13088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ra1 f13089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bz0 f13090d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oz0 f13092f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f13091e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ListenableFuture f13093g = na1.f10830b;

    public t31(Context context, a41 a41Var, ra1 ra1Var, bz0 bz0Var, oz0 oz0Var) {
        this.f13087a = context;
        this.f13088b = a41Var;
        this.f13089c = ra1Var;
        this.f13090d = bz0Var;
        this.f13092f = oz0Var;
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
        map.put("gs", this.f13093g);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
        map.put("gs", this.f13093g);
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void c(HashMap map, Context context, View view) {
        map.put("gs", this.f13093g);
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        if (this.f13091e.getAndSet(true)) {
            return na1.f10830b;
        }
        if (!this.f13090d.V()) {
            return na1.f10830b;
        }
        za1 za1Var = new za1();
        this.f13093g = za1Var;
        this.f13088b.f(53, new yo0(8, this, za1Var));
        return na1.f10830b;
    }
}
