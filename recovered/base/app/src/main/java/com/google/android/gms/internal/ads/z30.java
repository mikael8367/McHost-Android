package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z30 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y50 f15536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f15537c;

    public /* synthetic */ z30(y50 y50Var, rt1 rt1Var, int i4) {
        this.f15535a = i4;
        this.f15536b = y50Var;
        this.f15537c = rt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f15535a) {
            case 0:
                return new y30(this.f15536b.a(), ((l20) this.f15537c).zzb());
            case 1:
                return new x90(this.f15536b.a(), (wt0) this.f15537c.zzb());
            default:
                return new t90((Context) this.f15537c.zzb(), new HashSet(), this.f15536b.a());
        }
    }

    public z30(mt1 mt1Var, y50 y50Var) {
        this.f15535a = 2;
        this.f15537c = mt1Var;
        this.f15536b = y50Var;
    }
}
