package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h11 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f8506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f8507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ot1 f8508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ot1 f8509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f8510f;

    public /* synthetic */ h11(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var2, int i4) {
        this.f8505a = i4;
        this.f8506b = ot1Var;
        this.f8507c = mt1Var;
        this.f8508d = ot1Var2;
        this.f8509e = ot1Var3;
        this.f8510f = mt1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8505a) {
            case 0:
                return new g11((zd) this.f8506b.f11405a, (e11) this.f8507c.zzb(), (View) this.f8508d.f11405a, (Activity) this.f8509e.f11405a, (a41) this.f8510f.zzb());
            case 1:
                return new o11((zd) this.f8506b.f11405a, (e11) this.f8507c.zzb(), (Map) this.f8508d.f11405a, (Context) this.f8509e.f11405a, (a41) this.f8510f.zzb(), 0);
            default:
                return new g11((zd) this.f8506b.f11405a, (e11) this.f8507c.zzb(), (jz0) this.f8508d.f11405a, (Map) this.f8509e.f11405a, (a41) this.f8510f.zzb());
        }
    }
}
