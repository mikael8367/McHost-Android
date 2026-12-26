package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends u2 {
    @Override // com.google.android.gms.internal.measurement.u2
    public final void b(Object obj, long j, byte b10) {
        if (v2.f17709f) {
            v2.b(obj, j, b10);
        } else {
            v2.c(obj, j, b10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final boolean d(long j, Object obj) {
        return v2.f17709f ? v2.n(obj, j) : v2.o(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void g(Object obj, long j, boolean z2) {
        if (v2.f17709f) {
            v2.b(obj, j, z2 ? (byte) 1 : (byte) 0);
        } else {
            v2.c(obj, j, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final float h(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f17679a).getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void j(Object obj, long j, float f10) {
        ((Unsafe) this.f17679a).putInt(obj, j, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final double k(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f17679a).getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void l(Object obj, long j, double d10) {
        ((Unsafe) this.f17679a).putLong(obj, j, Double.doubleToLongBits(d10));
    }
}
