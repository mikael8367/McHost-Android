package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6788a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f6789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f6790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y50 f6791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f6792e;

    public c50(hx hxVar, mt1 mt1Var, k20 k20Var, y50 y50Var, g70 g70Var) {
        this.f6789b = mt1Var;
        this.f6790c = k20Var;
        this.f6791d = y50Var;
        this.f6792e = g70Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f6788a) {
            case 0:
                return new s90(new z40((Context) this.f6789b.zzb(), ((k20) this.f6790c).a(), this.f6791d.a(), ((g70) this.f6792e).a(), 0), ky.f9970h);
            default:
                return new s90(new z40((Context) this.f6789b.zzb(), ((k20) this.f6790c).a(), this.f6791d.a(), ((g70) this.f6792e).a(), 1), ky.f9970h);
        }
    }

    public c50(mt1 mt1Var, k20 k20Var, y50 y50Var, g70 g70Var) {
        this.f6789b = mt1Var;
        this.f6790c = k20Var;
        this.f6791d = y50Var;
        this.f6792e = g70Var;
    }
}
