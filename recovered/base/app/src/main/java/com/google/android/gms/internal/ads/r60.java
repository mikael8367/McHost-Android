package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12333a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f12334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g70 f12335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f12336d;

    public r60(mt1 mt1Var, g70 g70Var, mt1 mt1Var2) {
        this.f12334b = mt1Var;
        this.f12335c = g70Var;
        this.f12336d = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f12333a) {
            case 0:
                return new q60(0, (Context) this.f12336d.zzb(), ((k20) this.f12334b).a(), this.f12335c.a());
            default:
                return new yf0((gg0) this.f12334b.zzb(), this.f12335c.a(), (String) this.f12336d.zzb());
        }
    }

    public r60(mt1 mt1Var, rt1 rt1Var, g70 g70Var) {
        this.f12336d = mt1Var;
        this.f12334b = rt1Var;
        this.f12335c = g70Var;
    }
}
