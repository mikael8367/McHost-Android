package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n3 extends o3 {
    @Override // com.google.android.gms.internal.play_billing.o3
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.f18061a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.f18061a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final void c(Object obj, long j, boolean z2) {
        if (p3.f18079g) {
            p3.c(obj, j, z2 ? (byte) 1 : (byte) 0);
        } else {
            p3.d(obj, j, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final void d(Object obj, long j, byte b10) {
        if (p3.f18079g) {
            p3.c(obj, j, b10);
        } else {
            p3.d(obj, j, b10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final void e(Object obj, long j, double d10) {
        this.f18061a.putLong(obj, j, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final void f(Object obj, long j, float f10) {
        this.f18061a.putInt(obj, j, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.o3
    public final boolean g(Object obj, long j) {
        return p3.f18079g ? p3.m(obj, j) : p3.n(obj, j);
    }
}
