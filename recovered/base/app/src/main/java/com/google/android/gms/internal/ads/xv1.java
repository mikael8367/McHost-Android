package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xv1 extends mz1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zg f14652c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv1(yv1 yv1Var, oh ohVar) {
        super(ohVar);
        Objects.requireNonNull(yv1Var);
        this.f14652c = new zg();
    }

    @Override // com.google.android.gms.internal.ads.mz1, com.google.android.gms.internal.ads.oh
    public final og d(int i4, og ogVar, boolean z2) {
        oh ohVar = this.f10727b;
        og ogVarD = ohVar.d(i4, ogVar, z2);
        if (!ohVar.b(ogVarD.f11311c, this.f14652c, 0L).b()) {
            ogVarD.f11313e = true;
            return ogVarD;
        }
        Object obj = ogVar.f11309a;
        Object obj2 = ogVar.f11310b;
        int i10 = ogVar.f11311c;
        long j = ogVar.f11312d;
        ku kuVar = ku.f9913b;
        ogVarD.a(obj, obj2, i10, j, true);
        return ogVarD;
    }
}
