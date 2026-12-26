package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n11 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f10739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f10740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f10741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f10742e;

    public /* synthetic */ n11(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2, int i4) {
        this.f10738a = i4;
        this.f10739b = ot1Var;
        this.f10740c = mt1Var;
        this.f10741d = ot1Var2;
        this.f10742e = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10738a) {
            case 0:
                return new m11((zd) this.f10739b.f11405a, (e11) this.f10740c.zzb(), (Context) this.f10741d.zzb(), (a41) this.f10742e.zzb(), 0);
            case 1:
                return new m11((zd) this.f10739b.f11405a, (e11) this.f10740c.zzb(), (bz0) this.f10741d.zzb(), (a41) this.f10742e.zzb());
            default:
                return new m11((zd) this.f10739b.f11405a, (e11) this.f10740c.zzb(), (Context) this.f10741d.zzb(), (a41) this.f10742e.zzb(), 1);
        }
    }
}
