package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cz0 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7061b;

    public cz0(float f10, float f11) {
        boolean z2 = false;
        if (f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f) {
            z2 = true;
        }
        iz.u("Invalid latitude or longitude", z2);
        this.f7060a = f10;
        this.f7061b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cz0.class == obj.getClass()) {
            cz0 cz0Var = (cz0) obj;
            if (this.f7060a == cz0Var.f7060a && this.f7061b == cz0Var.f7061b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7061b) + ((Float.hashCode(this.f7060a) + 527) * 31);
    }

    public final String toString() {
        float f10 = this.f7060a;
        int length = String.valueOf(f10).length();
        float f11 = this.f7061b;
        StringBuilder sb2 = new StringBuilder(length + 26 + String.valueOf(f11).length());
        sb2.append("xyz: latitude=");
        sb2.append(f10);
        sb2.append(", longitude=");
        sb2.append(f11);
        return sb2.toString();
    }
}
