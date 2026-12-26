package com.google.android.gms.internal.ads;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qn0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rt1 f12110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f12111b;

    public qn0(e20 e20Var, mt1 mt1Var) {
        this.f12110a = e20Var;
        this.f12111b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final rm0 zzb() {
        return new rm0(2, ((e20) this.f12110a).a(), (Intent) this.f12111b.zzb());
    }
}
