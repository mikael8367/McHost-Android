package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j11 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f9245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f9246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ot1 f9247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f9248e;

    public /* synthetic */ j11(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2, int i4) {
        this.f9244a = i4;
        this.f9245b = ot1Var;
        this.f9246c = mt1Var;
        this.f9247d = ot1Var2;
        this.f9248e = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f9244a) {
            case 0:
                return new i11((zd) this.f9245b.f11405a, (Map) this.f9247d.f11405a, (bz0) this.f9246c.zzb(), (a41) this.f9248e.zzb());
            case 1:
                return new q11((zd) this.f9245b.f11405a, (e11) this.f9246c.zzb(), (Map) this.f9247d.f11405a, (a41) this.f9248e.zzb(), 0);
            default:
                return new q11((zd) this.f9245b.f11405a, (e11) this.f9246c.zzb(), (Map) this.f9247d.f11405a, (a41) this.f9248e.zzb(), 1);
        }
    }

    public j11(ot1 ot1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var) {
        this.f9244a = 0;
        this.f9245b = ot1Var;
        this.f9247d = ot1Var2;
        this.f9246c = ot1Var3;
        this.f9248e = mt1Var;
    }
}
