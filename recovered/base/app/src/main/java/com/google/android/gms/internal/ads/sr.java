package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sr {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sr f12910d = new sr(1.0f, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f12913c;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
    }

    public sr(float f10, int i4, int i10) {
        this.f12911a = i4;
        this.f12912b = i10;
        this.f12913c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sr) {
            sr srVar = (sr) obj;
            if (this.f12911a == srVar.f12911a && this.f12912b == srVar.f12912b && this.f12913c == srVar.f12913c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f12913c) + ((((this.f12911a + 217) * 31) + this.f12912b) * 31);
    }
}
