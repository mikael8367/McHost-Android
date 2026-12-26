package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xn0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rt1 f14604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f14606c;

    public xn0(mt1 mt1Var, mt1 mt1Var2, e20 e20Var) {
        this.f14604a = mt1Var;
        this.f14605b = mt1Var2;
        this.f14606c = e20Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final jm0 zzb() {
        return new jm0(2, (ApplicationInfo) this.f14604a.zzb(), (PackageInfo) this.f14605b.zzb(), ((e20) this.f14606c).a());
    }
}
