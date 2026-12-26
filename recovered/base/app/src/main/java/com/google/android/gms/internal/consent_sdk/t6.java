package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends u6 {
    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.f16118a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.f16118a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final void c(Object obj, long j, boolean z2) {
        if (v6.f16132g) {
            v6.c(obj, j, z2 ? (byte) 1 : (byte) 0);
        } else {
            v6.d(obj, j, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final void d(Object obj, long j, byte b10) {
        if (v6.f16132g) {
            v6.c(obj, j, b10);
        } else {
            v6.d(obj, j, b10);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final void e(Object obj, long j, double d10) {
        this.f16118a.putLong(obj, j, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final void f(Object obj, long j, float f10) {
        this.f16118a.putInt(obj, j, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.u6
    public final boolean g(Object obj, long j) {
        return v6.f16132g ? v6.m(obj, j) : v6.n(obj, j);
    }
}
