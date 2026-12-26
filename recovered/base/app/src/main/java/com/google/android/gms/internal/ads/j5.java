package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j5 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9277b;

    public j5(int i4, float f10) {
        this.f9276a = f10;
        this.f9277b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j5.class == obj.getClass()) {
            j5 j5Var = (j5) obj;
            if (this.f9276a == j5Var.f9276a && this.f9277b == j5Var.f9277b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return s.f0.d(this.f9276a, 527, 31) + this.f9277b;
    }

    public final String toString() {
        float f10 = this.f9276a;
        int length = String.valueOf(f10).length();
        int i4 = this.f9277b;
        StringBuilder sb2 = new StringBuilder(length + 47 + String.valueOf(i4).length());
        sb2.append("smta: captureFrameRate=");
        sb2.append(f10);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(i4);
        return sb2.toString();
    }
}
