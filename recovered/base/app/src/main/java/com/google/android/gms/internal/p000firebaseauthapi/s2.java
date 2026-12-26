package com.google.android.gms.internal.p000firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends t2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16799b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s2(Unsafe unsafe, int i4) {
        super(unsafe);
        this.f16799b = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final double a(Object obj, long j) {
        switch (this.f16799b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(j(j, obj));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final void c(Object obj, long j, double d10) {
        switch (this.f16799b) {
            case 0:
                e(obj, j, Double.doubleToLongBits(d10));
                break;
            default:
                e(obj, j, Double.doubleToLongBits(d10));
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final void d(Object obj, long j, float f10) {
        switch (this.f16799b) {
            case 0:
                b(obj, Float.floatToIntBits(f10), j);
                break;
            default:
                b(obj, Float.floatToIntBits(f10), j);
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final void f(Object obj, long j, boolean z2) {
        switch (this.f16799b) {
            case 0:
                if (!u2.f16860e) {
                    u2.h(obj, j, z2);
                } else {
                    u2.e(obj, j, z2);
                }
                break;
            default:
                if (!u2.f16860e) {
                    u2.h(obj, j, z2);
                } else {
                    u2.e(obj, j, z2);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final float g(Object obj, long j) {
        switch (this.f16799b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(i(j, obj));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t2
    public final boolean h(long j, Object obj) {
        switch (this.f16799b) {
            case 0:
                if (u2.f16860e) {
                    if (((byte) (u2.f16858c.i((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else {
                    if (((byte) (u2.f16858c.i((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                        return false;
                    }
                }
                return true;
            default:
                if (u2.f16860e) {
                    if (((byte) (u2.f16858c.i((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else {
                    if (((byte) (u2.f16858c.i((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                        return false;
                    }
                }
                return true;
        }
    }
}
