package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v11 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13741a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f13742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f13743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f13744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ot1 f13745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f13746f;

    public v11(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, ot1 ot1Var2, mt1 mt1Var3) {
        this.f13742b = ot1Var;
        this.f13743c = mt1Var;
        this.f13744d = mt1Var2;
        this.f13745e = ot1Var2;
        this.f13746f = mt1Var3;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f13741a) {
            case 0:
                return new r11((zd) this.f13742b.f11405a, (e11) this.f13743c.zzb(), (Map) this.f13745e.f11405a, (DisplayMetrics) this.f13744d.zzb(), (a41) this.f13746f.zzb());
            default:
                return new g11((zd) this.f13742b.f11405a, (e11) this.f13743c.zzb(), (DisplayMetrics) this.f13744d.zzb(), (View) this.f13745e.f11405a, (a41) this.f13746f.zzb());
        }
    }

    public v11(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2, mt1 mt1Var3) {
        this.f13742b = ot1Var;
        this.f13743c = mt1Var;
        this.f13745e = ot1Var2;
        this.f13744d = mt1Var2;
        this.f13746f = mt1Var3;
    }
}
