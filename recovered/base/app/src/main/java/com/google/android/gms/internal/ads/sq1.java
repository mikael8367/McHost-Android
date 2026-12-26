package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sq1 extends xo1 {
    @Override // com.google.android.gms.internal.ads.xo1
    public final boolean E(long j, Object obj) {
        return uq1.f13665e ? uq1.j(j, obj) : uq1.k(j, obj);
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void G(Object obj, long j, boolean z2) {
        if (uq1.f13665e) {
            uq1.l(obj, j, z2);
        } else {
            uq1.m(obj, j, z2);
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final float H(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f14613a).getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void M(Object obj, long j, float f10) {
        ((Unsafe) this.f14613a).putInt(obj, j, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final double Y0(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f14613a).getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void b1(Object obj, long j, double d10) {
        ((Unsafe) this.f14613a).putLong(obj, j, Double.doubleToLongBits(d10));
    }
}
